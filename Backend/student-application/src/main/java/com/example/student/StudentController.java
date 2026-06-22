package com.example.student;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.student.Student;
import com.example.student.StudentRepository;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "*")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping
    public String addStudent(
            @RequestBody Student student) {

        repo.save(student);

        return "Student Added Successfully";
    }

    @GetMapping
    public List<Student> getAllStudents() {

        return repo.findAll();
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id){

        repo.deleteById(id);

        return "Student Deleted";
    }
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){

        return repo.findById(id).orElse(null);
    }
    @PutMapping("/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @RequestBody Student student) {
        Student s = repo.findById(id).orElse(null);
        if(s != null){
            s.setName(student.getName());
            s.setRollno(student.getRollno());
            s.setBranch(student.getBranch());
            s.setCgpa(student.getCgpa());
            repo.save(s);
            return "Student Updated";
        }
        return "Student Not Found";
    }
}
