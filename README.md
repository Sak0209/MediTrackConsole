# MediTrack Console – Patient Management System

A Java console-based application to manage patient records using JDBC and MySQL.

## Features
- Add new patients
- View all patients
- Search patients by ID
- Update patient phone numbers
- Delete patient records

## Technologies Used
- Java
- MySQL
- JDBC
- MySQL Connector/J

## Database Setup
1. Open MySQL Workbench.
2. Execute the SQL script in `schema.sql`.
3. The script creates the `meditrack` database and `patients` table.

## Database Configuration
Update the following details in `MediTrackApp.java`:

- URL: `jdbc:mysql://localhost:3306/meditrack`
- Username: `root`
- Password: Your local MySQL password

## Run the Application

Compile:

```bash
javac -cp "lib/mysql-connector-j.jar" -d . MediTrackApp.java
```

Run:

```bash
java -cp ".;lib/mysql-connector-j.jar" MediTrackApp
```

## Developer
Sakshi Prakash Vanaki
