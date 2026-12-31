package com.codeArmy.crudSpringBootDemo.controller;

import com.codeArmy.crudSpringBootDemo.entity.Student;
import com.codeArmy.crudSpringBootDemo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    @Autowired
    public void setStudentService(StudentService studentService) {
        this.studentService = studentService;
    }

//    @PostMapping("/create")
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
//        System.out.println(student.getName());
//        System.out.println(student.getId());
//        System.out.println(student.getAge());
//        System.out.println(student.getEmail());

        System.out.println("Inside Student Controller");
        Student createdStudent = studentService.createStudent(student);
        System.out.println("Exiting Student Controller");
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    // read student
    @GetMapping("/get") // or @GetMapping("/get/{id}")
    public ResponseEntity<Student> getStudent(@RequestParam /* @PathVariable or */ Long id) {
        Student studentResp = studentService.getStudent(id);

        if(studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(studentResp);
    }


    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudent() {
        List<Student> studentList = studentService.getAllStudent();

        if(studentList.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentList);
    }


    @PutMapping("/update") // or @PutMapping("/update/{id}")
    public ResponseEntity<Student> updateStudent(@RequestParam /* or @PathVariable */ Long id, @RequestBody Student student) {
        Student studentResp = studentService.updateStudent(id, student);

        if(studentResp == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(studentResp);
    }


    @DeleteMapping("/delete")  // or @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteStudent(@RequestParam /* or @PathVariable */ Long id) {
        Boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted");

    }


    @PatchMapping("/delete-soft")  // or @PatchMapping("/delete-soft/{id}")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam /* or @PathVariable */ Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Record Deleted softly");
    }

    // update student

    // delete student
}
