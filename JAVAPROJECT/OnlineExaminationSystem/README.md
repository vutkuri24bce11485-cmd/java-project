# Online Examination System

A Java-based Online Examination System that allows users to take tests, view results, and manage exams. The system is built with Java, MySQL, and follows the MVC architecture.

## Features

- **User Authentication**: Register and login functionality for students and administrators
- **Exam Management**: Create, update, and manage exams
- **Question Bank**: Add, edit, and delete questions
- **Take Exams**: Students can take timed exams
- **Results**: View exam results and performance analytics
- **Database Integration**: Uses MySQL for data persistence
- **Connection Pooling**: Efficient database connection management

## Prerequisites

- Java 11 or higher
- MySQL Server 8.0 or higher
- Maven 3.6 or higher
- Git (optional, for version control)

## Setup Instructions

### 1. Database Setup

1. Make sure MySQL Server is installed and running
2. Create a new database:
   ```sql
   CREATE DATABASE online_exam_db;
   ```
3. Import the database schema from `database_schema.sql`

### 2. Configuration

Update the database connection details in `src/main/java/com/exam/util/DatabaseConnection.java` if needed:

```java
private static final String URL = "jdbc:mysql://localhost:3306/online_exam_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
private static final String USER = "root";
private static final String PASSWORD = "your_password_here";
```

### 3. Build the Project

```bash
mvn clean install
```

### 4. Run the Application

To run the main application:

```bash
mvn exec:java -Dexec.mainClass="com.exam.OnlineExamSystem"
```

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/exam/
│   │       ├── controller/    # Controllers for handling requests
│   │       ├── model/         # Data models
│   │       ├── service/       # Business logic
│   │       ├── util/          # Utility classes
│   │       └── OnlineExamSystem.java  # Main application class
│   └── resources/             # Configuration files, if any
└── test/
    └── java/
        └── com/exam/          # Test classes
```

## Running Tests

To run the test suite:

```bash
mvn test
```

## Database Schema

The database includes the following main tables:

- `users` - Stores user information
- `exams` - Contains exam details
- `questions` - Stores questions for exams
- `results` - Tracks exam results

## Contributing

1. Fork the repository
2. Create a new branch (`git checkout -b feature-branch`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature-branch`)
5. Create a new Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

For support, please contact [Your Email] or open an issue in the repository.
