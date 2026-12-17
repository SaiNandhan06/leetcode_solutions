# Write your MySQL query statement below
SELECT pt.product_name , sl.year, sl.price
FROM Sales as sl
INNER JOIN Product as pt
ON sl.product_id = pt.product_id;
