package com.smartclinic.controller;

import com.smartclinic.model.*;
import com.smartclinic.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    private final AdminRepository adminRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public AuthController(AdminRepository adminRepository, DoctorRepository doctorRepository, PatientRepository patientRepository) {
        this.adminRepository = adminRepository;
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String username = body.get("username");
        String password = body.get("password");
        String role = body.get("role");

        if ("ADMIN".equalsIgnoreCase(role)) {
            Optional<Admin> admin = adminRepository.findByUsername(username != null ? username : email);
            if (admin.isPresent() && admin.get().getPassword().equals(password)) {
                Map<String, Object> res = new HashMap<>();
                res.put("role", "ADMIN");
                res.put("id", admin.get().getId());
                res.put("username", admin.get().getUsername());
                return ResponseEntity.ok(res);
            }
        }
        if ("DOCTOR".equalsIgnoreCase(role)) {
            Optional<Doctor> doctor = doctorRepository.findByEmail(email);
            if (doctor.isPresent() && doctor.get().getPassword().equals(password)) {
                Map<String, Object> res = new HashMap<>();
                res.put("role", "DOCTOR");
                res.put("id", doctor.get().getId());
                res.put("name", doctor.get().getName());
                res.put("email", doctor.get().getEmail());
                return ResponseEntity.ok(res);
            }
        }
        if ("PATIENT".equalsIgnoreCase(role)) {
            Optional<Patient> patient = patientRepository.findByEmail(email);
            if (patient.isPresent() && patient.get().getPassword().equals(password)) {
                Map<String, Object> res = new HashMap<>();
                res.put("role", "PATIENT");
                res.put("id", patient.get().getId());
                res.put("name", patient.get().getName());
                res.put("email", patient.get().getEmail());
                return ResponseEntity.ok(res);
            }
        }
        return ResponseEntity.status(401).body(Map.of("error", "Invalid credentials"));
    }

    @PostMapping("/register/patient")
    public ResponseEntity<?> registerPatient(@RequestBody Patient patient) {
        if (patientRepository.findByEmail(patient.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
        }
        return ResponseEntity.ok(patientRepository.save(patient));
    }

    @PostMapping("/register/doctor")
    public ResponseEntity<?> registerDoctor(@RequestBody Doctor doctor) {
        if (doctorRepository.findByEmail(doctor.getEmail()).isPresent()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already exists"));
        }
        return ResponseEntity.ok(doctorRepository.save(doctor));
    }
}
