<div align="center">

# 👩‍💼 Employee Management System

**A Java console application that updates employee records in MySQL using JDBC**

</div>

---

## ✨ Features

- ✏️ Update an employee's name and salary by employee ID
- ⚙️ Call a MySQL stored procedure using `CallableStatement`
- 🔒 Read the database password from an environment variable
- 🛡️ Handle database exceptions and close database resources

## 🔄 How It Works

```mermaid
flowchart LR
    A[User enters details] --> B[Java application]
    B -->|JDBC| C[update_emp procedure]
    C --> D[(MySQL database)]
```

## 🛠️ Tech Stack

| Technology               | Purpose               |
| ------------------------ | --------------------- |
| Java                     | Application logic     |
| JDBC (MySQL Connector/J) | Database connectivity |
| MySQL                    | Data storage          |
| Eclipse IDE              | Development           |

## 🚀 Getting Started

1. Create a MySQL database named `employee`.
2. Create the employee table and the `update_emp` stored procedure.
3. Import the project into Eclipse.
4. Add the MySQL Connector/J JAR to the build path.
5. Open **Run Configurations → Environment** and add `DB_PASSWORD` with your MySQL password.
6. If your MySQL username is not `root`, change it in the code.
7. Run `CallableEmployee.java` as a Java application.

## 💻 Sample Input

```text
Enter Employee ID:
101
Enter Employee Name:
Asha
Enter Salary:
30000
```

## 🔮 Future Enhancements

- Add, view and delete employees
- Validate user input
