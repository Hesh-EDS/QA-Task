# QA Automation Framework

## Project Overview

This project is an automated Quality Assurance testing framework developed as part of the QA Engineer Technical Assessment.

The framework includes:

- API Automation using REST Assured and TestNG.
- UI Automation using Selenium WebDriver and TestNG.
- Performance Testing using Grafana k6.
- Continuous Integration using GitHub Actions.
- HTML test reports and a combined automation dashboard.

## Applications Under Test

| Application | URL | Testing Type |
|---|---|---|
| SauceDemo | https://www.saucedemo.com | UI Automation |
| Restful Booker | https://restful-booker.herokuapp.com | API Automation |
| QuickPizza | https://quickpizza.grafana.com | Performance Testing |

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Programming Language |
| Maven | Build and Dependency Management |
| Selenium WebDriver | UI Automation |
| REST Assured | API Automation |
| TestNG | Test Execution Framework |
| Grafana k6 | Performance Testing |
| Git and GitHub | Version Control |
| GitHub Actions | CI/CD |
| HTML, CSS, JavaScript | Test Dashboards |

## Project Structure

```text
QA-Task/
|
|-- .github/
|   |-- workflows/
|       |-- automation.yml
|
|-- api-automation/
|   |-- pom.xml
|   |-- src/test/java/com/qatask/
|       |-- ApiConfig.java
|       |-- BookingApiTest.java
|
|-- ui-automation/
|   |-- pom.xml
|   |-- run.xml
|   |-- src/test/java/com/qatask/
|       |-- elements/
|       |-- pages/
|       |-- tests/
|       |-- utils/
|
|-- performance/
|   |-- smoke-test.js
|   |-- load-test.js
|   |-- spike-test.js
|
|-- report-generator/
|   |-- ReportGenerator.java
|
|-- reports/ (generated locally; excluded from Git)
|
|-- .gitignore
|-- README.md
```

## Prerequisites

Install the following tools:

- JDK 17 or higher
- Apache Maven
- Google Chrome
- Grafana k6
- Git

Verify the installations:

```bash
java -version
mvn -version
k6 version
git --version
```

## 1. API Automation

### Framework

- REST Assured
- TestNG
- Maven

### Test Coverage

The API automation suite contains 8 automated test cases covering:

- Retrieve booking IDs.
- Create a booking.
- Retrieve booking details.
- Authentication.
- Update booking details.
- Partially update a booking.
- Delete a booking.
- Invalid booking and authentication scenarios.

### Execute API Tests

From the project root:

```bash
cd api-automation
mvn clean verify
```

Maven HTML report:

`api-automation/target/site/index.html`

## 2. UI Automation

### Framework

- Selenium WebDriver
- TestNG
- Maven
- Page Object Model (POM)

### Test Coverage

The UI automation suite contains 14 automated test cases.

**Login Tests**
- Valid login.
- Invalid login.
- Locked-out user.
- Empty username and password scenarios.

**Product Tests**
- Product page validation.
- Add product to cart.

**Cart Tests**
- Cart navigation.
- Cart item validation.
- Remove products.
- Continue shopping.

**Checkout Tests**
- Empty checkout form validation.
- Complete checkout process.

### Execute UI Tests

From the project root:

```bash
cd ui-automation
mvn clean verify
```

To execute in headless mode:

```bash
mvn clean verify -Dheadless=true
```

Maven HTML report:

`ui-automation/target/site/index.html`

## 3. Performance Testing

### Tool

Grafana k6

### Smoke Test

The smoke test uses one virtual user and five iterations to validate basic application availability.

Execute:

```bash
k6 run performance/smoke-test.js
```

### Load Test

The load test gradually increases the workload up to 50 virtual users.

It includes:

- Gradual ramp-up.
- Sustained load.
- Gradual ramp-down.
- HTTP failure rate threshold.
- Response time threshold.
- Response validation checks.

Execute:

```bash
k6 run performance/load-test.js
```

### Performance Thresholds

| Metric | Threshold |
|---|---|
| HTTP Request Failure Rate | Less than 1% |
| 95th Percentile Response Time | Less than 2000 ms |
| Check Success Rate | Greater than 99% |

### Spike Test

The spike test rapidly increases the workload from 5 to 50 virtual users,
holds the spike, and allows the system to recover at the lower load.

Execute:

```bash
k6 run performance/spike-test.js
```

**Note:** Performance tests currently validate the QuickPizza homepage endpoint. Results depend on the test environment and network conditions.

## 4. HTML Test Reports

Maven generates individual HTML reports for API and UI automation.

A custom Java report generator combines API and UI test results into one dashboard.

### Generate Combined Dashboard

Run these commands from the project root:

```bash
javac report-generator/ReportGenerator.java
```

```bash
java -cp report-generator ReportGenerator reports/automation-dashboard.html api-automation/target/surefire-reports ui-automation/target/surefire-reports
```

Generated dashboard:

`reports/automation-dashboard.html`

### Generate Performance HTML Reports

Run the following commands in PowerShell.

First, create the reports directory:

```powershell
New-Item -ItemType Directory -Force -Path reports/performance
```

**Smoke Test Report:**

```powershell
$env:K6_WEB_DASHBOARD = "true"
$env:K6_WEB_DASHBOARD_PERIOD = "1s"
$env:K6_WEB_DASHBOARD_EXPORT = "reports/performance/smoke-test-report.html"
k6 run performance/smoke-test.js
```

**Load Test Report:**

```powershell
$env:K6_WEB_DASHBOARD = "true"
$env:K6_WEB_DASHBOARD_PERIOD = "1s"
$env:K6_WEB_DASHBOARD_EXPORT = "reports/performance/load-test-report.html"
k6 run performance/load-test.js
```

Generated reports are stored locally in the `reports/` directory.

## 5. CI/CD - GitHub Actions

GitHub Actions is configured to automate test execution.

The workflow supports:

- API automation execution.
- UI automation execution.
- Performance testing through manual workflow execution.
- Uploading test reports as GitHub Actions artifacts.

Workflow configuration:

`.github/workflows/automation.yml`

### Workflow Execution

- Push and Pull Request events trigger API and UI automation jobs.
- Manual workflow execution (`workflow_dispatch`) triggers performance testing.

Test reports can be accessed through the artifacts of the corresponding GitHub Actions workflow run.

## 6. Current Automation Results

Latest recorded local automation results:

| Test Suite | Total Tests | Passed | Failed |
|---|---:|---:|---:|
| API Automation | 8 | 8 | 0 |
| UI Automation | 14 | 14 | 0 |
| **Total** | **22** | **22** | **0** |

Performance test results are available in the generated k6 reports.

## 7. Notes

- Chrome must be installed to execute UI automation.
- Internet connectivity is required because the tests use external applications and APIs.
- Performance results may vary between executions.
- The `reports/` and Maven `target/` directories are excluded from Git using `.gitignore`.
- Test results represent the recorded execution and may change in subsequent runs.

## Author

Heshan De Silva