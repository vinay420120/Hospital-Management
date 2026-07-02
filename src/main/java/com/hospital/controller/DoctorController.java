package com.hospital.controller;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.modal.Doctor;
import com.hospital.service.DoctorService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/doctors")
@Validated
public class DoctorController {
	
	private DoctorService service;
	
	public DoctorController(DoctorService service) {
		this.service = service;
	}
	
	@PostMapping
	public Doctor addDoctor(@Valid @RequestBody Doctor doctor) {
		
		return service.saveDoctor(doctor);
	}
	
	@GetMapping("/getDoctor/{id}")
	public Doctor getDoctor(@PathVariable Long id) {
		return service.getDoctor(id);
	}

}
