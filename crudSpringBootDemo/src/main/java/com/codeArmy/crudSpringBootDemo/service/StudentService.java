package com.codeArmy.crudSpringBootDemo.service;

import com.codeArmy.crudSpringBootDemo.entity.Student;
import com.codeArmy.crudSpringBootDemo.repository.StudentRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;


@Service
public class StudentService {

    private static StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;

    }

    public Student createStudent(Student student) {
        student.setDeleted(false);
        Student studentResp = studentRepository.save(student);
        return studentResp;
    }


    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if (studentResp.isPresent()) {
            return studentResp.get();
        }
        return null;

    }


    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByIsDeletedIsFalse();

        return studentList;
    }


    public Student updateStudent(Long id,  Student student) {
        Optional<Student> existingStud = studentRepository.findByIdAndIsDeletedIsFalse(id);

        if (existingStud.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStud.get();
        studentToSave.setName(student.getName());
        studentToSave.setEmail(student.getEmail());
        studentToSave.setSubject(student.getSubject());
        studentToSave.setRollNo(student.getRollNo());
        studentToSave.setAge(student.getAge());

        studentToSave.setDeleted(false);
        return studentRepository.save(studentToSave);

    }

    public Boolean deleteStudent(Long id) {
        Boolean existingStud = studentRepository.existsById(id);

        if (!existingStud) {
            return false;
        }
        studentRepository.deleteById(id);
        return true;
    }


    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStud = studentRepository.findByIdAndIsDeletedIsFalse(id);
        if (existingStud.isEmpty()) {
            return false;
        }
        Student studentToSave = existingStud.get();
        studentToSave.setDeleted(true);

        studentRepository.save(studentToSave);

        return true;
    }





//    public Student createStudent(Student studentReq) {
//        // business logic
//        // store to DB
//        System.out.println("Inside Student Service");
//        Student studentResp = studentRepository.saveStudent(studentReq);
//        System.out.println("Exiting Student Service");
//        return studentResp;
//    }


    // 1. End point listen (/app/students POST)

    // 2. Business logic

    //3. Interact with DB to store

    //4. Response back to client (postman)
}
