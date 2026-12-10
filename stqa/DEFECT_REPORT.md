# Defect Report - PRISM HOLD

## DEF-001: Local storefront connection refused
- **Module:** Test environment / storefront startup
- **Test case:** UI-01
- **Severity:** Blocker for execution
- **Priority:** High
- **Status:** Open - environment setup pending
- **Environment:** macOS; Chrome 158; Selenium 4.27; TestNG; Maven
- **Configured URL:** `http://localhost:3000`

### Steps to reproduce
1. Ensure no local service is listening on port 3000.
2. Run `mvn test` from `stqa/selenium`.
3. Selenium launches Chrome and navigates to the configured URL.

### Expected
The configured PRISM HOLD storefront should load.

### Actual
Chrome returns `net::ERR_CONNECTION_REFUSED`.

### Evidence
Maven output shows the failing navigation command targets `http://localhost:3000`; ChromeDriver session was created, so browser startup succeeded.

### Root cause / classification
The test target was not reachable. Most likely the local frontend server was not started, or BASE_URL points to the wrong port. This is currently an environment/configuration issue, not a confirmed product defect.

### Corrective action
Start the local frontend and API as required, or set `BASE_URL` to an approved running staging storefront. Re-run UI-01 and retain the new report.

## Defect lifecycle
New -> Assigned -> Open -> Fixed -> Retest -> Verified -> Closed. If retest fails, return to Open.