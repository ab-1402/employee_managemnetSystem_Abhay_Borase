package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Employee;
import com.example.demo.repository.EmployeeRepository;

import java.util.*;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

	@Autowired
	private EmployeeRepository employeeRepository;

	// GET ALL
	@GetMapping
	public List<Employee> getAllEmployees() {
		return employeeRepository.findAll();
	}

	// CREATE
	@PostMapping
	public Employee createEmployee(@RequestBody Employee employee) {
		return employeeRepository.save(employee);
	}

	// GET BY ID
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getByID(@PathVariable Long id) {
		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
		return ResponseEntity.ok(employee);
	}

	// UPDATE
	@PutMapping("/{id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,
												   @RequestBody Employee details) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employee.setFname(details.getFname());
		employee.setLname(details.getLname());
		employee.setEmail(details.getEmail());
		employee.setDepartment(details.getDepartment());
		employee.setDesignation(details.getDesignation());
		employee.setJoiningDate(details.getJoiningDate());
		employee.setSalary(details.getSalary());

		return ResponseEntity.ok(employeeRepository.save(employee));
	}

	// DELETE
	@DeleteMapping("/{id}")
	public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable Long id) {

		Employee employee = employeeRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

		employeeRepository.delete(employee);

		Map<String, Boolean> response = new HashMap<>();
		response.put("Deleted", true);

		return ResponseEntity.ok(response);
	}
}