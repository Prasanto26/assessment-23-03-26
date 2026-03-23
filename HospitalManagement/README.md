# MedCore HMS — Hospital Management System

A full-stack Java web application with a dark glassmorphic UI inspired by kriss.ai.

---

## Tech Stack
- **Backend**: Java Servlets, JSP, JSTL
- **Frontend**: Pure CSS (no frameworks), Google Fonts (Syne + DM Sans)
- **Database**: MySQL 8+
- **Server**: Apache Tomcat 9+
- **Build**: Maven

---

## Project Structure

```
HospitalManagement/
├── pom.xml
└── src/main/
    ├── java/com/hospital/
    │   ├── model/         User, Doctor, Patient, Appointment
    │   ├── dao/           UserDAO, DoctorDAO, PatientDAO, AppointmentDAO
    │   ├── servlet/       Login, Logout, Dashboard, Doctor, Patient, Appointment
    │   └── util/          DBConnection
    ├── resources/
    │   └── schema.sql     Database setup script
    └── webapp/
        ├── css/style.css  Full design system
        ├── index.jsp      Redirect to login
        └── WEB-INF/
            ├── web.xml
            └── jsp/
                ├── login.jsp
                ├── sidebar.jsp
                ├── toast.jsp
                ├── admin/
                │   ├── dashboard.jsp
                │   ├── doctors.jsp
                │   ├── doctorForm.jsp
                │   ├── patients.jsp
                │   └── patientForm.jsp
                └── receptionist/
                    ├── dashboard.jsp
                    ├── appointments.jsp
                    └── appointmentForm.jsp
```

---

## Setup Instructions

### 1. Database Setup
```sql
-- Run this in MySQL Workbench or CLI:
source path/to/schema.sql
```

### 2. Configure DB Connection
Edit `src/main/java/com/hospital/util/DBConnection.java`:
```java
private static final String PASSWORD = "your_mysql_password";
```

### 3. Build
```bash
mvn clean package
```

### 4. Deploy
- Copy `target/HospitalManagement.war` to Tomcat's `webapps/` folder
- Start Tomcat: `./catalina.sh run` (Linux) or `startup.bat` (Windows)
- Open: `http://localhost:8080/HospitalManagement`

---

## Default Credentials

| Role          | Username       | Password  |
|---------------|----------------|-----------|
| Admin         | admin          | admin123  |
| Receptionist  | receptionist   | recep123  |

---

## Features

### Admin
- Dashboard with live stats (doctors, patients, appointments)
- Full CRUD for Doctors (name, specialization, experience, availability)
- Full CRUD for Patients (demographics, blood group, contact)

### Receptionist
- Dashboard showing today's appointment count
- Full CRUD for Appointments (patient, doctor, date, time, status)
- Status tracking: Scheduled / Completed / Cancelled

---

## UI Design
Inspired by kriss.ai — deep dark glassmorphic aesthetic with:
- `#020408` void black background with subtle grid overlay
- Cyan `#00d4ff` primary accent with violet `#7c5cfc` secondary
- Glass cards with `backdrop-filter: blur(20px)`
- Syne display font + DM Sans body font
- Animated orb backgrounds on login page
- Smooth transitions and hover states throughout
