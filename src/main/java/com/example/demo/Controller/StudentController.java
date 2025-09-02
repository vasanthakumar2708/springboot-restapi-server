package com.example.demo.Controller;

import com.example.demo.Model.StudentModel;
import com.example.demo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.Month;
import java.util.List;

@RestController
@RequestMapping("/api/v1/student")

public class StudentController {

    private final StudentService studentService;


    @Autowired
   public StudentController(StudentService studentService){
       this.studentService = studentService;
   }

    @GetMapping("/")
    public List<StudentModel> getStudent() {
        return studentService.getStudent();
    }

    @PostMapping("/studentpost")
    public void postStudent(@RequestBody StudentModel model){
        studentService.postStudent(model);
    }

    @DeleteMapping(path = "/studentpost/{id}")
    public void deleteStudent(@PathVariable("id") long id){
        studentService.deleteStudent(id);
    }

    @PutMapping(path = "{id}")
    public void updateStudent(
            @PathVariable("id") long id,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email){
        studentService.updateStudent(id,name,email);
    }


}
