CREATE DATABASE job_portal;

USE job_portal;

CREATE TABLE users(
id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(100),
email VARCHAR(100),
password VARCHAR(100),
role VARCHAR(20),
skills TEXT
);

CREATE TABLE jobs(
job_id INT PRIMARY KEY AUTO_INCREMENT,
title VARCHAR(100),
company VARCHAR(100),
required_skills TEXT,
location VARCHAR(100)
);

CREATE TABLE applications(
app_id INT PRIMARY KEY AUTO_INCREMENT,
user_id INT,
job_id INT,
status VARCHAR(50),
FOREIGN KEY(user_id) REFERENCES users(id),
FOREIGN KEY(job_id) REFERENCES jobs(job_id)
);