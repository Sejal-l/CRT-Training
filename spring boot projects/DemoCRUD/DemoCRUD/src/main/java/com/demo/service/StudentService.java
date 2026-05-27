package com.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.entity.Students;
import com.demo.repo.StudentsRepo;

@Service

public class StudentService {

	

	@Autowired

	private StudentsRepo studentsRepo ;

	

	public Students addStudent(Students student) {

		return studentsRepo.save(student);

	}

	

	public List<Students> getAllStudent() {

		return studentsRepo.findAll();

	}

	

	public Students updtaedStudent(Students updatedStudent) {

		Optional<Students> student1 = studentsRepo.findById(updatedStudent.getId());

		Students student = student1.get();

		student.setAge(updatedStudent.getAge());

		student.setDept(updatedStudent.getDept());

		student.setName(updatedStudent.getName());

		

		return studentsRepo.save(student);

	}

	

	public Boolean deleteStudent(int id) {

		studentsRepo.deleteById(id);

		return true;

	}



	public Boolean deleStudent(int id) {
		studentsRepo.deleteById(id);
		return true;
	}

}
