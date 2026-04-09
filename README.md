# Student Performance Analysis System

A full-stack application for managing student performance data with role-based access control.

## Features

- **Admin Dashboard**: Manage users, students, and system settings
- **Teacher Dashboard**: View student performance, add grades, generate reports
- **Student Dashboard**: View personal performance, assignments, and recommendations
- **Authentication**: Secure login/signup with JWT tokens
- **CRUD Operations**: Full Create, Read, Update, Delete functionality
- **Data Visualization**: Charts and analytics for performance insights

## Tech Stack

### Backend
- **Java 21 LTS** (Latest Long-Term Support)
- **Spring Boot 3.5.1** (Latest stable)
- **Spring Data JPA** with Hibernate
- **MySQL 8.0+** database
- **Spring Security** for authentication
- **Maven** for build management

### Frontend
- **React 18** with Vite
- **React Router** for navigation
- **Axios** for API calls
- **CSS Modules** for styling
- **Chart.js** for data visualization

## Prerequisites

1. **Java 21 JDK**: Download from [Oracle JDK](https://www.oracle.com/java/technologies/javase/jdk21-archive-downloads.html) or [Eclipse Temurin](https://adoptium.net/temurin/releases/)
2. **MySQL 8.0+**: Download from [MySQL Community Server](https://dev.mysql.com/downloads/mysql/)
3. **MySQL Workbench**: Download from [MySQL Workbench](https://dev.mysql.com/downloads/workbench/)
4. **Node.js 18+**: Download from [Node.js](https://nodejs.org/)
5. **Git**: For version control

## Database Setup

### 1. Install MySQL Server
- Download and install MySQL 8.0+ from the official website
- During installation, set root password as `root` (or update `application.properties` accordingly)

### 2. Create Database (Optional - Auto-created)
The application will automatically create the database `student_performance_db` on first run.

### 3. Default Data
The application includes default data:
- **1 Admin User**: `admin@school.edu` / `admin123`
- **1 Teacher**: `faculty@school.edu` / `faculty123`
- **15 Students**: All with password `student123`
- **90 Performance Records**: Sample grades for 6 subjects each

## Installation & Setup

### 1. Clone Repository
```bash
git clone <your-github-repo-url>
cd student-performance-analysis
```

### Separate Frontend and Backend Repositories
If you want separate Git repositories:
- Use the root folder as the frontend repository
- Use `backend/` as the backend repository
- Create two GitHub repos and add remotes separately

Example:
```bash
# Frontend repo
cd /path/to/project
git remote add origin https://github.com/your-user/frontend-repo.git
git push -u origin main

# Backend repo
cd /path/to/project/backend
git init
git remote add origin https://github.com/your-user/backend-repo.git
git add .
git commit -m "Initial backend commit"
git push -u origin main
```

### 2. Backend Setup
```bash
cd backend
# Ensure Java 21 is set as JAVA_HOME
java -version  # Should show Java 21
mvn clean compile
```

### 3. Frontend Setup
```bash
# From project root
npm install
```

## Running the Application

### Option 1: Development Mode (Recommended)

#### Terminal 1: Start Backend
```bash
cd backend
mvn spring-boot:run
```
Backend will start on `http://localhost:8080`

#### Terminal 2: Start Frontend
```bash
npm run dev
```
Frontend will start on `http://localhost:5173`

### Option 2: Production Mode

#### Build Frontend
```bash
npm run build
```

#### Package Backend
```bash
cd backend
mvn clean package -DskipTests
```

#### Run Backend (includes frontend)
```bash
java -jar target/student-performance-backend-1.0.0.jar
```
Application will be available at `http://localhost:8080`

## Database Connection Walkthrough

### 1. Start MySQL Server
- **Windows**: Start MySQL from Services or MySQL Workbench
- **Verify**: Open MySQL Workbench and connect to `localhost:3306` with root/root

### 2. Run Backend First Time
```bash
cd backend
mvn spring-boot:run
```
- Application will connect to MySQL
- Auto-create database `student_performance_db`
- Seed default data (admin, teacher, students, performance records)

### 3. Verify Database in MySQL Workbench
1. Open MySQL Workbench
2. Connect to `localhost:3306` (user: root, password: root)
3. Select database: `student_performance_db`
4. View tables:
   - `user` (admin, teacher, students)
   - `student` (student details)
   - `performance` (grade records)

### 4. Sample CRUD Operations

#### View Admin User
```sql
SELECT * FROM user WHERE role = 'admin';
```

#### View All Students
```sql
SELECT * FROM student;
```

#### View Performance Data
```sql
SELECT s.name, p.subject, p.final_score
FROM student s
JOIN performance p ON s.student_id = p.student_id
ORDER BY s.name, p.subject;
```

#### Add New Student (via API)
Use the frontend signup or admin panel to add students.

#### Update Student Grade (via API)
Teachers can update grades through the application interface.

## API Endpoints

### Authentication
- `POST /auth/login` - User login
- `POST /auth/signup` - User registration

### Students
- `GET /students` - Get all students (Admin/Teacher)
- `GET /students/{id}` - Get student details
- `POST /students` - Add new student (Admin)
- `PUT /students/{id}` - Update student (Admin)
- `DELETE /students/{id}` - Delete student (Admin)

### Performance
- `GET /performance/student/{studentId}` - Get student performance
- `POST /performance` - Add performance record (Teacher)
- `PUT /performance/{id}` - Update performance record (Teacher)

## User Accounts for Testing

### Admin
- **Email**: admin@school.edu
- **Password**: admin123
- **Role**: Administrator

### Teacher
- **Email**: faculty@school.edu
- **Password**: faculty123
- **Role**: Teacher

### Students (Sample)
- **Email**: aarav@school.edu
- **Password**: student123
- **Role**: Student

## Deployment

### 1. Build for Production
```bash
# Frontend
npm run build

# Backend
cd backend
mvn clean package -DskipTests
```

### 2. Deploy JAR
```bash
java -jar backend/target/student-performance-backend-1.0.0.jar
```

### 3. Environment Variables
Create `.env` file for production:
```
VITE_API_URL=http://your-server:8080
```

## Troubleshooting

### Backend Won't Start
- Check Java 21 installation: `java -version`
- Verify MySQL is running
- Check database connection in `application.properties`

### Frontend Won't Connect to Backend
- Ensure backend is running on port 8080
- Check Vite proxy configuration in `vite.config.js`

### Database Connection Issues
- Verify MySQL server is running
- Check credentials in `application.properties`
- Ensure database `student_performance_db` exists

## Contributing

1. Fork the repository
2. Create feature branch: `git checkout -b feature-name`
3. Commit changes: `git commit -m 'Add feature'`
4. Push to branch: `git push origin feature-name`
5. Create Pull Request

## License

This project is licensed under the MIT License.