package com.hospital.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.modal.Doctor;

public interface DoctoryRepository  extends JpaRepository<Doctor, Long>{
	
//	 List<Doctor> findByName(String name);

}
