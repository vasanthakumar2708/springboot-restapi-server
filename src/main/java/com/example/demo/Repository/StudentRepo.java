package com.example.demo.Repository;

import com.example.demo.Model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface StudentRepo extends JpaRepository<StudentModel, Long> {

     @Query
     Optional<StudentModel> findStudentByEmail(String email);

}
