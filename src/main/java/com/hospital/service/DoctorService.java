package com.hospital.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import com.hospital.modal.Doctor;
import com.hospital.repository.DoctoryRepository;

@Service
public class DoctorService {
	
	
	private DoctoryRepository repository;
	
//	@Autowired
	public DoctorService(DoctoryRepository repository) {
		this.repository = repository;
	}
	
	public Doctor saveDoctor(Doctor doctor) {
//		List<Doctor> doctor1 =	repository.findByName()
		
		
		return repository.save(doctor);
	}
	
	public Doctor getDoctor(Long id) {
		
		Optional<Doctor> opdoctor = repository.findById(id);
		
		Doctor d = new Doctor();
		
		if(opdoctor.isPresent()){
			d= opdoctor.get();
		
		return d;
	}

}
