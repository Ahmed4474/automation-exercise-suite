# Automation Exercise Suite

Selenium + TestNG automation framework for [automationexercise.com](https://automationexercise.com).

---

## Project Overview

This project is a Selenium + TestNG automation framework covering **registration**, **login**, and **shopping cart** workflows on automationexercise.com.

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
│         testng-independent.xml  |  testng-sequential.xml   │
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
│   Independent: BaseTest, RegistrationTest, LoginTest, CartTest  │
│   Sequential:  sequential/Seq*Test classes                      │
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

**Design principles:**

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
├── .github/
│   └── workflows/
│       └── ci.yml                    # GitHub Actions CI pipeline
│
├── src/
│   ├── main/
│   │   ├── java/com/aimtech/
│   │   │   ├── pages/                # Page Object Model classes
│   │   │   └── utils/                # Framework utilities
│   │   └── resources/
│   │       └── config.properties     # URLs, credentials, expected messages
│   │
│   └── test/
│       ├── java/com/aimtech/
│       │   ├── listeners/
│       │   │   ├── BrowserSessionListener.java
│       │   │   ├── ScreenshotListener.java
│       │   │   └── SequentialBrowserSessionListener.java
│       │   ├── tests/
│       │   │   ├── sequential/       # Sequential E2E test classes
│       │   │   ├── BaseTest.java
│       │   │   ├── CartTest.java
│       │   │   ├── LoginTest.java
│       │   │   └── RegistrationTest.java
│       │   └── utils/                # Test utilities and helpers
│       └── resources/
│           ├── testng-independent.xml  # Independent suite (CI default)
│           └── testng-sequential.xml   # Sequential E2E suite
│
├── screenshots/
│   ├── independent/                  # One screenshot per test (Independent)
│   └── sequential/                   # One screenshot per test (Sequential)
│
├── target/                           # Maven build output & surefire reports
├── pom.xml                           # Maven build configuration
└── README.md
```

---

## Test Coverage

### Registration Tests

| ID | Type | Scenario |
|----|------|----------|
| TC-REG-01 | Positive | Registration with valid data |
| TC-REG-02 | Negative | Registration validation with missing required fields |

### Login Tests

| ID | Type | Scenario |
|----|------|----------|
| TC-LOG-01 | Positive | Login with valid credentials |
| TC-LOG-02 | Negative | Login with invalid credentials |

### Shopping Cart Tests

| ID | Type | Scenario |
|----|------|----------|
| TC-CART-01 | Positive | Add product to cart |
| TC-CART-03 | Negative | Remove product from cart |

---

## Execution Modes

### Independent Suite

Each test is fully self-contained and can be executed individually or as a suite without any shared state.

| Aspect | Detail |
|--------|--------|
| Suite file | `src/test/resources/testng-independent.xml` |
| Test classes | `BaseTest`, `RegistrationTest`, `LoginTest`, `CartTest` |
| Browser | Fresh session per test (`@BeforeMethod` / `@AfterMethod`) |
| Dependencies | None — no `dependsOnMethods` |

- Each test prepares only what its own scenario requires.
- TC-LOG-01 registers its own user, logs out, then validates login.
- TC-LOG-02 and TC-REG-02 require no prior registration setup.
- Cart tests use guest cart flows with cart-only prerequisites.

### Sequential End-to-End Suite

Uses a single browser session and demonstrates a complete user journey from registration through to login.

| Aspect | Detail |
|--------|--------|
| Suite file | `src/test/resources/testng-sequential.xml` |
| Test classes | `SequentialRegistrationTest`, `SequentialCartTest`, `SequentialLoginTest` |
| Browser | Single shared session (`SequentialBrowserSessionListener`) |

**Flow (one browser session):**

| Step | Test | Action |
|------|------|--------|
| 1 | TC-REG-02 | Leave password blank → verify validation error on same form |
| 2 | TC-REG-01 | Complete password on same form → register → stay logged in |
| 3 | TC-CART-01 | While logged in, add product and verify cart |
| 4 | TC-CART-03 | Remove product and verify empty cart |
| 5 | Logout | Log out after cart scenarios |
| 6 | TC-LOG-02 | Invalid login → verify error message |
| 7 | TC-LOG-01 | Valid login with TC-REG-01 credentials → verify header |

Steps are chained with `dependsOnMethods` so each step continues from the previous page state.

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

## Installation

1. **Clone the repository**

   ```bash
   git clone https://github.com/Ahmed4474/automation-exercise-suite.git
   cd automation-exercise-suite
   ```

2. **Build the project**

   ```bash
   mvn clean compile test-compile
   ```

No manual ChromeDriver download is required — WebDriverManager handles driver setup automatically.

---

## Configuration

All test data and expected messages are in `src/main/resources/config.properties`:

| Key | Purpose |
|-----|---------|
| `base.url` | Application under test |
| `valid.*` | Registration and login test data |
| `invalid.email` / `invalid.password` | Negative login credentials |
| `expected.*` | Expected result messages used in assertions |

Update values in this file rather than hardcoding data in test methods.

---

## How to Run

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

---

## Reporting

### Console Logs

Each test prints a structured report to the console:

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

On failure, the **Actual Result** section reflects the assertion message from the failed test.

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

### Folder Layout

| Suite | Folder |
|-------|--------|
| Independent | `screenshots/independent/` |
| Sequential | `screenshots/sequential/` |

Screenshots from previous runs are not retained — only the current execution is kept. Auxiliary sequential steps (e.g. logout) are logged but do not produce a screenshot.

---

## GitHub Actions / CI

The CI workflow (`.github/workflows/ci.yml`) triggers on every push and pull request to `main` / `master`:

1. Checks out the repository
2. Sets up Java 23 (Temurin) with Maven cache
3. Installs Google Chrome
4. Runs the **Independent suite** (`mvn test -B`)
5. Uploads artifacts on completion (pass or fail):
   - `surefire-reports` → `target/surefire-reports/`
   - `screenshots-independent` → `screenshots/independent/`

To inspect results, open the workflow run in GitHub → **Artifacts** to download reports and screenshots.

The Sequential suite is intended for local demonstration and is not part of the default CI job.

---

## Notes

- Unique emails are generated at runtime to avoid duplicate account conflicts.
- Expected messages are externalized in `config.properties` and referenced via `ExpectedMessages`.
- The Independent suite is the recommended mode for CI and individual test execution.
- The Sequential suite demonstrates a realistic single-session user journey.

---

## Repository

**GitHub:** https://github.com/Ahmed4474/automation-exercise-suite.git
