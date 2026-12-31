package com.codeArmy.crudSpringBootDemo.repository;


import com.codeArmy.crudSpringBootDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByIdAndIsDeletedIsFalse(Long id);

    List<Student> findByIsDeletedIsFalse();

    // findBy + fieldName + condition

    // we never use and with all
}





//public class StudentRepository {
//
//
//    public Student saveStudent(Student studentReq) {
//        // save to DB
//        System.out.println("Inside Student Repository");
//        System.out.println("Exiting Student Repository");
//
//        Student s1 = new Student();
//        s1.setId(studentReq.getId());
//        s1.setName(studentReq.getName());
//        s1.setAge(studentReq.getAge());
//        s1.setRollNo(studentReq.getRollNo());
//        s1.setSubject(studentReq.getSubject());
//
//        return s1;
//    }
//}
