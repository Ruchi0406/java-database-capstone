# User Stories - Smart Clinic

## Patient User Stories

# User Story Template

**Title:**
_As a patient, I want to book an appointment, so that I can consult a doctor._

**Acceptance Criteria:**
1. Patient can view available doctors
2. Patient can select date and time
3. Patient gets confirmation after booking

**Priority:** High
**Story Points:** 5
**Notes:**
- Patient must be logged in to book

# User Story Template

**Title:**
_As a patient, I want to view my appointments, so that I can track my visits._

**Acceptance Criteria:**
1. Patient can see upcoming appointments
2. Patient can see past appointments
3. Patient can cancel an appointment

**Priority:** Medium
**Story Points:** 3
**Notes:**
- Cancel option only for upcoming appointments

## Doctor User Stories

# User Story Template

**Title:**
_As a doctor, I want to view my appointments, so that I can manage my schedule._

**Acceptance Criteria:**
1. Doctor can see daily appointments
2. Doctor can see patient details
3. Doctor can update appointment status

**Priority:** High
**Story Points:** 5
**Notes:**
- Doctor can see only own appointments

# User Story Template

**Title:**
_As a doctor, I want to update my availability, so that patients can book correctly._

**Acceptance Criteria:**
1. Doctor can add available slots
2. Doctor can remove unavailable slots
3. Updated slots reflect immediately for patients

**Priority:** Medium
**Story Points:** 3
**Notes:**
- No booking should exist on removed slot

## Admin User Stories

# User Story Template

**Title:**
_As an admin, I want to log into the portal with my username and password, so that I can manage the platform securely._

**Acceptance Criteria:**
1. Admin can enter username and password
2. Admin can access dashboard after successful login
3. Invalid credentials show error message

**Priority:** High
**Story Points:** 5
**Notes:**
- Password must be secure

# User Story Template

**Title:**
_As an admin, I want to log out of the portal, so that I can protect system access._

**Acceptance Criteria:**
1. Admin can click logout button
2. Admin session ends after logout
3. Admin is redirected to login page

**Priority:** High
**Story Points:** 2
**Notes:**
- Logout should clear session

# User Story Template

**Title:**
_As an admin, I want to add doctors to the portal, so that patients can book appointments with them._

**Acceptance Criteria:**
1. Admin can enter doctor details
2. Admin can save doctor profile
3. New doctor appears in doctors list

**Priority:** High
**Story Points:** 5
**Notes:**
- Doctor email must be unique

# User Story Template

**Title:**
_As an admin, I want to delete a doctor's profile from the portal, so that inactive doctors are removed._

**Acceptance Criteria:**
1. Admin can select doctor to delete
2. Admin gets confirmation before deleting
3. Doctor profile is removed from portal

**Priority:** Medium
**Story Points:** 3
**Notes:**
- Deleted doctor's future appointments should be handled

# User Story Template

**Title:**
_As an admin, I want to run a stored procedure in MySQL CLI to get the number of appointments per month, so that I can track usage statistics._

**Acceptance Criteria:**
1. Stored procedure returns appointments count per month
2. Admin can run procedure from MySQL CLI
3. Result shows month and total appointments

**Priority:** Medium
**Story Points:** 5
**Notes:**
- Procedure should work for all months