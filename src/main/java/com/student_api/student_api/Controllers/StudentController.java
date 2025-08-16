package com.student_api.student_api.Controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import com.student_api.student_api.Entity.Student;
import com.student_api.student_api.Repository.StudentRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
public class StudentController {
    
   @Autowired
   StudentRepository repo ;

    //get all students
    @RequestMapping(value = "/student/", method=RequestMethod.GET)
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    //get student by roll no
    // Get student by roll no
    @RequestMapping(value = "/student/{rollNo}", method = RequestMethod.GET)
    public ResponseEntity<Student> getStudentByRollNo(@PathVariable("rollNo") int rollNo) {
        Optional<Student> optionalStudent = repo.findByRollNo(rollNo);

        if (optionalStudent.isPresent()) {
            return ResponseEntity.ok(optionalStudent.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(null); // No student found
        }
    }

    
    //add student
    @RequestMapping(value = "/student/", method=RequestMethod.POST)
    public void addNewStudent(@RequestBody Student studentdata) {
        repo.save(studentdata);
    }
    
    //update student
    @PutMapping("/student/{rollNo}")
    public String updateStudentByRollNo(@PathVariable int rollNo, @RequestBody Student updatedStudentData) {
        Optional<Student> optionalStudent = repo.findByRollNo(rollNo);
        
        if(optionalStudent.isPresent())
        {
            Student existingStudent = optionalStudent.get();

            existingStudent.setName(updatedStudentData.getName());
            existingStudent.setAddress(updatedStudentData.getAddress());
            existingStudent.setPhone(updatedStudentData.getPhone());

            repo.save(existingStudent);
            return "Student with rollNo " + rollNo + " updated successfully";
        }
        else{
            return "Student with rollNo " + rollNo + " not found.";
        }
    }

    //delete student by roll No
    @DeleteMapping("/student/{rollNo}")
    public ResponseEntity<String> deleteByRollNo(@PathVariable int rollNo){
        Optional<Student> studentOpt = repo.findByRollNo(rollNo);
        if(studentOpt.isPresent())
        {
            repo.delete(studentOpt.get());
            return ResponseEntity.ok("Student with Roll No " + rollNo + " deleted successfully.");
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body("Student with Roll No " + rollNo + " not found.");
        }
    }

    }

