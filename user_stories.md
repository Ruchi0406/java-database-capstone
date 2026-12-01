# User Stories - Smart Clinic

# User Story Template
**Title:** As a [user role], I want [feature/goal], so that [reason].
**Acceptance Criteria:**
1. [Criteria 1]
2. [Criteria 2]
3. [Criteria 3]
**Priority:** [High/Medium/Low]
**Story Points:** [Estimated Effort in Points]
**Notes:** - [Additional information]

## Patient User Stories

**Title:** As a patient, I want to register with my details so that I can book appointments.
**Acceptance Criteria:**
1. Patient can register with name, phone and email.
2. Patient can login after registration.
3. Duplicate email is not allowed.
**Priority:** High
**Story Points:** 5
**Notes:** - Validate patient details.

**Title:** As a patient, I want to view available doctors so that I can choose a doctor.
**Acceptance Criteria:**
1. Patient can see doctor list.
2. Doctor specialization is visible.
3. Only available doctors are shown.
**Priority:** High
**Story Points:** 3

**Title:** As a patient, I want to book an appointment so that I can visit the doctor.
**Acceptance Criteria:**
1. Patient can select doctor and date.
2. Appointment is confirmed.
3. Doctor availability is checked.
**Priority:** High
**Story Points:** 8

**Title:** As a patient, I want to cancel my appointment so that I can reschedule if needed.
**Acceptance Criteria:**
1. Patient can cancel own appointment.
2. Cancelled slot becomes free.
3. Confirmation is shown.
**Priority:** Medium
**Story Points:** 3

**Title:** As a patient, I want to view my appointment history so that I can track my visits.
**Acceptance Criteria:**
1. Patient can see past appointments.
2. History shows doctor and date.
3. Only own history is visible.
**Priority:** Low
**Story Points:** 2

## Doctor User Stories

**Title:** As a doctor, I want to view my appointments so that I can plan my day.
**Acceptance Criteria:**
1. Doctor can see today's appointments.
2. Appointments show patient details.
3. Only own appointments are visible.
**Priority:** High
**Story Points:** 5

**Title:** As a doctor, I want to add a prescription so that the patient knows the medicine.
**Acceptance Criteria:**
1. Doctor can add medicine and dosage.
2. Prescription is saved for appointment.
3. Patient can view prescription.
**Priority:** High
**Story Points:** 5

**Title:** As a doctor, I want to view patient details so that I can treat them correctly.
**Acceptance Criteria:**
1. Doctor can see patient history.
2. Doctor can see previous prescriptions.
3. Only assigned patients are visible.
**Priority:** High
**Story Points:** 3

**Title:** As a doctor, I want to update my availability so that patients can book only when I am free.
**Acceptance Criteria:**
1. Doctor can set available days.
2. Patients see only available slots.
3. Availability is updated immediately.
**Priority:** High
**Story Points:** 3

**Title:** As a doctor, I want to cancel an appointment so that I can manage emergencies.
**Acceptance Criteria:**
1. Doctor can cancel own appointment.
2. Patient gets notification.
3. Slot becomes free.
**Priority:** Medium
**Story Points:** 3

## Admin User Stories

**Title:** As an admin, I want to add new doctors so that patients can book them.
**Acceptance Criteria:**
1. Admin can add doctor with name and specialization.
2. Doctor appears in doctor list.
3. Only admin can add doctor.
**Priority:** High
**Story Points:** 5

**Title:** As an admin, I want to view all appointments so that I can manage the clinic.
**Acceptance Criteria:**
1. Admin can see all appointments.
2. Appointments show patient and doctor name.
3. Admin can filter by date.
**Priority:** High
**Story Points:** 3

**Title:** As an admin, I want to remove a doctor so that inactive doctors are not shown.
**Acceptance Criteria:**
1. Admin can remove doctor.
2. Removed doctor is not shown to patients.
3. Only admin can remove.
**Priority:** Medium
**Story Points:** 2

**Title:** As an admin, I want to view all patients so that I can manage patient records.
**Acceptance Criteria:**
1. Admin can see patient list.
2. Patient details are visible.
3. Only admin can access.
**Priority:** Medium
**Story Points:** 3

**Title:** As an admin, I want to view all doctors so that I can manage doctor records.
**Acceptance Criteria:**
1. Admin can see doctor list.
2. Admin can update doctor info.
3. Admin can remove inactive doctor.
**Priority:** Medium
**Story Points:** 3
