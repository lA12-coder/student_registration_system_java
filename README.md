# Student Registration System ✅

**Simple Jakarta EE web application** to register students and view the list of registered students.

---

## 🔧 Overview

- Project: **student_registration_system**
- Language: **Java 17**
- Frameworks / APIs: **Jakarta EE 10** (Servlets, JSP, JSTL)
- Build: **Maven (war)**
- Database: **MySQL** (JDBC)
- Purpose: Demonstrate a minimal student registration flow with server-side validation and a small DAO layer.

---

## 🚀 Features

- Register a student (name, email, year)
- Prevent duplicate emails
- View all students (latest first)
- Server-side validation and client-side validation (JS)
- Uses PreparedStatements to avoid SQL injection

---

## 📂 Project structure (important files)

- `pom.xml` — Maven build (Java 17; Jakarta EE API is provided scope)
- `src/main/java` — Java sources
  - `com.studentregistration.servlet.RegisterServlet` — `/register` (GET/POST)
  - `com.studentregistration.servlet.ShowAllServlet` — `/show_all` (GET)
  - `com.studentregistration.dao.DatabaseConnection` — JDBC connection helper
  - `com.studentregistration.dao.StudentDAO` — DB operations for `students`
  - `com.studentregistration.model.Student` — Model class
- `src/main/webapp` — JSP views and assets
  - `index.jsp`, `views/register.jsp`, `views/showAll.jsp`, `views/success.jsp`
  - `js/validation.js`, `css/style.css`
- `src/main/resources/META-INF/persistence.xml` — (present but not configured for JPA in this project)

---

## 🧩 Prerequisites

- Java 17 SDK
- Maven 3.6+
- A Jakarta EE 10 capable servlet container (e.g., **Tomcat 11+**) or a full Jakarta EE server (Payara / GlassFish compatible with Jakarta EE 10)
- MySQL server (or compatible) for the `students` table

---

## ⚙️ Database setup

This project expects a MySQL database. You can create the database and table with these SQL commands:

```sql
CREATE DATABASE student_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE student_db;

CREATE TABLE students (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  year INT NOT NULL
);
```

Configuration note:

- The project reads DB credentials from environment variables: `DB_URL`, `DB_USER`, `DB_PASSWORD`.
- If those are not set, `DatabaseConnection` falls back to internal defaults — **change these before deploying** and avoid committing secrets.

Example MySQL JDBC URL (default in code):

```
jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
```

### Set environment variables (PowerShell example)

```powershell
$env:DB_URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC"
$env:DB_USER = "root"
$env:DB_PASSWORD = "your_password_here"
```

Or configure them in your application server context (preferred for production).

---

## 📦 Build & Deploy

1. Build the WAR:

```bash
mvn clean package
```

2. The generated WAR will be at `target/student_registration_system-1.0-SNAPSHOT.war`.

3. Deploy the WAR to your servlet container (e.g., copy to `TOMCAT_HOME/webapps/` for Tomcat 11+).
4. Start (or restart) the server and open the app in your browser:

- Home: `http://localhost:8080/<context-path>/` (check Tomcat manager or the filename used as context)
- Register: `http://localhost:8080/<context-path>/register`
- View students: `http://localhost:8080/<context-path>/show_all`

---

## 📋 Important configuration reminders

- Add MySQL JDBC driver to your classpath or `pom.xml` if you want Maven to bundle it. Example dependency:

```xml
<dependency>
  <groupId>mysql</groupId>
  <artifactId>mysql-connector-j</artifactId>
  <version>8.1.0</version>
</dependency>
```

- The project uses the Jakarta EE API with `provided` scope — the server must provide Jakarta EE libraries.
- Do not commit database credentials or other secrets to version control.

---

## 🔍 How to test manually

1. Start server and ensure DB is reachable.
2. Open `/register` and submit valid student data.
3. Confirm success page and that `/show_all` displays the student.
4. Try registering with the same email — the app should show a validation error.

---

## 🛡️ Security & Notes

- Inputs are validated on the server and client; DB operations use PreparedStatements.
- For production, consider:
  - Using a connection pool (e.g., DataSource configured in the container)
  - Securing DB credentials using container-managed resources or secrets management
  - Adding CSRF protections for forms

---

## 🧪 Tests

- There are no automated tests included. Adding JUnit or integration tests would be a recommended next step.

---

## 🤝 Contributing

Contributions are welcome. Please open issues or pull requests with small focused changes and tests when possible.

---



