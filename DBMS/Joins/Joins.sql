CREATE DATABASE ComDB;
USE ComDB;

CREATE TABLE Employee (
    e_id INT PRIMARY KEY,
    e_name VARCHAR(50),
    emp_salary INT,
    d_id INT
);

CREATE TABLE Department (
    d_id INT PRIMARY KEY,
    d_name VARCHAR(50)
);

ALTER TABLE Employee
ADD FOREIGN KEY (d_id) REFERENCES Department(d_id);

INSERT INTO Department VALUES
(101, 'IT'),
(102, 'Finance'),
(103, 'HR');
select * from Department;

INSERT INTO Employee VALUES
(1, 'Arun', 60000, 102),
(2, 'Priya', 86000, 102),
(3, 'Vasu', 20000, 101),
(4, 'Pooja', 50000, 101);
select * from Employee;

-- Inner join
SELECT
    e.e_id,
    e.e_name,
    e.emp_salary,
    d.d_name
FROM Employee e
INNER JOIN Department d
ON e.d_id = d.d_id;

-- Left join
SELECT
    e.e_id,
    e.e_name,
    e.emp_salary,
    d.d_name
FROM Employee e
LEFT JOIN Department d
ON e.d_id = d.d_id;

-- right join
SELECT
    e.e_id,
    e.e_name,
    e.emp_salary,
    d.d_name
FROM Employee e
RIGHT JOIN Department d
ON e.d_id = d.d_id;

-- full outer join
SELECT
    e.e_id,
    e.e_name,
    e.emp_salary,
    d.d_name
FROM Employee e
LEFT JOIN Department d
ON e.d_id = d.d_id
UNION
SELECT
    e.e_id,
    e.e_name,
    e.emp_salary,
    d.d_name
FROM Employee e
RIGHT JOIN Department d
ON e.d_id = d.d_id;

-- multiple join
CREATE TABLE Project (
    p_id INT PRIMARY KEY,
    p_name VARCHAR(50),
    e_id INT,
    FOREIGN KEY (e_id) REFERENCES Employee(e_id)
);

INSERT INTO Project VALUES
(1, 'AI Project', 1),
(2, 'Web Development', 2),
(3, 'Data Analysis', 3),
(4, 'Cloud Project', 4);
SELECT
    e.e_name,
    e.emp_salary,
    d.d_name,
    p.p_name
FROM Employee e
INNER JOIN Department d
ON e.d_id = d.d_id
INNER JOIN Project p
ON e.e_id = p.e_id;