package com.example.demo.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "cts_emp_info")
@Data // @Getter+@Setter+@RequiredArgsConstructor+@ToString

@NoArgsConstructor
@AllArgsConstructor
public class Employee {
	@Id
	@Column(name = "empno")
	@Min(value = 1, message = "Employee Id can not be negative")
	private int empId;
	@NotBlank(message = "Name can not be empty or blank or null")
	@Column(name = "ename", nullable = false, length = 10)
	@Size(min = 4, max = 8, message = "Minimum 4 characters and maximum 8 characters")
	private String empName;
	@Min(value = 10000, message = "Salary must not be below thousand")
	@Max(value = 1000000, message = "Salary must not be above 1 Lakh")
	private int empSal;
	@NotEmpty(message = "Designation must not be empty")
	private String empDesg;

	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public int getEmpSal() {
		return empSal;
	}

	public void setEmpSal(int empSal) {
		this.empSal = empSal;
	}

	public String getEmpDesg() {
		return empDesg;
	}

	public void setEmpDesg(String empDesg) {
		this.empDesg = empDesg;
	}

	public Employee() {

	}

	public Employee(int empId, String empName, int empSal, String empDesg) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empSal = empSal;
		this.empDesg = empDesg;
	}

}
