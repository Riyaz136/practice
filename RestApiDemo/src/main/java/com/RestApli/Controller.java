package com.RestApli;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {

	@Autowired
	private StudentService service;

	@RequestMapping(value = "getAll", method = RequestMethod.GET)
	public List<Student> getAllStudent() {
		return service.getAllstudent();

	}

	@RequestMapping(value = "getByid/{id}", method = RequestMethod.GET)
	public Optional<Student> getById(@PathVariable int id) {
	    return service.getStudentByid(id);
	}

	@RequestMapping(value = "add", method = RequestMethod.POST)
	public Student createStudent( @RequestBody Student st) {
		return service.saveStudent(st);

	}

	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable int id, @RequestBody Student updatedStudent) {
	    return service.updateStudentById(id, updatedStudent);
	}

	@RequestMapping(value = "delete/{id}", method = RequestMethod.DELETE)
	public void deleteStudent(@PathVariable int id) {
		service.Delete(id);

	}

}
	
