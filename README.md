# Hospital Management System in Java

A Java-based Hospital Management System with GUI built using Swing and MySQL database connectivity.

## Features

- User registration and login system
- Dashboard interface for authenticated users
- Secure password hashing using SHA-256
- MySQL database integration for user data storage

## Project Structure

```
HMSystem/
├── src/
│   └── com/
│       └── hms/
│           └── imra/
│               ├── Main.java              # Application entry point
│               ├── LoginFrame.java         # Login GUI
│               ├── RegisterFrame.java      # Registration GUI
│               ├── DashboardFrame.java     # Dashboard GUI
│               ├── User.java               # User model
│               ├── UserDAO.java            # User data access object
│               ├── DBConnection.java       # Database connection handler
│               ├── HMS.java                # Core HMS functionality
│               ├── HMSGuiSimple.java       # Simple GUI implementation
│               └── a.java                  # Additional utility
├── bin/                                    # Compiled class files
├── .classpath                              # Eclipse classpath
├── .project                                # Eclipse project
└── .gitignore                              # Git ignore rules
```

## Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL Server
- MySQL Connector/J (JDBC driver)
- Eclipse IDE (optional, for development)

## Database Setup

1. Create a MySQL database named `userdb`
2. Create a `users` table with the following structure:

```sql
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(64) NOT NULL,
    email VARCHAR(100) NOT NULL
);
```

3. Update database credentials in `DBConnection.java`:
   - URL: `jdbc:mysql://localhost:3306/userdb`
   - USER: Your MySQL username
   - PASSWORD: Your MySQL password

## How to Run

### Using Eclipse:
1. Import the project into Eclipse
2. Add MySQL Connector JAR to the build path
3. Run `Main.java` as a Java application

### Using Command Line:
1. Compile the project:
```bash
javac -cp .;mysql-connector-j-9.3.0.jar src/com/hms/imra/*.java -d bin/
```

2. Run the application:
```bash
java -cp bin;mysql-connector-j-9.3.0.jar com.hms.imra.Main
```

## Usage

1. **Register**: Click "Go to Register" on the login screen to create a new account
2. **Login**: Enter your username and password to access the dashboard
3. **Dashboard**: View your welcome message and logout when done

## Security Features

- Passwords are hashed using SHA-256 before storage
- SQL injection prevention using PreparedStatement
- Input validation on all forms

## Dependencies

- MySQL Connector/J 9.3.0

## License

This project is open source and available for educational purposes.
