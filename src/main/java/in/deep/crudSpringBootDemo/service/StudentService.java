package in.deep.crudSpringBootDemo.service;

import in.deep.crudSpringBootDemo.entity.Student;
import in.deep.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq){
        Student studentRes = studentRepository.save(studentReq);
        return studentRes;
    }

    public Student getStudent(Long id){
        Optional<Student> studentRes = studentRepository.findById(id);

        return studentRes.orElse(null);
    }

    public List<Student> getAllStudent(){
        List<Student> studentRes = studentRepository.findAll();
        return studentRes;
    }

    public Student updateStudent(Long id, Student studentReq){
        Optional<Student> studentRes = studentRepository.findById(id);
        if(studentRes.isEmpty()){
            return null;
        }
        Student studentToSave = studentRes.get();

        if (studentReq.getName() != null) {
            studentToSave.setName(studentReq.getName());
        }
        if (studentReq.getAge() != null) {
            studentToSave.setAge(studentReq.getAge());
        }
        if (studentReq.getEmail() != null) {
            studentToSave.setEmail(studentReq.getEmail());
        }
        if (studentReq.getRollNo() != null) {
            studentToSave.setRollNo(studentReq.getRollNo());
        }
        if (studentReq.getSubject() != null) {
            studentToSave.setSubject(studentReq.getSubject());
        }

        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id){
        Boolean exists = studentRepository.existsById(id);
        if(!exists){
            return false;
        }

        studentRepository.deleteById(id);
        return true;
    }

    //listen to endpoint

    //handle business logic

    //interact with db

    //send response back to client

}
