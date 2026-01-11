# Employee Management System

A desktop-based **Employee Management System** built using **Java Swing** and **JDBC**, designed to perform basic CRUD (Create, Read, Update, Delete) operations on employee records stored in a MySQL database.

---

## 📌 Project Description

The Employee Management System allows users to manage employee details through an interactive graphical interface.  
It provides options to add new employees, fetch individual or all employee records, update existing data, and delete employees from the system.

The application follows a modular structure where each operation opens in a separate window for better usability.

---

## ✨ Features

- Add new employee records  
- Fetch employee details by ID  
- Fetch all employees in a table format  
- Update employee information  
- Delete employee records  
- Clean and user-friendly Swing UI  
- Secure database operations using `PreparedStatement`  
- Proper navigation between windows  

---

## 🛠️ Technologies Used

- **Language:** Java  
- **GUI:** Java Swing & AWT  
- **Database:** MySQL  
- **Connectivity:** JDBC  
- **IDE:** Eclipse

---

## 🗄️ Database Configuration

**Database Name:** `task`  
**Table Name:** `emp`

### Table Structure
```sql
CREATE TABLE emp (
    id INT PRIMARY KEY,
    name VARCHAR(50),
    salary DOUBLE,
    department VARCHAR(50)
);
```

---

## ▶️ How to Run the Project

1. Install **Java JDK 8 or above**
2. Install and start **MySQL Server**
3. Create the database and table using the SQL provided above
4. Import the project into your IDE
5. Add **MySQL JDBC Connector** to the project build path
6. Run the `Mainpage.java` file

---

## 📖 Usage Guide

1. Launch the application → **Main Page** opens  
2. Choose any operation:  
   - Fetch Employee  
   - Fetch All Employees  
   - Add Employee  
   - Update Employee  
   - Delete Employee  
3. Each button opens a new window for the selected task  
4. After completing an operation, return to the main page  

---

## 👨‍💻 Author

**Tushar Sindhu**  
B.Tech – Computer Science Engineering  

---

## ✅ Conclusion

This project demonstrates how Java Swing applications interact with databases using JDBC and provides a solid foundation for desktop application development.
