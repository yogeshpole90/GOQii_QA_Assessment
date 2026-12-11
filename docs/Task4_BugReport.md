# Task 4 – Bug Hunt: GOQii Mobile Application

> **Note:** Bugs identified through exploratory testing of the GOQii app (Android).  
> Testing duration: ~30 minutes. Device: Android smartphone.

---

## Bug Report

---

### BUG-001: Step count not updating in real-time on dashboard

| Field | Details |
|-------|---------|
| **Title** | Step count on home dashboard does not refresh without manual pull-to-refresh |
| **Severity** | High |
| **Priority** | High |
| **Component** | Dashboard / Step Tracking |

**Steps to Reproduce:**
1. Open GOQii app
2. Walk 500+ steps with phone in hand
3. Observe step count on home dashboard

**Expected Result:** Step count updates automatically every 1–2 minutes  
**Actual Result:** Step count remains stale until user manually pulls down to refresh

---

### BUG-002: Leaderboard shows incorrect rank after points update

| Field | Details |
|-------|---------|
| **Title** | Leaderboard rank does not update immediately after earning points |
| **Severity** | Medium |
| **Priority** | High |
| **Component** | Leaderboard |

**Steps to Reproduce:**
1. Complete a daily goal and earn points
2. Navigate to Leaderboard immediately

**Expected Result:** Updated rank reflecting new points  
**Actual Result:** Old rank displayed; requires app restart to reflect correct rank

---

### BUG-003: "Redeem" button active even with insufficient points

| Field | Details |
|-------|---------|
| **Title** | Redeem button is not disabled when user has insufficient points |
| **Severity** | High |
| **Priority** | High |
| **Component** | Rewards Store |

**Steps to Reproduce:**
1. Ensure points balance is less than item cost
2. Navigate to Rewards Store
3. Tap on a reward item
4. Observe the Redeem button state

**Expected Result:** Redeem button should be greyed out / disabled  
**Actual Result:** Redeem button is active; tapping shows error only after API call

---

### BUG-004: App crashes when sharing achievement on Instagram Stories

| Field | Details |
|-------|---------|
| **Title** | App crashes when attempting to share achievement to Instagram Stories |
| **Severity** | Critical |
| **Priority** | High |
| **Component** | Social Sharing |

**Steps to Reproduce:**
1. Complete a challenge milestone
2. Tap "Share Achievement"
3. Select "Instagram Stories"

**Expected Result:** Instagram Stories share sheet opens  
**Actual Result:** App crashes immediately (Force Close)

---

### BUG-005: UI – Text truncated on small screen devices (4.7" screen)

| Field | Details |
|-------|---------|
| **Title** | Challenge name text is truncated without ellipsis on small screens |
| **Severity** | Low |
| **Priority** | Medium |
| **Component** | UI / Challenges List |

**Steps to Reproduce:**
1. Use device with 4.7" screen (e.g., iPhone SE)
2. Navigate to Challenges list
3. Observe challenge names

**Expected Result:** Long names truncated with "..." at end  
**Actual Result:** Text is cut off abruptly mid-word with no ellipsis

---

### BUG-006: UX – No confirmation dialog before leaving an active challenge

| Field | Details |
|-------|---------|
| **Title** | User can accidentally leave an active challenge with no confirmation prompt |
| **Severity** | Medium |
| **Priority** | Medium |
| **Component** | UX / Challenge Management |

**Steps to Reproduce:**
1. Join an active challenge
2. Navigate to challenge details
3. Tap "Leave Challenge"

**Expected Result:** Confirmation dialog: "Are you sure you want to leave? Your progress will be lost."  
**Actual Result:** Challenge is left immediately with no confirmation

---

### BUG-007: Performance – App takes 8+ seconds to load Rewards Store

| Field | Details |
|-------|---------|
| **Title** | Rewards Store screen has excessive load time (8–10 seconds) |
| **Severity** | Medium |
| **Priority** | High |
| **Component** | Performance / Rewards Store |

**Steps to Reproduce:**
1. Open GOQii app
2. Navigate to Rewards Store

**Expected Result:** Page loads within 3 seconds  
**Actual Result:** Loading spinner visible for 8–10 seconds before content appears

---

### BUG-008: Accessibility – No content description on icon buttons

| Field | Details |
|-------|---------|
| **Title** | Icon-only buttons (share, sync, settings) have no accessibility labels |
| **Severity** | Medium |
| **Priority** | Medium |
| **Component** | Accessibility |

**Steps to Reproduce:**
1. Enable TalkBack (Android accessibility)
2. Navigate to home dashboard
3. Focus on icon buttons (sync, share, settings)

**Expected Result:** TalkBack reads descriptive label (e.g., "Sync steps button")  
**Actual Result:** TalkBack reads "Button" with no context

---

### BUG-009: Notification tapping does not deep-link to correct screen

| Field | Details |
|-------|---------|
| **Title** | Tapping "Goal Completed" push notification opens app home instead of challenge progress screen |
| **Severity** | Medium |
| **Priority** | Medium |
| **Component** | Push Notifications / Deep Linking |

**Steps to Reproduce:**
1. Complete daily step goal
2. Receive "Goal Completed" push notification
3. Tap the notification

**Expected Result:** App opens directly to challenge progress/summary screen  
**Actual Result:** App opens to home dashboard

---

### BUG-010: UX – No empty state message on Leaderboard when no participants

| Field | Details |
|-------|---------|
| **Title** | Leaderboard shows blank white screen when no other participants have joined |
| **Severity** | Low |
| **Priority** | Low |
| **Component** | UX / Leaderboard |

**Steps to Reproduce:**
1. Join a newly created challenge with no other participants
2. Navigate to Leaderboard

**Expected Result:** Friendly empty state: "Be the first on the leaderboard! Invite friends to join."  
**Actual Result:** Blank white screen with no message
