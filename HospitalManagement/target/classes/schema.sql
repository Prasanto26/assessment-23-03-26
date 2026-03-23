-- ============================================
-- Hospital Management System - Database Schema
-- ============================================

CREATE DATABASE IF NOT EXISTS hospital_db;
USE hospital_db;

-- Users table (Admin + Receptionist)
CREATE TABLE IF NOT EXISTS users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role ENUM('ADMIN', 'RECEPTIONIST') NOT NULL,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Doctors table
CREATE TABLE IF NOT EXISTS doctors (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    specialization VARCHAR(100) NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100),
    experience_years INT DEFAULT 0,
    available BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Patients table
CREATE TABLE IF NOT EXISTS patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INT NOT NULL,
    gender ENUM('Male', 'Female', 'Other') NOT NULL,
    phone VARCHAR(15),
    email VARCHAR(100),
    address TEXT,
    blood_group VARCHAR(5),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Appointments table
CREATE TABLE IF NOT EXISTS appointments (
    id INT AUTO_INCREMENT PRIMARY KEY,
    patient_id INT NOT NULL,
    doctor_id INT NOT NULL,
    appointment_date DATE NOT NULL,
    appointment_time TIME NOT NULL,
    status ENUM('Scheduled', 'Completed', 'Cancelled') DEFAULT 'Scheduled',
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
);

-- ============================================
-- Seed Data
-- ============================================

-- Default users (password = "admin123" and "recep123" - plain text for demo, hash in production)
INSERT INTO users (username, password, role, full_name, email) VALUES
('admin', 'admin123', 'ADMIN', 'Dr. Admin User', 'admin@hospital.com'),
('receptionist', 'recep123', 'RECEPTIONIST', 'Sarah Johnson', 'sarah@hospital.com');

-- Sample doctors
INSERT INTO doctors (name, specialization, phone, email, experience_years) VALUES
('Dr. Arjun Mehta', 'Cardiology', '9876543210', 'arjun@hospital.com', 12),
('Dr. Priya Sharma', 'Neurology', '9876543211', 'priya@hospital.com', 8),
('Dr. Rahul Verma', 'Orthopedics', '9876543212', 'rahul@hospital.com', 15),
('Dr. Sneha Patel', 'Pediatrics', '9876543213', 'sneha@hospital.com', 6),
('Dr. Kiran Nair', 'Dermatology', '9876543214', 'kiran@hospital.com', 10);

-- Sample patients
INSERT INTO patients (name, age, gender, phone, email, blood_group) VALUES
('Amit Kumar', 35, 'Male', '9123456789', 'amit@email.com', 'O+'),
('Riya Singh', 28, 'Female', '9123456790', 'riya@email.com', 'A+'),
('Suresh Nair', 45, 'Male', '9123456791', 'suresh@email.com', 'B+'),
('Meera Joshi', 32, 'Female', '9123456792', 'meera@email.com', 'AB+');

-- Sample appointments
INSERT INTO appointments (patient_id, doctor_id, appointment_date, appointment_time, status) VALUES
(1, 1, CURDATE(), '10:00:00', 'Scheduled'),
(2, 2, CURDATE(), '11:30:00', 'Scheduled'),
(3, 3, DATE_ADD(CURDATE(), INTERVAL 1 DAY), '09:00:00', 'Scheduled'),
(4, 4, DATE_SUB(CURDATE(), INTERVAL 1 DAY), '14:00:00', 'Completed');
