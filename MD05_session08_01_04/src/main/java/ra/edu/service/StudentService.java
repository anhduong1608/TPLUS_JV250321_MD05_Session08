package ra.edu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.model.entity.Student;
import ra.edu.repository.StudentRepository;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;

    public List<Student> findAll(){
        return studentRepository.findAll();
    }
    public Student findById(int id){
        return studentRepository.findById(id);
    }
    public boolean update(Student student){
        return studentRepository.update(student);
    }
    public boolean addStudent(Student student){
        return studentRepository.insert(student);
    }
    public boolean isExistEmail(String email){
        return studentRepository.isExistsEmail(email);
    }
    public boolean deleteStudent(int id){
        return  studentRepository.delete(id);
    }
}
