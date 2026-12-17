package com.example.pract_Springboot.Controller;

import com.example.pract_Springboot.Entity.Students;
import com.example.pract_Springboot.Service.StudentsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentsService StdService;

    @GetMapping("/students")
    public ResponseEntity<List<Students>> getStudents() {

        return ResponseEntity.ok(StdService.getStd());
    }

    @GetMapping("/students/{id}")
    public ResponseEntity<Students> getStudentById(@PathVariable int id)  {

        return ResponseEntity.ok(StdService.findById(id));
    }

    @PostMapping("/addstudents")
    public ResponseEntity<Students> addStudents(@RequestBody Students students) {
      return ResponseEntity.status(HttpStatus.CREATED)
                .body(StdService.addstd(students));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteStd(@PathVariable int id){

        StdService.deleteStd(id);
        return ResponseEntity.noContent().build();
    }
}
