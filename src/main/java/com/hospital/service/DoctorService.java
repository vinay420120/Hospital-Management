package com.hospital.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.exception.DoctorNotFoundException;
import com.hospital.modal.Doctor;
import com.hospital.repository.DoctoryRepository;

@Service
public class DoctorService {

	private DoctoryRepository repository;

	public DoctorService(DoctoryRepository repository) {
		this.repository = repository;
	}

	public Doctor saveDoctor(Doctor doctor) {

		return repository.save(doctor);
	}

	public Doctor getDoctor(Long id) {
		
		return 	repository.findById(id).orElseThrow(()-> new DoctorNotFoundException("Doctor with id " + id + " not found"));


	}
}
