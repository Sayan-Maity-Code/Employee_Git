package com.example.demo.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.EmployeeNotFound;
import com.example.demo.model.Employee;
import com.example.demo.service.EmployeeService;

import lombok.AllArgsConstructor;

@RestController // @Controller+@ResponseBody
@AllArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

	EmployeeService service;

	@GetMapping("/message")
	public String getMessage() {
		return "Message from Controller";
	}

	@PostMapping("/save") // http://localhost:1234/employees/save
	public String createEmployee(@RequestBody @Validated Employee emp) {
		return service.saveEmployee(emp);
	}

	@PutMapping("/update")
	public String updateEmp(@RequestBody @Validated Employee emp) {
		return service.updateEmployee(emp);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteEmp(@PathVariable("id") int id) {
		return service.deleteEmployee(id);
	}

	@GetMapping("/fetchAll")
	public List<Employee> getAllEmployees() {
		return service.getAllEmployees();
	}

	@GetMapping("/fetch/{id}")
	public Employee getEmployeeById(@PathVariable int id) throws EmployeeNotFound {
		return service.getEmployee(id);
	}

	@GetMapping("/fetchAllByDesg/{Desg}")
	public List<Employee> getemployeebyDesg(@PathVariable("Desg") String desc) {
		return service.getEmployeeByDesg(desc);
	}

	@GetMapping("/fetchAllBetween")
	public List<Employee> getemployeeId(@RequestParam("sal1") int initialSal, @RequestParam("Sal2") int finalSal) {
		return service.getEmployeeBetweenSal(initialSal, finalSal);

	}
}
