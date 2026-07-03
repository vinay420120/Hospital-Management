package com.hospital.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hospital.exception.DoctorNotFoundException;
import com.hospital.modal.Doctor;
import com.hospital.repository.DoctorRepository;

@Service
public class DoctorService {

    private final DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }

    public Doctor saveDoctor(Doctor doctor) {

        return repository.save(doctor);

    }

    public List<Doctor> getDoctors() {

        return repository.findAll();

    }

    public Doctor getDoctor(Long id) {

        return repository.findById(id)

                .orElseThrow(() ->

                        new DoctorNotFoundException(
                                "Doctor Not Found with id : " + id));

    }

    public Doctor updateDoctor(Long id,
                               Doctor doctor) {

        Doctor existingDoctor = getDoctor(id);

        existingDoctor.setDoctorName(
                doctor.getDoctorName());

        existingDoctor.setSpecialization(
                doctor.getSpecialization());

        return repository.save(existingDoctor);

    }

    public void deleteDoctor(Long id) {

        Doctor doctor = getDoctor(id);

        repository.delete(doctor);

    }

}