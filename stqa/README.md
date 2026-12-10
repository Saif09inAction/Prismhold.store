# PRISM HOLD - Software Testing & Quality Assurance

This folder contains the independent STQA automation project for Prismhold.

## Safety boundary
- Do not run automated tests against production checkout, payment, OTP delivery, or admin mutation endpoints.
- Use a dedicated staging/local deployment and a separate test MongoDB database.
- Use Razorpay test mode only.
- Never commit .env files, credentials, service-account JSON, OTPs, or customer data.
- Read-only public API checks may be used for a low-volume smoke check only after confirming the target is permitted.

## Planned deliverables
1. Selenium WebDriver + Java + TestNG + Maven using Page Object Model (6 scenarios).
2. Cypress browser test (1 scenario).
3. Apache JMeter API performance plans (3 scenarios).
4. Extent HTML reports.
5. Failure screenshots and execution logs.
6. Defect report.
7. Requirement Traceability Matrix.
8. Jenkins pipeline.

## Initial Selenium scenario candidates
Final selectors and workflows must be verified against the current frontend before implementation:
- Storefront loads and displays its product section.
- Product catalogue loads.
- Product search filters the catalogue.
- Category filter updates the catalogue.
- Add an in-stock product to the cart.
- Cart displays the selected product and quantity.

Authentication uses email OTP / Firebase flows, so automated login requires a dedicated test account and a controlled test OTP mechanism. Do not automate real OTP email/SMS delivery for routine tests.

## Local setup
Install JDK 17+ and Maven, then run:

```bash
cd stqa/selenium
mvn test
```

The test base URL is configured with the `BASE_URL` environment variable (default: `http://localhost:3000`). Use a local or staging environment, not production.

## Status
This is the initial framework scaffold. Locators, executable scenarios, Cypress, JMeter, reporting, documentation, and Jenkins stages will be added after the staging/test-data configuration is confirmed.
