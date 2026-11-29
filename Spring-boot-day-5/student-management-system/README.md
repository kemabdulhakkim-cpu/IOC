# Student Management System — Day 5

A Spring Boot REST API with MongoDB persistence and JWT-based authentication. Built for Java 17 and Spring Boot 3.4.5.

## Requirements
- JDK 17 or newer
- MongoDB Community Server running locally, or a MongoDB Atlas connection string
- VS Code with Extension Pack for Java and Spring Boot Extension Pack (recommended)
- Maven 3.9+ installed (`mvn -v`)

## Open and run in VS Code
1. Extract this folder into your training repository under `Spring Boot/Spring boot day 5/`.
2. In VS Code choose **File → Open Folder** and open `student-management-system` (the folder containing `pom.xml`).
3. Start MongoDB. The default connection is `mongodb://localhost:27017/studentdb_day5`.
4. Open the VS Code terminal in the project folder and run:
   ```powershell
   mvn clean spring-boot:run
   ```
5. The API starts at `http://localhost:8085`.

If Maven is not installed, install Maven or import the project using the VS Code Java extensions. For MongoDB Atlas, set the connection string before starting:
```powershell
$env:MONGODB_URI="mongodb+srv://<username>:<password>@<cluster>/<database>?retryWrites=true&w=majority"
mvn spring-boot:run
```

## API flow (use Postman or Thunder Client)
All request bodies use JSON. First register, then log in and copy the token. Student endpoints require the token.

### 1. Register — public
`POST http://localhost:8085/api/auth/register`
```json
{
  "name": "Arun Kumar",
  "email": "arun@example.com",
  "password": "Password@123"
}
```

### 2. Login — public
`POST http://localhost:8085/api/auth/login`
```json
{
  "email": "arun@example.com",
  "password": "Password@123"
}
```
Copy the `token` value from the response.

### 3. Authorize protected endpoints
In Postman select **Authorization → Bearer Token** and paste the token. Alternatively add this header:
`Authorization: Bearer <your-token>`

### 4. Student endpoints — JWT required
| Method | URL | Purpose |
|---|---|---|
| POST | `/api/students` | Add a student |
| GET | `/api/students` | List all students |
| GET | `/api/students/{id}` | Get one student |
| GET | `/api/students?name=arun` | Search by name |
| PUT | `/api/students/{id}` | Update a student |
| DELETE | `/api/students/{id}` | Delete a student |

Student create/update JSON:
```json
{
  "name": "Arun Kumar",
  "email": "arun.student@example.com",
  "course": "Artificial Intelligence",
  "age": 21
}
```

## MongoDB collections
- `users`: registered accounts; passwords are stored as BCrypt hashes.
- `students`: student records.

Database name by default: `studentdb_day5`.

## GitHub — push this Day 5 project
Run these commands from the `student-management-system` folder. Create an empty GitHub repository first, then replace the URL below with your repository URL:
```powershell
git init
git add .
git commit -m "Add Day 5 Student Management System with JWT and MongoDB"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/YOUR-REPOSITORY.git
git push -u origin main
```
If your entire `Ioc-Training-main` folder is already one Git repository, do **not** run `git init` inside this project. Instead, go to the training repository root and run:
```powershell
git add "Spring Boot/Spring boot day 5/student-management-system"
git commit -m "Add Day 5 Student Management System"
git push
```

## Configuration and security notes
- Default port: `8085` (Day 4 screenshot uses `8084`, so this project avoids that port conflict).
- Default MongoDB database: `studentdb_day5`.
- JWT expiry: 24 hours by default.
- Set `JWT_SECRET` to a private, sufficiently long secret in real deployments. Do not commit production secrets or database credentials.
- This is a learning project. Add role-based authorization, rate limiting, HTTPS, refresh-token handling, and production-grade error handling before deploying publicly.
