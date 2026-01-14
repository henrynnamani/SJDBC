package com.graey.Sjdbc;

import com.graey.Sjdbc.model.Student;
import com.graey.Sjdbc.service.StudentService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.List;

@SpringBootApplication
public class SjdbcApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SjdbcApplication.class, args);

		Student studentOne = context.getBean(Student.class);

		StudentService studentService = context.getBean(StudentService.class);

		studentService.addStudent(studentOne);

		List<Student> students = studentService.getStudents();

		System.out.println(students);
	}

}
