# Automation Exercise Suite

Selenium + TestNG automation framework for [automationexercise.com](https://automationexercise.com), built for the AIM Technologies Software Test Engineer practical task.

---

## Project Overview

This project is an end-to-end test automation suite that validates registration, shopping cart, and login workflows on an e-commerce demo site. It runs as a **single continuous A-to-Z flow** in one browser session, making it easy to trace exactly where a failure occurs.

### Purpose

- Automate six required test scenarios (positive and negative)
- Validate the full user journey: Sign Up → Registration → Cart → Login
- Produce clear evidence through targeted screenshots and meaningful assertions
- Follow Page Object Model, explicit waits, and externalized test data

### Tech Stack

| Tool | Purpose |
|------|---------|
| Java 23 | Programming language |
| Selenium 4 | Browser automation |
| TestNG 7 | Test framework and suite orchestration |
| Maven | Build and dependency management |
| WebDriverManager | Automatic ChromeDriver setup |
| Page Object Model | Maintainable page-level abstractions |

### Project Structure

```
src/main/java/com/aimtech/
  pages/       HomePage, SignupLoginPage, RegisterPage, ProductPage, CartPage
  utils/       DriverManager, ConfigReader, TestSession, StepLogger, ExpectedMessages

src/test/java/com/aimtech/
  tests/       RegistrationTest, CartTest, LoginTest
  listeners/   BrowserSessionListener, ScreenshotListener

src/main/resources/config.properties   Test data, URLs, expected messages
src/test/resources/testng.xml          TestNG suite — runs all tests in sequence
```

---

## Test Scenarios (per PDF)

| ID | Type | Steps | Expected Result |
|----|------|-------|-----------------|
| TC-REG-02 | Negative | Leave mandatory fields blank (Password) → click Register | Validation error messages appear; user stays on Register page |
| TC-REG-01 | Positive | Fill all required fields with valid data → click Register | Registration completes; success message displayed; user logged in |
| TC-CART-01 | Positive | Browse product → Add to cart → open cart | Product appears with correct name, quantity (1), and price |
| TC-CART-03 | Negative | Open cart → remove item | Item removed; cart shows empty message |
| TC-LOG-02 | Negative | Enter incorrect email or password → click Log in | Error displayed; user remains on Login page |
| TC-LOG-01 | Positive | Enter valid email and password → click Log in | User redirected to home page; account name visible in header |

Expected messages are externalized in `config.properties` and referenced via `ExpectedMessages.java`.

### Site Adaptation

automationexercise.com uses a two-step registration flow (Name/Email on the login page, then the Account Information form). Assertions validate the equivalent UI state:

| PDF Expected | Site Behaviour Verified |
|--------------|------------------------|
| Your registration completed | Account Created success screen displayed |
| Validation error / Missing field | HTML5 validation on missing Password field |
| Login was unsuccessful | Login error message displayed; user not logged in |
| Your Shopping Cart is empty! | Empty cart message displayed after item removal |

---

## Test Strategy

- **Single browser session** — browser opens once at suite start, closes after all tests finish
- **Sequential A-to-Z flow** — tests run in fixed order with `dependsOnMethods` chaining
- **Page Object Model** — locators and page actions separated from test logic
- **Externalized test data** — credentials and inputs in `config.properties`
- **Explicit waits only** — no `Thread.sleep()` in the framework
- **Meaningful assertions** — descriptive failure messages on every assertion
- **Screenshot on failure** — `ScreenshotListener` captures a screenshot when any test fails

---

## Automation Flow (A to Z)

All six scenarios execute in **one continuous browser session** via `testng.xml`. `BrowserSessionListener` opens the browser at suite start and closes it when all tests finish.

| Step | Test | Action |
|------|------|--------|
| 1 | TC-REG-02 | Navigate to Sign Up/Login → enter Name + Email → fill Account Information without password → submit → verify validation error |
| 2 | TC-REG-01 | Enter password on the same form → submit → verify success → click Continue → verify logged in |
| 3 | TC-CART-01 | Navigate to Products → open product → add to cart → verify name, price, quantity |
| 4 | TC-CART-03 | Remove product from cart → verify empty cart message |
| 5 | TC-LOG-02 | Logout → enter invalid credentials → verify login error |
| 6 | TC-LOG-01 | Enter registered credentials → verify logged in and account name in header |

```
Sign Up → Registration (negative → positive) → Cart (add → remove) → Login (negative → positive)
```

Tests are chained with `dependsOnMethods`. If any step fails, subsequent steps are skipped and the failure point is visible in the TestNG report.

---

## Prerequisites

| Requirement | Minimum Version |
|-------------|-----------------|
| JDK | 17+ (project targets Java 23) |
| Maven | 3.8+ |
| Google Chrome | Latest stable |
| IntelliJ IDEA | Optional — for IDE-based execution |

Verify your setup:

```bash
java -version
mvn -version
```

---

## How to Run

### Option 1 — Maven (recommended)

From the project root:

```bash
mvn test
```

Maven Surefire runs the full suite from `src/test/resources/testng.xml` automatically (configured in `pom.xml`).

### Option 2 — TestNG suite file (IntelliJ IDEA)

1. Open the project folder in IntelliJ (or open `pom.xml` as a Maven project)
2. Use **Build → Rebuild Project** if prompted
3. Right-click `src/test/resources/testng.xml`
4. Select **Run 'testng.xml'**

This executes the full A-to-Z flow in one browser session.

---

## Screenshots and Reporting

| Type | Location | When Captured |
|------|----------|---------------|
| Registration checkpoints (5) | `screenshots/checkpoints/` | Sign Up data entered, Account Information page, validation error, success message, Continue button |
| Failure screenshots | `screenshots/failures/` | Automatically on any test failure |
| Surefire reports | `target/surefire-reports/` | Generated after every `mvn test` run |

Cart and login tests rely on assertions. Failure screenshots are captured automatically by `ScreenshotListener` if a test fails.

---

## Notes for Reviewers

- Test data is in `src/main/resources/config.properties`
- Unique emails are generated at runtime to avoid duplicate-account failures
- Registration negative and positive tests run on the **same form** without re-navigation
- Credentials from registration are shared with later tests via `TestSession`
- Suite execution order in `testng.xml`: Registration → Cart → Login
