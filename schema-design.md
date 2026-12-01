# Smart Clinic - Database Schema Design

This document describes the hybrid database design for the Smart Clinic System. MySQL is used for structured, relational data. MongoDB is used for flexible, unstructured / document-based data.

## Part 1: MySQL Database Design (Relational Data)

Database Name: smart_clinic_db

### 1. Table: admins
Stores admin users who manage doctors and the system.

| Column | Data Type | Constraints |
| :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT |
| name | VARCHAR(100) | NOT NULL |
| email | VARCHAR(100) | NOT NULL, UNIQUE |
| password | VARCHAR(255) | NOT NULL |
| phone | VARCHAR(15) | NOT NULL |

```sql
CREATE TABLE admins (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(15) NOT NULL
);
CREATE TABLE doctors (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  specialization VARCHAR(100) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  available BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE patients (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  phone VARCHAR(15) NOT NULL,
  age INT NOT NULL,
  gender VARCHAR(10) NOT NULL
);
CREATE TABLE appointments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  patient_id BIGINT NOT NULL,
  doctor_id BIGINT NOT NULL,
  appointment_date DATE NOT NULL,
  appointment_time TIME NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'SCHEDULED',
  reason VARCHAR(255),
  FOREIGN KEY (patient_id) REFERENCES patients(id),
  FOREIGN KEY (doctor_id) REFERENCES doctors(id)
);
{
  "_id": "ObjectId('66a1b2c3d4e5f6a7b8c9d0e1')",
  "appointmentId": 101,
  "patientId": 5,
  "doctorId": 2,
  "patientName": "Ruchi Priya",
  "doctorName": "Dr. Sharma",
  "diagnosis": "Viral Fever",
  "dateIssued": "2026-12-01",
  "medicines": [
    {
      "name": "Paracetamol 650mg",
      "dosage": "1 tablet",
      "frequency": "Twice a day",
      "duration": "3 days"
    },
    {
      "name": "Vitamin C",
      "dosage": "1 tablet",
      "frequency": "Once a day",
      "duration": "5 days"
    }
  ],
  "notes": "Take rest, drink plenty of water. Follow up after 3 days if fever continues.",
  "followUpDate": "2026-12-04"
}
{
  "_id": "ObjectId('66a1b2c3d4e5f6a7b8c9d0e2')",
  "patientId": 5,
  "doctorId": 2,
  "rating": 5,
  "comment": "Doctor was very helpful and explained everything clearly.",
  "createdAt": "2026-12-01T10:30:00Z"
}
## Summary
- MySQL: admins, doctors, patients, appointments - for structured data with relationships.
- MongoDB: prescriptions, feedback, logs - for flexible, nested document data.
