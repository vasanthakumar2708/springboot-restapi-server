package com.example.demo.Service;

import com.example.demo.Model.StudentModel;
import com.example.demo.Repository.StudentRepo;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;

@Service
public class StudentService {

    private final StudentRepo studentRepo;

    public StudentService(StudentRepo studentRepo){
        this.studentRepo = studentRepo;
    }

//    List<StudentModel> ls = new ArrayList<>(
//            Arrays.asList(
//                    new StudentModel("vasanth", 22, "vasanth@gmail.com", LocalDate.of(2003, Month.AUGUST, 27))
//            )
//    );


    public List<StudentModel> getStudent(){
        return studentRepo.findAll();
    }


    public void postStudent(StudentModel model){
        Optional<StudentModel> studentByEmail = studentRepo
                .findStudentByEmail(model.getEmail());
        if(studentByEmail.isPresent()){
            throw new IllegalStateException("email taken");
        }
        studentRepo.save(model);
    }

    public void deleteStudent(long id) {
        boolean exists = studentRepo.existsById(id);
        if(!exists){
            throw new IllegalStateException("Student id "+id+" not exist");
        }
        studentRepo.deleteById(id);
    }

    public void updateStudent(long id, String name, String email) {
        StudentModel student = studentRepo.findById(id)
                .orElseThrow(() -> new IllegalStateException(
                        "student with id " + id + " does not exist"
        ));

        if(name != null &&
                name.length() > 0 &&
                !Objects.equals(student.getStudentName(), name)){
            student.setStudentName(name);
        }

        if (email != null &&
                email.length() > 0 &&
                !Objects.equals(student.getEmail(), email)
        ) {
            Optional<StudentModel> studentOptional = studentRepo
                    .findStudentByEmail(email);

            if(studentOptional.isPresent()){
                throw new IllegalStateException("email taken");
            }
            student.setEmail(email);
        }


    }
}
