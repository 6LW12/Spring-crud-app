package in.deep.crudSpringBootDemo.controller;

import in.deep.crudSpringBootDemo.entity.Student;
import in.deep.crudSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }

    //create student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student){
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity
                .status(201)
                .body(createdStudent);
    }

    //read one student
    @GetMapping("/get/{id}")
    public ResponseEntity<Student> getOneStudent(@PathVariable Long id){
        Student gotStudent = studentService.getStudent(id);

        if(gotStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(gotStudent);
    }

    //read all student
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(studentList);
    }

    //update student
    @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Long id,
                                                 @RequestBody Student student){
        Student updatedStudent = studentService.updateStudent(id, student);

        if(updatedStudent == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedStudent);
    }

    //delete student
    @DeleteMapping("/delete/{id}f")
    public ResponseEntity<Boolean> deleteStudent(@PathVariable Long id){
        Boolean deleted = studentService.deleteStudent(id);

        if(!deleted){
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(true);
    }
}
