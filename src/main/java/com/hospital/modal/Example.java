package com.hospital.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="example")
@Data
public class Example {
	
	@Id
	Long id;
	
	String name;
	
	String userName;

}
