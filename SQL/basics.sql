-- create a table for employees
CREATE TABLE emp(
    emp_id INT PRIMARY KEY,
    first_name VARCHAR(30),
    last_name VARCHAR(30),
    department VARCHAR(50),
    salary DECIMAL(10,2),
    hire_date DATE
);

-- insert data into table