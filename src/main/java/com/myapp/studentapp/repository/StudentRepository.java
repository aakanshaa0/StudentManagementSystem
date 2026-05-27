package com.myapp.studentapp.repository;
import com.myapp.studentapp.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudentRepository extends JpaRepository<Student, Long> {
    List<Student> findByUsername(String username);
}