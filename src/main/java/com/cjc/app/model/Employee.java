package com.cjc.app.model;

import javax.persistence.Entity;
import javax.persistence.Id;

import lombok.Data;

@Entity
@Data
public class Employee {

	@Id
	private int empId;

	private String empName;

	private double empSal;

	private String empDept;

}
