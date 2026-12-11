# Task 6 – SQL Challenge

## Table: UserActivity

| Column | Type |
|--------|------|
| user_id | INT |
| activity | VARCHAR |
| steps | INT |
| created_date | DATETIME |

---

## Query 1: Latest Activity Record for Every User

```sql
SELECT user_id, activity, steps, created_date
FROM (
    SELECT *,
           ROW_NUMBER() OVER (PARTITION BY user_id ORDER BY created_date DESC) AS rn
    FROM UserActivity
) ranked
WHERE rn = 1;
```

**Explanation:** Uses `ROW_NUMBER()` window function partitioned by `user_id` and ordered by `created_date DESC` to assign rank 1 to the most recent record per user. Outer query filters to only rank 1 rows.

---

## Query 2: Users Who Completed More Than 10,000 Steps Today

```sql
SELECT user_id, SUM(steps) AS total_steps_today
FROM UserActivity
WHERE CAST(created_date AS DATE) = CAST(GETDATE() AS DATE)
GROUP BY user_id
HAVING SUM(steps) > 10000;
```

**Explanation:** Filters records to today's date using `CAST(created_date AS DATE)`, groups by user, and uses `HAVING` to return only users whose total steps today exceed 10,000.

> **Note:** Replace `GETDATE()` with `CURDATE()` for MySQL, or `CURRENT_DATE` for PostgreSQL.

---

## Query 3: Total Weekly Steps for Each User

```sql
SELECT
    user_id,
    DATEPART(YEAR, created_date)  AS year,
    DATEPART(WEEK, created_date)  AS week_number,
    SUM(steps)                    AS total_weekly_steps
FROM UserActivity
GROUP BY
    user_id,
    DATEPART(YEAR, created_date),
    DATEPART(WEEK, created_date)
ORDER BY user_id, year, week_number;
```

**Explanation:** Groups records by user, year, and ISO week number. `SUM(steps)` aggregates all step records within that week for each user.

> **Note:** For MySQL use `WEEK(created_date)` and `YEAR(created_date)`. For PostgreSQL use `EXTRACT(WEEK FROM created_date)`.

---

## Query 4: Identify Duplicate Activity Records

```sql
SELECT user_id, activity, steps, created_date, COUNT(*) AS duplicate_count
FROM UserActivity
GROUP BY user_id, activity, steps, created_date
HAVING COUNT(*) > 1;
```

**Explanation:** Groups all columns that define a "unique" activity record. Any group with `COUNT(*) > 1` indicates duplicate rows. Returns the duplicate values along with how many times they appear.

**To view the actual duplicate rows (with row IDs):**
```sql
SELECT *
FROM UserActivity
WHERE (user_id, activity, steps, created_date) IN (
    SELECT user_id, activity, steps, created_date
    FROM UserActivity
    GROUP BY user_id, activity, steps, created_date
    HAVING COUNT(*) > 1
)
ORDER BY user_id, created_date;
```
