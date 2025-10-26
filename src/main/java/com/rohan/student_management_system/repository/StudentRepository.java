package com.rohan.student_management_system.repository;

import com.rohan.student_management_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository provides all CRUD methods
    // findAll(), save(), findById(), deleteById(), etc.
}
