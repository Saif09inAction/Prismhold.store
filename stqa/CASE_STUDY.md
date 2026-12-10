# PRISM HOLD - Software Testing & Quality Assurance Case Study

## 1. Project overview
**Application:** PRISM HOLD luxury-accessories e-commerce  
**Test target:** Storefront and read-only catalogue APIs  
**Architecture:** Vanilla JavaScript + Tailwind frontend; Node.js/Express API; MongoDB Atlas; Vercel frontend; Render backend.  
**Test branch:** `stqa-setup`

### Objective
Validate that core shopping journeys and public catalogue services behave as expected, identify defects, preserve evidence, and provide repeatable regression checks.

### Scope
- Storefront availability and page rendering
- Product catalogue retrieval and search/filter UI
- Cart interaction using test data
- Public API health, products, and categories
- Basic load behaviour on read-only public endpoints

### Out of scope / safety
Do not automate real purchases, payment capture, OTP delivery, production admin mutations, or destructive database operations. Use a local/staging environment with isolated test data. Use Razorpay test mode only if a payment scenario is separately approved.

## 2. Test environment
| Item | Configuration |
|---|---|
| Browser | Chrome |
| Automation | Selenium WebDriver + TestNG + Java 17 |
| UI/API load | Apache JMeter |
| JS E2E | Cypress |
| Reporting | ExtentReports |
| CI | Jenkins |
| Application URL | Set `BASE_URL` to local/staging URL |
| API URL | Set `API_BASE_URL` to local/staging API URL |

**Current execution note:** Selenium successfully launched Chrome, but the first run failed with `net::ERR_CONNECTION_REFUSED` because the configured `http://localhost:3000` service was not running. This is an environment/configuration failure, not proof of a storefront defect. Re-run after starting the local app or setting `BASE_URL` to an approved staging URL.

## 3. Selenium POM - six scenarios
Page Object Model separates locators/actions from test assertions. Each page class represents a page or reusable UI component.

| ID | Scenario | Steps | Expected result |
|---|---|---|---|
| UI-01 | Storefront opens | Navigate to BASE_URL | Page loads and title/brand is visible |
| UI-02 | Catalogue loads | Open storefront/catalogue | Product cards render; no empty/error state |
| UI-03 | Search product | Enter an existing product keyword | Matching products are displayed |
| UI-04 | Category filter | Select an available category | Visible products match selected category |
| UI-05 | Add in-stock product to cart | Select an in-stock item and click Add to Cart | Cart count/contents update once |
| UI-06 | Cart quantity validation | Increase quantity within stock, then exceed available stock | Quantity updates within stock; over-stock quantity is blocked or corrected |

**Preconditions:** approved local/staging data contains at least one in-stock product and one category. UI labels/selectors must be confirmed against the current frontend before execution. Authentication/admin/payment flows are intentionally excluded from this safe baseline.

## 4. Cypress - one scenario
**CY-01: Customer adds an item to cart**
1. Visit the staging storefront.
2. Wait for product cards to load.
3. Select the first available in-stock product.
4. Click its add-to-cart control.
5. Open cart.
6. Assert that the selected item is present and quantity is one.

**Expected:** cart reflects the selected item and quantity. Use stable `data-testid` attributes where possible. Avoid relying on brittle CSS class names.

## 5. JMeter - three scenarios
Use only local/staging or an explicitly approved test host. Keep concurrency modest and ramp gradually.

| ID | Request | Method | Assertion |
|---|---|---|---|
| JM-01 | `/api/health` | GET | HTTP 200 and healthy response |
| JM-02 | `/api/products` | GET | HTTP 200 and valid JSON/product collection |
| JM-03 | `/api/categories` | GET | HTTP 200 and valid JSON/category collection |

Record throughput, average response time, 90th percentile, error percentage, and active threads. A load test is not considered passed merely because requests were sent; define an agreed response-time/error threshold with the examiner or project owner.

## 6. Extent Reports
ExtentReports provides an HTML execution summary with test names, statuses, timestamps, and failure details. The report should be generated after the TestNG suite completes. Attach screenshots for failed UI tests and include concise exception messages.

## 7. Screenshots and logging
- Capture a screenshot when a UI test fails.
- Name files with test ID and timestamp.
- Log test start, target URL, major action, assertion result, and exception.
- Never log passwords, OTPs, access tokens, payment secrets, or personal customer data.
- Store evidence under a test output folder and exclude secrets from Git.

## 8. Defect report
### DEF-001 - Local test target refused connection
| Field | Value |
|---|---|
| Title | Selenium cannot connect to configured local storefront |
| Environment | macOS, Chrome 158, Java runtime reported by test, Selenium 4.27 |
| Test | UI-01 |
| Steps | Run `mvn test` with default URL `http://localhost:3000` while no service is listening on port 3000 |
| Expected | Storefront opens |
| Actual | Chrome reports `net::ERR_CONNECTION_REFUSED` |
| Severity | Blocker for this test execution |
| Priority | High |
| Status | Environment setup pending |
| Evidence | Maven/Surefire console output; ChromeDriver session created successfully |

**Classification:** test-environment/configuration issue. Do not report this as a confirmed application bug until the same URL is verified to be the intended running application.

## 9. Requirement Traceability Matrix
| Requirement | Test IDs | Technique | Evidence |
|---|---|---|---|
| Storefront availability | UI-01 | Selenium | TestNG result + screenshot |
| Catalogue rendering | UI-02 | Selenium | Screenshot/log |
| Product search | UI-03 | Selenium | TestNG result |
| Category filtering | UI-04 | Selenium | TestNG result |
| Cart add | UI-05, CY-01 | Selenium/Cypress | Report + screenshot |
| Cart stock/quantity | UI-06 | Selenium | Report |
| Health API | JM-01 | JMeter | JTL + HTML dashboard |
| Product API | JM-02 | JMeter | JTL + HTML dashboard |
| Category API | JM-03 | JMeter | JTL + HTML dashboard |
| Reporting/evidence | All UI tests | Extent + logging | HTML report/screenshots |
| CI execution | All automated tests | Jenkins | Console/build result |

## 10. Jenkins pipeline
Pipeline stages:
1. Checkout test branch.
2. Set Java/Maven environment.
3. Run Selenium/TestNG suite.
4. Run Cypress suite.
5. Archive reports and screenshots.
6. Mark build according to test result.

JMeter can be run as a separate controlled performance job against staging, rather than on every build. See `Jenkinsfile`.

## 11. Conclusion
The proposed test strategy covers functional UI behaviour, one end-to-end customer journey, public API performance, reporting, evidence, defect tracking, traceability, and CI. The first Selenium execution confirms the automation stack can launch Chrome, while the application URL must be started/configured before a valid pass/fail result can be obtained.