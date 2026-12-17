# Write your MySQL query statement below
SELECT eu.unique_id , em.name
FROM Employees as em
LEFT JOIN EmployeeUNI as eu
ON em.id = eu.id ;
