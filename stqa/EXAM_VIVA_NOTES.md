# PRISM HOLD STQA - Viva Notes

## 60-second project explanation
"My case study is based on PRISM HOLD, an e-commerce application for luxury accessories. The frontend is built with HTML, Tailwind CSS and JavaScript, while the backend uses Node.js, Express and MongoDB. I designed a quality-assurance plan covering functional UI testing, an end-to-end cart journey, API load testing, reports, screenshots, defect tracking, traceability and CI automation."

## Explain the tools
- **Selenium:** Automates browser actions such as opening pages, clicking controls, entering search text and validating results.
- **POM:** Page Object Model keeps page locators and page actions in separate classes, making tests reusable and maintainable.
- **TestNG:** Organizes test methods, setup/teardown, assertions and execution reports.
- **Cypress:** Runs a browser-based end-to-end test for a customer cart journey.
- **JMeter:** Sends concurrent HTTP requests to public read-only APIs and measures response time, throughput and errors.
- **ExtentReports:** Produces a readable HTML report with test status and failure details.
- **Screenshot/logging:** Captures visual and diagnostic evidence when a test fails.
- **Defect report:** Records steps, expected result, actual result, severity, priority, status and evidence.
- **RTM:** Maps each requirement to one or more test cases so coverage can be checked.
- **Jenkins:** Automates checkout, test execution and report archiving in a CI pipeline.

## Common questions
**Q: What is software testing?**  
A: The process of evaluating software to find defects and verify that it meets specified requirements.

**Q: Verification vs validation?**  
A: Verification checks whether we are building the product correctly; validation checks whether we are building the correct product for users.

**Q: What is POM?**  
A: A design pattern where each page/component has a class containing its locators and actions. Test classes call those methods instead of duplicating selectors.

**Q: Why Selenium?**  
A: It automates real browsers and supports repeatable UI regression testing.

**Q: Why Cypress as well?**  
A: It provides a separate JavaScript E2E framework and a concise way to validate a complete user journey.

**Q: Why JMeter?**  
A: It tests server/API behaviour under concurrent load and reports response-time and throughput metrics.

**Q: What is severity vs priority?**  
A: Severity is the impact of a defect. Priority is how urgently it should be fixed.

**Q: What is regression testing?**  
A: Re-running tests after a change to ensure existing features still work.

**Q: What does the first Selenium failure mean?**  
A: Chrome launched, but the configured localhost service refused the connection. It indicates the test target was unavailable, not a confirmed application bug. I need to start the local app or configure the approved staging URL and rerun.

**Q: Why avoid testing real payments?**  
A: It can create real financial transactions. Payment testing must use an isolated environment and provider test credentials.

## Honest execution status for demonstration
- Selenium framework scaffold: committed on `stqa-setup`.
- First run: browser launched; UI-01 blocked by unreachable localhost:3000.
- Cypress spec, JMeter plan instructions, Jenkins pipeline and documentation: prepared as the test design.
- Do not claim Cypress/JMeter/Jenkins/Extent execution or passing results until actually run and evidenced.