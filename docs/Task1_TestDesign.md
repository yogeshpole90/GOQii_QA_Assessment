# Task 1 – Test Design: 30-Day Fitness Challenge Feature

## Feature Overview
Users can join a challenge, sync daily steps, earn points, view leaderboard, redeem points, and share achievements.

---

## Functional Test Scenarios

| # | Scenario |
|---|----------|
| 1 | User can successfully join a 30-Day Fitness Challenge |
| 2 | User cannot join the same challenge twice |
| 3 | Daily steps sync correctly from wearable/mobile |
| 4 | Points are awarded after completing daily step goal |
| 5 | Leaderboard reflects correct rankings in real-time |
| 6 | User can redeem earned points in the rewards store |
| 7 | User can share achievements on social platforms |
| 8 | User can view their own challenge progress |
| 9 | Challenge ends automatically after 30 days |
| 10 | Notifications are sent for daily goal completion |

---

## Test Cases

### TC-001: Join Challenge
- **Precondition:** User is logged in, challenge is active
- **Steps:** Navigate to Challenges > Select 30-Day Fitness > Click Join
- **Expected:** Success message shown, challenge appears in "My Challenges"

### TC-002: Sync Daily Steps
- **Precondition:** User has joined challenge, wearable connected
- **Steps:** Complete 10,000 steps > Sync device
- **Expected:** Steps reflected in app within 5 minutes, goal marked complete

### TC-003: Earn Points
- **Precondition:** User completes daily step goal
- **Steps:** Verify points balance before and after goal completion
- **Expected:** Points balance increases by configured reward amount

### TC-004: Leaderboard Ranking
- **Precondition:** Multiple users in same challenge
- **Steps:** User A earns more points than User B > Check leaderboard
- **Expected:** User A ranked above User B

### TC-005: Redeem Points
- **Precondition:** User has sufficient points
- **Steps:** Go to Rewards Store > Select item > Click Redeem
- **Expected:** Points deducted, reward confirmation shown

### TC-006: Share Achievement
- **Precondition:** User completed a milestone
- **Steps:** Click Share > Select platform (WhatsApp/Instagram)
- **Expected:** Share dialog opens with pre-filled achievement message

---

## Boundary Conditions

| Condition | Value | Expected Behavior |
|-----------|-------|-------------------|
| Steps sync | 0 steps | No points awarded, goal not met |
| Steps sync | 9,999 steps | Goal not met (if goal = 10,000) |
| Steps sync | 10,000 steps | Goal met, points awarded |
| Steps sync | 10,001 steps | Goal met, no extra points |
| Steps sync | 99,999 steps | Accepted, capped at max display |
| Points redeem | Exact balance | Redemption succeeds, balance = 0 |
| Points redeem | Balance - 1 | Redemption fails with insufficient points error |
| Challenge day | Day 1 | Challenge starts, progress = 0% |
| Challenge day | Day 30 | Last day, challenge completes after sync |
| Challenge day | Day 31 | Challenge expired, join not allowed |

---

## Negative Test Cases

| # | Scenario | Expected |
|---|----------|----------|
| N-01 | Join challenge without login | Redirect to login page |
| N-02 | Join already-joined challenge | Error: "Already joined this challenge" |
| N-03 | Join expired/inactive challenge | Error: "Challenge not available" |
| N-04 | Sync steps with no wearable connected | Error: "No device connected" |
| N-05 | Redeem points with insufficient balance | Error: "Insufficient points" |
| N-06 | Redeem 0 points | Validation error |
| N-07 | Redeem negative points | Validation error |
| N-08 | View leaderboard with no participants | Empty state message shown |
| N-09 | Share with no internet connection | Offline error message |
| N-10 | Steps sync with corrupted data from device | Graceful error, no crash |

---

## Edge Cases

| # | Edge Case |
|---|-----------|
| E-01 | User syncs steps at 11:59 PM — should count for that day |
| E-02 | User changes timezone mid-challenge — steps counted in correct day |
| E-03 | Two step syncs in same minute — no duplicate points |
| E-04 | User uninstalls and reinstalls app — challenge progress preserved |
| E-05 | User joins challenge on Day 29 — only 2 days to complete |
| E-06 | Leaderboard with 1000+ participants — pagination works correctly |
| E-07 | Points redemption during server maintenance — transaction rolled back |
| E-08 | Wearable sends negative step count — rejected gracefully |
| E-09 | Multiple devices syncing simultaneously — no duplicate steps |
| E-10 | Challenge goal changed mid-challenge by admin — existing progress handled |

---

## Regression Areas

1. User authentication and session management
2. Points balance calculation across all earning/spending flows
3. Leaderboard ranking algorithm
4. Push notification delivery
5. Step sync from all supported wearable brands
6. Rewards store inventory and redemption
7. Social sharing deep links
8. Challenge enrollment and expiry logic

---

## Highest Risk Areas

| Risk Area | Reason |
|-----------|--------|
| Step sync accuracy | Core feature; incorrect data = wrong points = user trust loss |
| Points calculation | Financial impact if points over-awarded or lost |
| Leaderboard integrity | Competitive feature; ranking errors cause user complaints |
| Duplicate prevention | Double points or double redemption = business loss |
| Data privacy | Health data (steps) must be handled per GDPR/HIPAA guidelines |

---

## What Should Be Automated First?

**Priority 1 (Automate Immediately):**
- Login / Logout flow
- Join challenge API (POST /api/v1/challenge/join)
- Step sync API validation
- Points awarded after goal completion
- Leaderboard ranking update

**Priority 2 (Automate Next Sprint):**
- Rewards redemption flow
- Duplicate join prevention
- Boundary value tests for steps

**Priority 3 (Manual / Exploratory):**
- Social sharing (platform-dependent)
- Wearable device compatibility
- Accessibility testing
- Performance under load (use JMeter/k6)
