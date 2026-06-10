# Automation Exercise Suite

Selenium + TestNG automation framework for [automationexercise.com](https://automationexercise.com), built for the AIM Technologies Software Test Engineer practical task.

---

## Project Overview

This project automates six required test scenarios from the task PDF across **registration**, **login**, and **shopping cart** workflows on automationexercise.com.

The framework follows the Page Object Model (POM), keeps test data externalized, uses explicit waits only, and supports two execution modes:

| Mode | Purpose |
|------|---------|
| **Independent Suite** | Production/CI mode — each test is fully self-contained |
| **Sequential Suite** | Demonstration mode — one browser session covering the full user journey |

---

## Tech Stack

| Technology | Version / Role |
|------------|----------------|
| Java | 23 |
| Selenium | 4.x — browser automation |
| TestNG | 7.x — test orchestration and reporting |
| Maven | Build, dependency, and test execution |
| WebDriverManager | Automatic ChromeDriver management |
| Page Object Model | Separation of page actions and test logic |
| Git + GitHub Actions | Version control and CI |

---

## Framework Architecture

```
┌─────────────────────────────────────────────────────────────┐
│                     TestNG Suite XML                        │
│         testng-independent.xml  |  testng-sequential.xml  │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                        Listeners                            │
│  BrowserSessionListener / SequentialBrowserSessionListener  │
│  ScreenshotListener (reporting + one screenshot per test)   │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                      Test Classes                           │
│   Independent: RegistrationTest, LoginTest, CartTest        │
│   Sequential:  SequentialRegistration/Cart/LoginTest      │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                    Page Objects (POM)                       │
│  HomePage, SignupLoginPage, RegisterPage, ProductPage,      │
│  CartPage                                                   │
└──────────────────────────┬──────────────────────────────────┘
                           │
┌──────────────────────────▼──────────────────────────────────┐
│                         Utils                               │
│  DriverManager, ConfigReader, ExpectedMessages, TestSession,│
│  ScreenshotManager, TestCaseReport                          │
└─────────────────────────────────────────────────────────────┘
```

**Design principles (per PDF):**

- Page Object Model for all UI interactions
- No inter-test dependency in the Independent suite
- Externalized test data in `config.properties`
- Explicit waits only — no `Thread.sleep()`
- `@BeforeMethod` / `@AfterMethod` browser lifecycle in Independent mode
- Screenshot and structured reporting via TestNG listeners

---

## Project Structure

```
automation-exercise-suite/
├── .github/workflows/ci.yml          # GitHub Actions CI pipeline
├── pom.xml                           # Maven build configuration
├── README.md
│
├── src/main/java/com/aimtech/
│   ├── pages/                        # Page Object Model classes
│   └── utils/                        # Framework utilities
│
├── src/main/resources/
│   └── config.properties             # URLs, credentials, expected messages
│
├── src/test/java/com/aimtech/
│   ├── tests/                        # Independent test classes
│   ├── tests/sequential/             # Sequential E2E test classes
│   ├── utils/TestFlowHelper.java     # Login test setup helper
│   └── listeners/                    # TestNG listeners
│
├── src/test/resources/
│   ├── testng-independent.xml        # Independent suite (CI default)
│   └── testng-sequential.xml         # Sequential E2E suite
│
├── screenshots/
│   ├── independent/                  # One screenshot per test (Independent)
│   └── sequential/                   # One screenshot per test (Sequential)
│
└── target/surefire-reports/          # Maven TestNG HTML/XML reports
```

---

## Test Scenarios (PDF Requirements)

| ID | Type | Scenario |
|----|------|----------|
| TC-REG-01 | Positive | Successful registration with valid data |
| TC-REG-02 | Negative | Registration fails with missing required fields |
| TC-LOG-01 | Positive | Successful login with valid credentials |
| TC-LOG-02 | Negative | Login fails with invalid credentials |
| TC-CART-01 | Positive | Add a product to the cart |
| TC-CART-03 | Negative | Remove a product from the cart |

### Expected Results (PDF)

| Test Case | Expected Result |
|-----------|-----------------|
| **TC-REG-02** | Validation error message displayed; user remains on registration page |
| **TC-REG-01** | Registration completed successfully; account created successfully |
| **TC-LOG-02** | Login error message displayed; user remains on login page |
| **TC-LOG-01** | User redirected successfully; account name displayed in header |
| **TC-CART-01** | Product appears in cart with correct name, quantity (1), and price |
| **TC-CART-03** | Product removed successfully; cart empty message displayed |

---

## Prerequisites

| Requirement | Minimum Version |
|-------------|-----------------|
| JDK | 17+ (project targets Java 23) |
| Maven | 3.8+ |
| Google Chrome | Latest stable |

Verify installation:

```bash
java -version
mvn -version
```

---

## Installation Steps

1. **Clone the repository**

   ```bash
   git clone https://github.com/Ahmed4474/automation-exercise-suite.git
   cd automation-exercise-suite
   ```

2. **Build the project**

   ```bash
   mvn clean compile test-compile
   ```

3. **Run tests** (see [How to Run Tests](#how-to-run-tests))

No manual ChromeDriver download is required — WebDriverManager handles driver setup automatically.

---

## Configuration

All test data and expected messages are in `src/main/resources/config.properties`:

| Key | Purpose |
|-----|---------|
| `base.url` | Application under test |
| `valid.*` | Registration and login test data |
| `invalid.email` / `invalid.password` | Negative login credentials |
| `expected.*` | PDF-aligned expected result messages |

Update values in this file rather than hardcoding data in test methods.

---

## Execution Modes

### Independent Suite

| Aspect | Detail |
|--------|--------|
| Suite file | `src/test/resources/testng-independent.xml` |
| Test classes | `RegistrationTest`, `LoginTest`, `CartTest` |
| Browser | Fresh session per test (`@BeforeMethod` / `@AfterMethod`) |
| Dependencies | None — no `dependsOnMethods` |
| Prerequisites | Each test prepares only what its scenario requires |

**Behavior:**

- Each test is fully independent and can run individually
- TC-REG-01 validates registration only
- TC-LOG-01 registers its own user, logs out, then validates login
- TC-LOG-02 and TC-REG-02 require no registration setup
- Cart tests use guest cart flows with cart-only prerequisites

### Sequential Suite

| Aspect | Detail |
|--------|--------|
| Suite file | `src/test/resources/testng-sequential.xml` |
| Test classes | `SequentialRegistrationTest`, `SequentialCartTest`, `SequentialLoginTest` |
| Browser | Single session for the entire flow (`SequentialBrowserSessionListener`) |
| Purpose | Demonstrates a complete end-to-end user journey |

**Flow (one browser session):**

| Step | Test | Action |
|------|------|--------|
| 1 | TC-REG-02 | Leave password blank → verify validation error on same form |
| 2 | TC-REG-01 | Complete password on same form → register → Continue → stay logged in |
| 3 | TC-CART-01 | While logged in, add product and verify cart |
| 4 | TC-CART-03 | Remove product and verify empty cart |
| 5 | Logout | Log out after cart scenarios |
| 6 | TC-LOG-02 | Invalid login → verify error message |
| 7 | TC-LOG-01 | Valid login with TC-REG-01 credentials → verify header |

Steps are chained with `dependsOnMethods` so each step continues from the previous page state.

---

## How to Run Tests

### Maven

**Independent suite (default — used by CI):**

```bash
mvn test
```

**Sequential end-to-end suite:**

```bash
mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng-sequential.xml
```

### IntelliJ IDEA

1. Open the project via `pom.xml` (Import as Maven project)
2. Right-click a suite file → **Run**:
   - `src/test/resources/testng-independent.xml`
   - `src/test/resources/testng-sequential.xml`
3. To run a single independent test, right-click any `@Test` method in `RegistrationTest`, `LoginTest`, or `CartTest`

### TestNG

Run either suite XML directly from your IDE TestNG configuration or via Maven Surefire.

---

## Reporting

### Console Logs

Each main test case prints a structured report aligned with the PDF:

```
================================================================
 TEST CASE ID : TC-REG-02
 TEST         : TC-REG-02 — Registration Negative
----------------------------------------------------------------
 Action       : Registration fails with missing required fields
----------------------------------------------------------------
 Expected Result:
   • Validation error message displayed.
   • User remains on registration page.
----------------------------------------------------------------
 Actual Result:
   • Validation error message displayed — Verified.
   • User remains on registration page — Verified.
----------------------------------------------------------------
 RESULT       : PASSED
 Screenshot   : screenshots/independent/TC-REG-02.png
================================================================
```

On failure, the **Actual Result** section shows the assertion message from the test.

### Surefire Reports

After every Maven run, HTML and XML reports are generated at:

```
target/surefire-reports/
```

Each test appears with its `@Test(description)` label (e.g. `TC-REG-01: Successful registration with valid data`).

---

## Screenshot Strategy

| Rule | Detail |
|------|--------|
| Count | **One screenshot per main test case** (~6 per suite run) |
| Naming | Test case ID, e.g. `TC-REG-02.png` |
| Timing | Captured at the end of each test (pass or fail) |
| Cleanup | Target folder is cleared before each suite run |
| No step screenshots | Clicks, transitions, and intermediate validations are not captured |

### Folder Layout

| Suite | Folder |
|-------|--------|
| Independent | `screenshots/independent/` |
| Sequential | `screenshots/sequential/` |

Screenshots from previous runs are **not** retained — only the current execution is kept.

Auxiliary sequential steps (e.g. logout) are logged but do not produce a screenshot.

---

## GitHub Actions

The CI workflow (`.github/workflows/ci.yml`) runs on every push and pull request to `main` / `master`:

1. Checks out the repository
2. Sets up Java 23 (Temurin) with Maven cache
3. Installs Google Chrome
4. Runs the **Independent suite** (`mvn test -B`)
5. Uploads artifacts (even if tests fail):
   - `surefire-reports` → `target/surefire-reports/`
   - `screenshots-independent` → `screenshots/independent/`

To inspect CI results, open the workflow run in GitHub → **Artifacts** to download reports and screenshots.

The Sequential suite is run locally for demonstration; it is not part of the default CI job.

---

## Notes for Reviewers

- Target site: [automationexercise.com](https://automationexercise.com)
- Unique emails are generated at runtime to avoid duplicate account conflicts
- Expected messages are externalized in `config.properties` and referenced via `ExpectedMessages`
- Independent suite is the recommended mode for CI and individual test execution
- Sequential suite demonstrates a realistic single-session user journey

---

## Repository

**GitHub:** https://github.com/Ahmed4474/automation-exercise-suite.git
