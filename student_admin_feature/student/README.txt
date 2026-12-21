STUDENT INFORMATION MANAGEMENT SYSTEM

TECHNOLOGY
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA / Hibernate
- Thymeleaf
- MySQL
- Maven

IMPORT INTO STS
1. Extract this ZIP.
2. Open STS.
3. File > Import > Maven > Existing Maven Projects.
4. Select the extracted student folder and click Finish.
5. Wait for Maven dependencies to download.

MYSQL SETUP
1. Open MySQL Workbench and run database/student.sql.
2. Open src/main/resources/application.properties.
3. Replace YOUR_MYSQL_PASSWORD with your MySQL password.
4. Keep database name as student, or change the URL if your database has another name.

RUN
1. Run StudentApplication.java as Spring Boot App.
2. Open http://localhost:8080/register
3. Register a student, then login.

FEATURES
- Each account has its own personal, education and extracurricular information.
- Submitting a form changes its dashboard status to Completed.
- The dashboard shows the submitted details in three separate boxes.
- Each box has its own Delete Details button.
- Deleting a form record changes that form's status back to Pending.
- Submitting again updates that student's existing record instead of creating duplicates.
- Passwords are stored using BCrypt hashing.

IMPORTANT ABOUT PREVIOUS RECORDS
The earlier form code saved records without a student account ID. Those old rows remain in their existing MySQL tables, but they cannot automatically be assigned to a particular new student account. New submissions through this project are linked to the logged-in student. Back up your database before using the updated project.


Architecture update: This version uses a three-layer backend architecture: Controller -> Service -> Repository -> MySQL. StudentService.java defines the operations and StudentServiceImpl.java contains the business logic.


ADMIN FEATURE
- Login using the existing account whose email is admin@gmail.com.
- The admin account is redirected to /admin/dashboard.
- The admin page lists every other student and each section's Completed/Pending status.
- It also shows the number of students who completed all three sections.
- The admin page is view-only: it does not show Delete Details or Update Form buttons.
- The admin email can be changed in application.properties using app.admin.email.
- The admin account must already exist in the students table and use its registered password.
