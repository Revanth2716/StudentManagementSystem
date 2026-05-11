# 🎓 Student Management System

A **Java + SQLite** console application to manage student records with full **CRUD** operations — built as a portfolio project for MNC job applications.

---

## 📋 Features

| Feature | Description |
|---|---|
| ➕ Add Student | Add new student with validation |
| 📋 View All | Display all students in a formatted table |
| 🔍 Search | Search students by name |
| 🏫 Filter | Filter students by department |
| ✏️ Update | Update any student record by ID |
| 🗑️ Delete | Delete a student with confirmation |
| 💾 SQLite DB | Persistent data storage — no server needed |

---

## 🛠️ Tech Stack

- **Language:** Java 17
- **Database:** SQLite (via JDBC)
- **Build Tool:** Maven
- **Architecture:** DAO Pattern (Model → DAO → Service → Main)

---

## 🗂️ Project Structure

```
StudentManagementSystem/
├── src/main/java/com/sms/
│   ├── Main.java                  # Entry point & menu
│   ├── model/
│   │   └── Student.java           # Student entity
│   ├── dao/
│   │   ├── StudentDAO.java        # Interface
│   │   └── StudentDAOImpl.java    # SQL implementation
│   ├── service/
│   │   └── StudentService.java    # Business logic
│   └── util/
│       └── DBConnection.java      # DB connection
├── sql/
│   └── schema.sql                 # SQL reference queries
├── pom.xml                        # Maven config
└── .gitignore
```

---

## 🚀 How to Run

### Prerequisites
- Java 17+
- Maven 3.6+

### Steps

```bash
# 1. Clone the repository
git clone https://github.com/YOUR_USERNAME/StudentManagementSystem.git
cd StudentManagementSystem

# 2. Build the project
mvn clean package

# 3. Run the application
java -jar target/StudentManagementSystem-1.0.0.jar
```

---

## 📸 Sample Output

```
╔══════════════════════════════════════════╗
║     STUDENT MANAGEMENT SYSTEM v1.0       ║
╚══════════════════════════════════════════╝

┌─────────────────────────────┐
│         MAIN MENU            │
├─────────────────────────────┤
│  1. Add Student              │
│  2. View All Students        │
│  3. Search by Name           │
│  4. Filter by Department     │
│  5. View Student by ID       │
│  6. Update Student           │
│  7. Delete Student           │
│  0. Exit                     │
└─────────────────────────────┘
```

---

## 💡 Key Concepts Used

- **JDBC** — Java Database Connectivity
- **PreparedStatement** — Prevents SQL Injection
- **DAO Pattern** — Separation of concerns
- **SQLite** — Embedded, file-based relational database
- **Maven** — Dependency management & build

---

## 👤 Author

**Your Name**
- GitHub: [@YOUR_USERNAME](https://github.com/YOUR_USERNAME)
- LinkedIn: [your-linkedin](https://linkedin.com/in/your-linkedin)

---

## 📄 License

This project is open source under the [MIT License](LICENSE).
