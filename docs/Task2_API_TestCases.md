# Task 2 – API Testing: POST /api/v1/challenge/join

## Endpoint Details
- **Method:** POST
- **URL:** `/api/v1/challenge/join`
- **Request Body:**
```json
{
  "userId": 1234,
  "challengeId": 1001
}
```

---

## API Test Cases

| TC# | Test Case | Input | Expected Status | Expected Response |
|-----|-----------|-------|-----------------|-------------------|
| A-01 | Valid join request | userId=1234, challengeId=1001 | 200 | `{"message": "Successfully joined challenge"}` |
| A-02 | Missing auth token | No Authorization header | 401 | `{"error": "Unauthorized"}` |
| A-03 | Expired auth token | Expired JWT | 401 | `{"error": "Token expired"}` |
| A-04 | Invalid challengeId | challengeId=9999 | 404 | `{"error": "Challenge not found"}` |
| A-05 | Already joined | Same userId + challengeId | 409 | `{"error": "User already joined this challenge"}` |
| A-06 | Missing userId | No userId field | 400 | `{"error": "userId is required"}` |
| A-07 | Missing challengeId | No challengeId field | 400 | `{"error": "challengeId is required"}` |
| A-08 | Empty request body | `{}` | 400 | Validation error |
| A-09 | userId as string | userId="abc" | 400 | Type validation error |
| A-10 | Negative userId | userId=-1 | 400 | Validation error |
| A-11 | userId = 0 | userId=0 | 400 | Validation error |
| A-12 | Server error simulation | Valid input, DB down | 500 | `{"error": "Internal Server Error"}` |
| A-13 | Expired challenge | challengeId of expired challenge | 404/409 | Challenge not available |
| A-14 | Inactive/upcoming challenge | challengeId not yet started | 400 | Challenge not yet active |
| A-15 | Extra fields in body | userId, challengeId + extra fields | 200 | Extra fields ignored |

---

## Validation Checklist

- [ ] Response Content-Type is `application/json`
- [ ] Response time < 2000ms for 200 responses
- [ ] 200 response contains success message and challengeId
- [ ] 401 response does NOT expose internal stack trace
- [ ] 404 response does NOT reveal whether challenge exists for security
- [ ] 409 response is idempotent (calling again returns same 409)
- [ ] 500 response logs error server-side without exposing internals
- [ ] All error responses follow consistent error schema `{"error": "..."}`
- [ ] userId and challengeId are validated as positive integers
- [ ] Request body is validated before DB query

---

## Negative Scenarios

| Scenario | Details |
|----------|---------|
| SQL Injection in userId | `userId: "1; DROP TABLE users"` → should return 400, not execute |
| XSS in challengeId | `challengeId: "<script>alert(1)</script>"` → sanitized/rejected |
| Very large userId | `userId: 999999999999999` → handled without overflow |
| Null values | `userId: null` → 400 validation error |
| Boolean values | `userId: true` → 400 type error |
| Concurrent duplicate joins | Two simultaneous requests for same user+challenge → only one 200, one 409 |
| Rate limiting | 100 requests/second from same IP → 429 Too Many Requests |

---

## Security Considerations

| # | Concern | Mitigation |
|---|---------|------------|
| S-01 | Authentication bypass | All endpoints must require valid JWT/OAuth token |
| S-02 | IDOR (Insecure Direct Object Reference) | userId in token must match userId in request body |
| S-03 | SQL Injection | Use parameterized queries / ORM |
| S-04 | Mass Assignment | Whitelist only allowed fields (userId, challengeId) |
| S-05 | Sensitive data in response | Never return passwords, tokens, or PII in response |
| S-06 | Rate Limiting | Implement per-user and per-IP rate limits |
| S-07 | HTTPS enforcement | API must only be accessible over TLS 1.2+ |
| S-08 | Error message leakage | 500 errors must not expose stack traces or DB details |
| S-09 | Replay attacks | Use short-lived tokens with nonce or timestamp validation |
| S-10 | CORS policy | Restrict allowed origins to known frontend domains |

---

## Automation Strategy

**Tool Recommendation:** RestAssured (Java) or Postman + Newman (CI/CD)

**Approach:**
1. Create a base request spec with auth headers and base URL
2. Parameterize test data (userId, challengeId, expected status)
3. Use TestNG DataProvider or Postman Collection Runner for data-driven tests
4. Integrate with CI/CD pipeline (GitHub Actions / Jenkins)
5. Assert: status code, response body schema, response time

**Sample RestAssured Test Structure:**
```java
given()
    .header("Authorization", "Bearer " + validToken)
    .contentType(ContentType.JSON)
    .body("{\"userId\":1234,\"challengeId\":1001}")
.when()
    .post("/api/v1/challenge/join")
.then()
    .statusCode(200)
    .body("message", equalTo("Successfully joined challenge"))
    .time(lessThan(2000L));
```

**CI Integration:** Run API tests on every PR merge to `main` branch using Newman:
```bash
newman run GOQii_Challenge_API.postman_collection.json -e prod.env.json --reporters cli,junit
```
