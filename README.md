# Employee Database App

A Java-based console application to manage employee records using JDBC with Oracle/MySQL.  
It demonstrates full CRUD operations (Create, Read, Update, Delete) while following SQL best practices and secure database connectivity.

## Features
- Add a new employee
- View all employees
- Update employee details (ename, job, salary, deptno)
- Delete employee records
- Uses `PreparedStatement` to prevent SQL injection
- Handles database resources efficiently

## Technologies Used
- **Java**
- **JDBC**
- **Oracle / MySQL**
- **SQL**

## Setup Instructions
1. **Database Setup**
   - Create a database (Oracle/MySQL).
   - Create the `employee` table:
     ```sql
     CREATE TABLE employee (
         empno INT PRIMARY KEY,
         ename VARCHAR(50) NOT NULL,
         job VARCHAR(50),
         sal NUMBER(10, 2),
         deptno INT
     );
     ```

2. **Configure Database Connection**
   - Update DB credentials in `DB_Connection.java`:
     ```java
     private final String URL = "jdbc:oracle:thin:@localhost:1521:orcl";
     private final String uName = "username";
     private final String pWord = "password";
     ```

3. **Run the Application**
   - Compile:
     ```bash
     javac Employee_Database_App/*.java
     ```
   - Run:
     ```bash
     java Employee_Database_App.Main
     ```

## Example Usage
