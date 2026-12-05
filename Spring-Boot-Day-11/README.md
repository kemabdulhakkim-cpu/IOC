# Weekly Project 2 – Task Management Application
Spring Boot REST API to create, view, update, search, filter and delete tasks.

## Features
- Task title, description, status, priority and due date.
- Create, list, get by ID, update and delete.
- Quick status update endpoint.
- Filter by status (`TODO`, `IN_PROGRESS`, `COMPLETED`) and priority (`LOW`, `MEDIUM`, `HIGH`, `URGENT`).
- Search by task title.
- H2 file database; no MySQL installation required.

## Run from D:\Ioc-Training-main
```powershell
& ".\mvnw.cmd" -f ".\Weekly-Project-2-Task-Management-Application\pom.xml" clean test
& ".\mvnw.cmd" -f ".\Weekly-Project-2-Task-Management-Application\pom.xml" spring-boot:run
```
App: http://localhost:8088 | H2 console: http://localhost:8088/h2-console
JDBC URL: `jdbc:h2:file:./data/taskmanagerdb`, user `sa`, blank password.

## Endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | `/api/tasks` | Create |
| GET | `/api/tasks` | List/filter/search |
| GET | `/api/tasks/{id}` | Get one |
| PUT | `/api/tasks/{id}` | Update |
| PATCH | `/api/tasks/{id}/status` | Change status |
| DELETE | `/api/tasks/{id}` | Delete |

Filter examples: `/api/tasks?status=TODO`, `/api/tasks?priority=HIGH`, `/api/tasks?search=report`.

## PowerShell examples
Create:
```powershell
$task = @{ title="Complete Spring Boot assignment"; description="Implement task API"; status="TODO"; priority="HIGH"; dueDate="2026-12-10" } | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8088/api/tasks" -Method POST -ContentType "application/json" -Body $task
```
List:
```powershell
Invoke-RestMethod -Uri "http://localhost:8088/api/tasks" -Method GET
```
Change status (replace 1 with returned task ID):
```powershell
$b = @{status="IN_PROGRESS"} | ConvertTo-Json
Invoke-RestMethod -Uri "http://localhost:8088/api/tasks/1/status" -Method PATCH -ContentType "application/json" -Body $b
```

Possible next enhancements: authentication, users, project grouping, task assignment, comments, attachments and a React UI.
