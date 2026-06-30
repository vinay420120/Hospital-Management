package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.modal.Doctor;

public interface DoctoryRepository  extends JpaRepository<Doctor, Long>{
	

}
