# ApplyTrack – Job Application Tracking System

ApplyTrack is a web-based job application tracking system developed using Java and Spring Boot. It helps users manage and track their job applications in one place.

## Features

- User Registration and Login
- Secure Authentication using Spring Security
- Add, Edit and Delete Job Applications
- View All Job Applications
- Search Applications by Company
- Filter Applications by Status
- Dashboard with Application Statistics
- User-specific Application Data
- Form Validation and Error Handling

## Technologies Used

**Backend**
- Java 21
- Spring Boot
- Spring Security
- Spring Data JPA
- Hibernate
- Maven

**Frontend**
- HTML
- CSS
- JavaScript
- Bootstrap 5

**Database**
- MySQL

**Tools**
- Eclipse IDE
- Postman
- Git and GitHub

## Project Structure

- `config` – Security and password configuration
- `controller` – REST API controllers
- `dto` – Data Transfer Objects
- `entity` – JPA entities
- `exception` – Global exception handling
- `repository` – Database repositories
- `service` – Business logic
- `static` – Frontend files

## Installation and Setup

1. Clone the repository:

   `git clone https://github.com/tansika-dev/ApplyTrack.git`

2. Open the project in Eclipse or another Java IDE.

3. Create a MySQL database named `applytrack_db`.

4. Configure your database username and password using environment variables or local application properties.

5. Run the Spring Boot application.

6. Open `http://localhost:8080` in your browser.

## Author

Tansika Sitole

GitHub: https://github.com/tansika-dev

## Screenshots

### Login Page
![Login Page](screenshots/login.png)

### Dashboard
![Dashboard](screenshots/dashboard.png)

### Add Application
![Add Application](screenshots/add-application.png)
