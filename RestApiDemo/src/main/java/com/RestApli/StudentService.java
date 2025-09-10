package com.RestApli;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

	@Autowired
	private studentRepo stRepo;

	public Student saveStudent(Student st) {
		return stRepo.save(st);

	}

	public List<Student> getAllstudent() {
		return stRepo.findAll();
	}

	public Optional<Student> getStudentByid(int id) {
		return stRepo.findById(id);

	}

	public Student updateStudentById(int id, Student updateSt) {
		Optional<Student> stExist = stRepo.findById(id);
		if (stExist.isPresent()) {

			Student st = stExist.get();

			st.setId(updateSt.getId());
			st.setName(updateSt.getName());
			st.setAge(updateSt.getAge());

			return stRepo.save(st);

		} else {

			throw new RuntimeException("product not found");
		}

	}

	
	public void  Delete(int id ) {
		
		stRepo.deleteById(id);
	
	}
	
	
	
	
	
}
