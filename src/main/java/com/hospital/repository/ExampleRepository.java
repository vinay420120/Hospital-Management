package com.hospital.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospital.modal.Example;

public interface ExampleRepository extends JpaRepository<Example, Long> {

}
