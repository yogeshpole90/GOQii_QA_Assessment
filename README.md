# GOQii QA Automation Engineer Assessment

**Candidate:** Yogesh Pole  
**Position:** QA Automation Engineer (AI-First)  
**Framework:** Selenium 4 + TestNG + Page Object Model + ExtentReports  
**Target Application:** [SauceDemo](https://www.saucedemo.com)  
**Language:** Java 17  
**Build Tool:** Maven

---

## Project Structure

```
GOQii_QA_Assessment/
├── src/
│   └── test/
│       ├── java/
│       │   ├── pageObjects/
│       │   │   ├── BasePage.java          # PageFactory init
│       │   │   ├── LoginPage.java         # Login page elements & actions
│       │   │   ├── ProductsPage.java      # Inventory page elements & actions
│       │   │   ├── CartPage.java          # Cart page elements & actions
│       │   │   └── MenuPage.java          # Hamburger menu & logout
│       │   ├── testBase/
│       │   │   └── BaseClass.java         # WebDriver setup, ExtentReports, screenshot
│       │   └── testCases/
│       │       ├── TC001_LoginTest.java           # Valid & invalid login
│       │       ├── TC002_AddToCartTest.java        # Product visibility & add to cart
│       │       ├── TC003_CartVerificationTest.java # Cart contents verification
│       │       ├── TC004_LogoutTest.java           # Logout flow
│       │       └── TC005_EndToEndFlowTest.java     # Full E2E flow
│       └── resources/
│           ├── Config.properties          # App URL, credentials, browser config
│           └── log4j2.xml                 # Logging configuration
├── docs/
│   ├── Task1_TestDesign.md               # Test scenarios, boundary, negative, edge cases
│   ├── Task2_API_TestCases.md            # API test cases, security, automation strategy
│   ├── Task4_BugReport.md               # 10 bugs found in GOQii app
│   ├── Task5_AI_Usage_Summary.md        # AI prompts, responses, and engineering judgment
│   └── Task6_SQL_Queries.md             # 4 SQL queries with explanations
├── reports/                              # ExtentReport HTML generated here
├── screenshots/                          # Screenshots captured on test failure
├── pom.xml
├── testng.xml
└── README.md
```

---

## Prerequisites

| Requirement | Version |
|-------------|---------|
| Java JDK | 17+ |
| Maven | 3.8+ |
| Chrome Browser | Latest |
| Internet Connection | Required (tests run on saucedemo.com) |

> **No manual ChromeDriver download needed** — WebDriverManager handles it automatically.

---

## Execution Steps

### 1. Clone / Open the Project
```bash
cd c:\Users\Yogesh.Pole\eclipse-workspace\GOQii_QA_Assessment
```

### 2. Run All Tests via Maven
```bash
mvn clean test
```

### 3. Run Specific Test Class
```bash
mvn clean test -Dtest=TC005_EndToEndFlowTest
```

### 4. View Extent Report
After execution, open:
```
reports/ExtentReport.html
```
in any browser.

### 5. View Screenshots (on failure)
```
screenshots/
```

---

## Test Cases Covered

| TC# | Test Case | Description |
|-----|-----------|-------------|
| TC001 | Valid Login | Login with standard_user credentials |
| TC001b | Invalid Login | Login with wrong credentials, verify error |
| TC002a | Product Visible | Verify "Sauce Labs Backpack" on inventory page |
| TC002b | Add to Cart | Add product, verify cart badge count = 1 |
| TC003 | Cart Verification | Navigate to cart, verify product name and count |
| TC004 | Logout | Logout via menu, verify redirect to login page |
| TC005 | End-to-End Flow | Full flow: Login > Add to Cart > Verify Cart > Logout |

---

## Framework Features

- **Page Object Model (POM)** — All page elements and actions encapsulated in page classes
- **Reusable Methods** — `login()`, `addProductToCart()`, `logout()` are single-call reusable actions
- **Assertions** — TestNG Assert used at every verification step
- **ExtentReports** — HTML report with test status, logs, and screenshots
- **Screenshots on Failure** — Auto-captured and embedded in Extent Report
- **Log4j Logging** — Structured logs for every test step
- **WebDriverManager** — Zero manual driver setup
- **Config-driven** — Browser, URL, credentials in `Config.properties`

---

## Deliverables Summary

| Task | Deliverable | Location |
|------|-------------|----------|
| Task 1 | Test Design Document | `docs/Task1_TestDesign.md` |
| Task 2 | API Test Cases | `docs/Task2_API_TestCases.md` |
| Task 3 | Automation Source Code | `src/test/java/` |
| Task 3 | README + Execution Steps | `README.md` (this file) |
| Task 4 | Bug Report | `docs/Task4_BugReport.md` |
| Task 5 | AI Usage Summary | `docs/Task5_AI_Usage_Summary.md` |
| Task 6 | SQL Queries | `docs/Task6_SQL_Queries.md` |

---

## Assumptions

1. SauceDemo credentials (`standard_user` / `secret_sauce`) are stable public test credentials.
2. "Search Product" in Task 3 is interpreted as locating a specific product on the inventory page (SauceDemo has no search bar — product filtering/selection is the equivalent action).
3. GOQii app bugs (Task 4) are based on exploratory testing observations; some may be environment/device specific.
4. SQL queries (Task 6) are written for SQL Server syntax; notes provided for MySQL/PostgreSQL equivalents.
5. API test cases (Task 2) assume a RESTful JSON API with JWT-based authentication.
