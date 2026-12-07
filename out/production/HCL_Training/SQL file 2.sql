create database shirts_db;
use shirts_db;
show tables;

create table shirts ( shirt_id int primary key , article varchar(50) , color varchar(50) , shirt_size char , last_worn int );

desc shirts;

insert into shirts values (1 , "t-shirt" , "white" , 'S' , 100 ) , (2,"polo shirt" , "purple" , 'M' , 50); 
INSERT INTO shirts (shirt_id, article, color, shirt_size, last_worn) 
VALUES 
  (3, 'polo shirt', 'black', 'M', 10),
  (4, 'tank top', 'blue', 'S', 200),
  (5, 't-shirt', 'pink', 'S', 0),
  (6, 'polo shirt', 'red', 'M', 5),
  (7, 'tank top', 'white', 'S', 200),
  (8, 'tank top', 'blue', 'M', 15),
  (9, 'dress shirt', 'white', 'L', 30),
  (10, 'hoodie', 'grey', 'L', 2);
select article , color from shirts;
select * from shirts where shirt_size ='M';

UPDATE shirts SET shirt_size = 'L' WHERE article = "polo shirt";

SET SQL_SAFE_UPDATES = 0;

UPDATE shirts
SET last_worn = 0
WHERE last_worn = 15;


ALTER TABLE shirts MODIFY shirt_size VARCHAR(5);

UPDATE shirts
SET color = 'off-white', shirt_size = 'XS'
WHERE color = 'white';

delete from shirts where last_worn = 200; 
SET SQL_SAFE_UPDATES = 1;

select * from shirts;