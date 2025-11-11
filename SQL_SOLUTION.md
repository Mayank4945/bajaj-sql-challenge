# SQL Solution

## Problem
Count the number of employees who are younger than each employee within their department.

## Query
```sql
SELECT 
    e1.EMP_ID, 
    e1.FIRST_NAME, 
    e1.LAST_NAME, 
    d.DEPARTMENT_NAME, 
    COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT 
FROM EMPLOYEE e1 
JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID 
LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB 
GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME 
ORDER BY e1.EMP_ID DESC
```

## Explanation

**Approach:** Self-join on the EMPLOYEE table

**Key Logic:**
- `e1` - Current employee being evaluated
- `e2` - Other employees in the same department
- `e2.DOB > e1.DOB` - Finds younger employees (later birth date)
- `LEFT JOIN` - Includes employees with no younger colleagues (count = 0)
- `COUNT(e2.EMP_ID)` - Counts younger employees per person

**Grouping:** By employee ID, name, and department to aggregate counts

**Ordering:** EMP_ID descending as required

## Example

For employee John Williams (DOB: 1980-05-15) in Engineering:
- Michael Smith (DOB: 1985-02-10) is younger
- Result: YOUNGER_EMPLOYEES_COUNT = 1
