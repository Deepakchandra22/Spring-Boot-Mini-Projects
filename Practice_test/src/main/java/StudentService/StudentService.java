package StudentService;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.practice.Entity.Student;
import com.example.demo.practice.Repository.StudentRepository;

public class StudentService {

	@Autowired
	StudentRepository studentRepo;
	
	public Student saveStudent(Student student) {
	Student savedStudent =studentRepo.save(student);
		return savedStudent;
	}
	

	
}
