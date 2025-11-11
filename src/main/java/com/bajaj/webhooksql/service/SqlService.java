package com.bajaj.webhooksql.service;

import org.springframework.stereotype.Service;

@Service
public class SqlService {

    /**
     * Generates the SQL query to solve the problem:
     * Calculate the number of employees who are younger than each employee,
     * grouped by their respective departments.
     * 
     * The query uses a self-join to compare ages within the same department.
     */
    public String generateSqlQuery() {
        return "SELECT " +
                "e1.EMP_ID, " +
                "e1.FIRST_NAME, " +
                "e1.LAST_NAME, " +
                "d.DEPARTMENT_NAME, " +
                "COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT " +
                "FROM EMPLOYEE e1 " +
                "JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID " +
                "LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT AND e2.DOB > e1.DOB " +
                "GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME " +
                "ORDER BY e1.EMP_ID DESC";
    }

    /**
     * Alternative query explanation:
     * - e1 is the main employee we're counting for
     * - e2 is joined to find employees in the same department (e1.DEPARTMENT = e2.DEPARTMENT)
     * - e2.DOB > e1.DOB means e2 is younger (born after e1)
     * - LEFT JOIN ensures we get all employees even if no one is younger
     * - COUNT(e2.EMP_ID) counts younger employees (will be 0 if none exist)
     * - GROUP BY aggregates results per employee
     * - ORDER BY EMP_ID DESC sorts in descending order
     */
}
