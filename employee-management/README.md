# Employee Management System (Eclipse)

Spring Boot 3 + Java 17 + Thymeleaf + Spring Data JPA + MySQL.

## Requirements
- JDK 17
- Eclipse IDE (with Maven support; Spring Tools optional)
- MySQL Server and MySQL Workbench
- Internet on first Maven build

## Setup
1. In MySQL Workbench run: `CREATE DATABASE employee_management;`
2. Open `src/main/resources/application.properties` and change `spring.datasource.password` to your MySQL password.
3. Import into Eclipse: **File > Import > Maven > Existing Maven Projects**. Select this extracted project folder and Finish.
4. Right-click project > **Maven > Update Project**.
5. Run `src/main/java/com/luminar/EmployeeManagementApplication.java` > **Run As > Java Application**.
6. Open http://localhost:8080
7. After the app has started once and Hibernate has created the tables, run the INSERT statements in `database/employee_management.sql` (do not rerun the inserts if sample rows already exist). If the database already exists, run the `ALTER TABLE leave_requests MODIFY COLUMN reason TEXT;` statement once to expand the reason field.

## Sample logins
- Admin: `admin@gmail.com` / `admin123`
- Employee: `arjun@gmail.com` / `arjun123`

## Fix included in this version
- Fixed Thymeleaf dropdown options in `add_employee.html` by adding explicit `value` attributes. This resolves the reported `Attribute "value" is required in "option" tags` error when opening `/add-employee`.
- Applied the same correction to the leave-type dropdown in `apply_leave.html` to prevent the same issue there.
- Added duplicate-email validation when adding or editing employees. The form now shows a friendly message instead of a Whitelabel Error Page.
- Updated leave-request reason storage to `TEXT` for longer explanations; the SQL script includes the migration for an existing database.
- Refreshed the interface with a responsive navy-and-teal professional theme, cleaner forms, cards, buttons, and feedback messages.

## Notes
- The app uses simple session-based login to match the learning guide. Passwords are stored as plain text for this beginner demo only; do not use this authentication design in a real production system.
- MySQL must be running before the Spring Boot application starts.
- If you change the MySQL password, restart the app after saving `application.properties`.
