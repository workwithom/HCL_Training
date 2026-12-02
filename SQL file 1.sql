show databases;
create database HCL;


use  HCL;
show tables;

create table books (
	 book_id int(20) PRIMARY KEY,
     book_name char(50) 
     );
    
    
CREATE TABLE department (
    dept_id INT(20) PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL,
    location VARCHAR(50)
);  

ALTER TABLE department 
RENAME TO Department;

ALTER TABLE Department 
CHANGE dept_id Dept_id int ;

ALTER TABLE Department 
CHANGE dept_name Dept_name VARCHAR(50);

DELETE FROM Department;
    
 CREATE TABLE Student (
	S_id INT PRIMARY KEY,
    S_name VARCHAR(50) NOT NULL , 
    Email VARCHAR(50) NOT NULL,
    Age INT ,
    Dept_id INT, 
    FOREIGN KEY (Dept_id) REFERENCES Department(Dept_id));
    
    
create table Course (
	C_id int Primary key,
    C_name VARCHAR(50) not null,
    credits int);
    
    
    
create table Enrollment (
	S_id int,
    C_id int,
    marks int,
    primary key(S_id , C_id),
    foreign key (S_id ) references Student(S_id),
    foreign key (C_id) references Course( C_id)
    );
    
   
INSERT INTO Department (Dept_id, Dept_name, location)
VALUES 
    (4, 'IT', 'LNCT'),
    (5, 'ECE', 'LNCTE'),
    (6, 'ME', 'LNCT'),
    (7, 'CE', 'LNCT&S'),
    (8, 'DS', 'LNCTE');
   
INSERT INTO Student (S_id, S_name, Email, Age, Dept_id)
VALUES 
    (101, 'Aarav Sharma', 'aarav.sharma@lnct.in', 20, 1),
    (102, 'Priya Verma', 'priya.verma@lnct.in', 19, 2),
    (103, 'Rohan Gupta', 'rohan.gupta@lnct.in', 21, 1),
    (104,'Ananya Singh', 'ananya.singh@lnct.in', 20, 4),
    (105, 'Vikram Patel', 'vikram.patel@lnct.in', 22, 5);
    
    
INSERT INTO Course (C_id, C_name, credits)
VALUES 
    (201, 'Database Management Systems', 4),
    (202, 'Data Structures and Algorithms', 4),
    (203, 'Machine Learning', 3),
    (204, 'Operating Systems', 4),
    (205, 'Computer Networks', 3);

UPDATE Department set Dept_id = 1 where Dept_id = 101;
UPDATE Department set Dept_id = 2 where Dept_id = 102;
UPDATE Department set Dept_id = 3 where Dept_id = 103;
UPDATE Department set Dept_id = 4 where Dept_id = 104;
UPDATE Department set Dept_id = 5 where Dept_id = 105;
UPDATE Department set Dept_id = 6 where Dept_id = 106;
UPDATE Department set Dept_id = 7 where Dept_id = 107;
UPDATE Department set Dept_id = 8 where Dept_id = 108;





    
SELECT * FROM Department;
SELECT * FROM Student;
SELECT * FROM Course;
SELECT S_id FROM student;

INSERT INTO Enrollment VALUES
(101, 201, 85),
(101, 202, 90),
(102, 201, 78),
(103, 203, 88);


INSERT INTO Enrollment VALUES
(102, 203, 91),
(103, 201, 81),
(103, 204, 69),
(104, 202, 84),
(104, 203, 78),
(105, 201, 95),
(105, 204, 82);



#1st
SELECT
    s.S_id,
    s.S_name,
    d.Dept_name
FROM Student s
INNER JOIN Department d
ON s.Dept_id = d.Dept_id;


#2nd 
SELECT 
    s.S_id,
    s.S_name,
    c.C_name
FROM Student s
INNER JOIN Enrollment e
ON s.S_id = e.S_id
INNER JOIN Course c
ON e.C_id = c.C_id
WHERE c.C_name = 'Java';

#3rd
SELECT
    s.S_id,
    s.S_name,
    c.C_name,
    e.marks
FROM Student s
INNER JOIN Enrollment e
ON s.S_id = e.S_id
INNER JOIN Course c
ON e.C_id = c.C_id
WHERE e.marks > 75;

#4th
SELECT
    c.C_id,
    c.C_name,
    COUNT(e.S_id) AS Total_Students
FROM Course c
LEFT JOIN Enrollment e
ON c.C_id = e.C_id
GROUP BY c.C_id, c.C_name;