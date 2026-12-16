CREATE DATABASE IF NOT EXISTS employee_management;
USE employee_management;
-- Run the application once first so Hibernate creates the tables, then run the sample INSERT statements.
INSERT INTO admins (name,email,password) VALUES ('Admin','admin@gmail.com','admin123');
INSERT INTO departments (department_name,location) VALUES
('Human Resources','Kochi'),('Information Technology','Kochi'),('Finance','Ernakulam'),('Sales and Marketing','Thrissur');
INSERT INTO employees (name,email,password,phone,gender,designation,salary,joining_date,address,department_id) VALUES
('Arjun Menon','arjun@gmail.com','arjun123','9876543210','Male','Software Developer',45000,'2024-06-10','Kakkanad, Kochi',2),
('Anjali Nair','anjali@gmail.com','anjali123','9876501234','Female','HR Executive',38000,'2023-11-01','Edappally, Kochi',1),
('Rahul Das','rahul@gmail.com','rahul123','9898989898','Male','Accountant',40000,'2025-01-15','Aluva, Ernakulam',3);
INSERT INTO leave_requests (employee_id,leave_type,from_date,to_date,reason,status,applied_date) VALUES
(1,'Sick Leave','2026-12-01','2026-12-02','Fever','Approved','2026-11-30'),
(2,'Casual Leave','2026-12-20','2026-12-20','Family function','Pending','2026-12-10');

-- Run once on an existing database to allow longer leave explanations.
ALTER TABLE leave_requests MODIFY COLUMN reason TEXT;
