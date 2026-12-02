CREATE DATABASE Comdb;
USE Comdb;
CREATE TABLE Department (
    Dept_ID VARCHAR(10) PRIMARY KEY,
    Dept_Name VARCHAR(50)
);
CREATE TABLE Employee (
    Emp_ID INT PRIMARY KEY,
    Emp_Name VARCHAR(50),
    Dept_ID VARCHAR(10),
    FOREIGN KEY (Dept_ID)
    REFERENCES Department(Dept_ID)
);
INSERT INTO Department VALUES
('D1', 'IT'),
('D2', 'HR'),
('D3', 'Sales');


INSERT INTO Employee VALUES
(101, 'Ravi', 'D1'),
(102, 'Kumar', 'D2'),
(103, 'Arun', 'D1'),
(104, 'Priya', 'D3');
SELECT * FROM Department;
SELECT * FROM Employee;
SELECT
    E.Emp_ID,
    E.Emp_Name,
    D.Dept_ID,
    D.Dept_Name
FROM Employee E
INNER JOIN Department D
ON E.Dept_ID = D.Dept_ID;
