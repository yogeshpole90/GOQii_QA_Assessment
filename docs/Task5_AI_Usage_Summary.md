# Task 5 – AI-First Quality Engineering: AI Usage Summary

## AI Tool Used
**Amazon Q Developer** (IDE plugin integrated into Eclipse/VS Code)

---

## How AI Was Used

### 1. Test Case Generation (Task 1)
**Prompt used:**
> "Generate comprehensive test cases for a 30-Day Fitness Challenge feature including functional scenarios, boundary conditions, negative test cases, and edge cases. The feature allows users to join a challenge, sync steps, earn points, view leaderboard, redeem points, and share achievements."

**AI Response:** Generated a structured list of test scenarios covering all feature areas.

**What I accepted:** The overall structure (functional, boundary, negative, edge cases) and most scenario ideas.  
**What I modified:** Added GOQii-specific context (wearable sync, timezone edge cases, concurrent sync), reordered by risk priority, and added the "What to automate first" section based on my own judgment.  
**What I rejected:** Generic e-commerce test cases that were not relevant to a fitness/health platform.

---

### 2. API Test Design (Task 2)
**Prompt used:**
> "Design API test cases for POST /api/v1/challenge/join with request body {userId, challengeId} and possible responses 200, 401, 404, 409, 500. Include security considerations and automation strategy."

**AI Response:** Generated a table of test cases and a security checklist.

**What I accepted:** The test case table structure and most security considerations (IDOR, SQL injection, rate limiting).  
**What I modified:** Added CORS policy, replay attack prevention, and the RestAssured code sample with response time assertion.  
**What I rejected:** Overly generic REST API advice not specific to this endpoint's business logic.

---

### 3. Automation Script Creation (Task 3)
**Prompt used:**
> "Create a Selenium Java automation framework using Page Object Model and TestNG for saucedemo.com. Automate: Login, Add product to cart, Verify cart, Logout. Include ExtentReports and screenshot on failure."

**AI Response:** Generated BaseClass, page objects, and test cases.

**What I accepted:** The overall POM structure, ExtentReports integration pattern, and WebDriverManager setup.  
**What I modified:**
- Matched the exact coding style of my existing OpenCartFramework (same package names, logger pattern, @BeforeMethod/@AfterMethod lifecycle)
- Added `@BeforeSuite`/`@AfterSuite` for report init/flush
- Added `captureScreenshot()` utility in BaseClass
- Improved ProductsPage to handle dynamic product list with stream-based search
- Added TC005 as a dedicated end-to-end test combining all steps

**What I rejected:** AI suggested using `Thread.sleep()` extensively — replaced with proper implicit waits and targeted sleeps only where necessary (menu animation).

---

### 4. Bug Report Improvement (Task 4)
**Prompt used:**
> "Improve this bug report to follow a professional QA format with Title, Severity, Priority, Steps to Reproduce, Expected Result, Actual Result."

**AI Response:** Reformatted raw observations into structured bug reports.

**What I accepted:** The table format and field structure.  
**What I modified:** Added component field, adjusted severity/priority based on business impact (e.g., crash = Critical, not just High), and added realistic reproduction steps.  
**What I rejected:** AI marked all bugs as "High" severity — I applied proper severity triage based on user impact and frequency.

---

### 5. SQL Query Writing (Task 6)
**Prompt used:**
> "Write SQL queries for: latest activity per user, users with 10000+ steps today, weekly steps per user, duplicate activity records. Table: UserActivity(user_id, activity, steps, created_date)"

**AI Response:** Generated 4 SQL queries.

**What I accepted:** The ROW_NUMBER() window function approach for latest record and the GROUP BY weekly aggregation.  
**What I modified:** Added `CAST(created_date AS DATE)` for today's filter to handle datetime columns, and used `DATEPART(WEEK, created_date)` for cross-platform compatibility note.  
**What I rejected:** A subquery approach for latest record that would have been less performant than the window function approach.

---

## Engineering Judgment Summary

| Area | AI Contribution | My Contribution |
|------|----------------|-----------------|
| Test Design | Structure and scenario ideas | Risk prioritization, GOQii-specific edge cases |
| API Testing | Test case table, security list | IDOR check, business logic validation, code sample |
| Automation | POM skeleton, ExtentReports setup | Style matching, robust locators, E2E test design |
| Bug Reports | Format and structure | Severity triage, realistic steps, component tagging |
| SQL | Query logic | Performance optimization, datetime handling |

**Key Principle Applied:** AI was used as a productivity accelerator, not a replacement for engineering judgment. Every AI output was reviewed, validated against the actual requirements, and improved before inclusion.
