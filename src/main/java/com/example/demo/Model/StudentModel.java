package com.example.demo.Model;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.Period;

@Entity
@Table(
        name = "Student",
        uniqueConstraints = {
                @UniqueConstraint(name = "unique_email",columnNames = "email")
        }
)
public class StudentModel {
    @Id
//    @SequenceGenerator(
//            name = "sequence_generator",
//            sequenceName = "student_sequence",
//            allocationSize = 1
//    )
//    @GeneratedValue(
//            strategy = GenerationType.SEQUENCE,
//            generator = "student_sequence"
//    )
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(
            nullable = false
    )
    private long id;
    private String studentName;
    @Transient
    private int age;
    private String email;
    private LocalDate dob;

    public StudentModel(String studentName, String email, LocalDate dob) {
        this.studentName = studentName;
        this.email = email;
        this.dob = dob;
    }

    public StudentModel() {
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getAge() {
        return Period.between(dob,LocalDate.now()).getYears();
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public LocalDate getDob() {
        return dob;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }
}
