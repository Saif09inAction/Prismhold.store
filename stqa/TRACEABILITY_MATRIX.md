# Requirements Traceability Matrix - PRISM HOLD

| Req ID | Requirement | Test case(s) | Test level/tool | Expected evidence |
|---|---|---|---|---|
| R-01 | Storefront opens | UI-01 | UI / Selenium | TestNG result |
| R-02 | Catalogue is visible | UI-02 | UI / Selenium | Screenshot + log |
| R-03 | Product search works | UI-03 | UI / Selenium | TestNG result |
| R-04 | Category filtering works | UI-04 | UI / Selenium | TestNG result |
| R-05 | In-stock item can be added to cart | UI-05, CY-01 | UI/E2E / Selenium + Cypress | Report + screenshot |
| R-06 | Cart quantity respects stock | UI-06 | UI / Selenium | TestNG result |
| R-07 | Health endpoint responds | JM-01 | API load / JMeter | JTL + HTML report |
| R-08 | Product endpoint responds | JM-02 | API load / JMeter | JTL + HTML report |
| R-09 | Category endpoint responds | JM-03 | API load / JMeter | JTL + HTML report |
| R-10 | Failures are documented | All | Extent/logging | HTML report + screenshot |
| R-11 | Automated suite runs in CI | CI-01 | Jenkins | Build log |

**Coverage rule:** Every requirement must map to at least one test. Every test must map back to a requirement. Update this matrix if scope or selectors change.