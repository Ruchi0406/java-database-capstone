package com.smartclinic.service;

import com.smartclinic.model.Doctor;
import com.smartclinic.repository.DoctorRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    private final DoctorRepository doctorRepository;

    public DoctorService(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    public Doctor saveDoctor(Doctor doctor) {
        return doctorRepository.save(doctor);
    }

    public List<Doctor> getAllDoctors() {
        return doctorRepository.findAll();
    }

    public Optional<Doctor> getDoctorById(Long id) {
        return doctorRepository.findById(id);
    }

    public Optional<Doctor> getDoctorByEmail(String email) {
        return doctorRepository.findByEmail(email);
    }

    public List<Doctor> searchDoctors(String name, String specialty) {
        if (specialty != null && !specialty.isEmpty()) {
            return doctorRepository.findBySpecialty(specialty);
        }
        if (name != null && !name.isEmpty()) {
            return doctorRepository.findByNameContainingIgnoreCase(name);
        }
        return doctorRepository.findAll();
    }

    public Doctor updateDoctor(Long id, Doctor updated) {
        Doctor existing = doctorRepository.findById(id).orElseThrow(() -> new RuntimeException("Doctor not found"));
        existing.setName(updated.getName());
        existing.setEmail(updated.getEmail());
        existing.setSpecialty(updated.getSpecialty());
        existing.setPhone(updated.getPhone());
        existing.setAvailableTimes(updated.getAvailableTimes());
        if (updated.getPassword() != null && !updated.getPassword().isEmpty()) {
            existing.setPassword(updated.getPassword());
        }
        return doctorRepository.save(existing);
    }

    public void deleteDoctor(Long id) {
        doctorRepository.deleteById(id);
    }
}
