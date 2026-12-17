package com.example.pract_Springboot.Service;

import com.example.pract_Springboot.Entity.Students;
import com.example.pract_Springboot.Exception.StudentNotFoundException;
import com.example.pract_Springboot.Repository.StdRepository;
import com.example.pract_Springboot.Role;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentsService {

    @Autowired
    private StdRepository stdRepo;

    public List<Students> getStd() {
        return stdRepo.findAll();
    }

    public Students addstd(Students students) {

        students.setRole(Role.STUDENTS);
        return stdRepo.save(students);
    }

    public Students findById(int id){
        return stdRepo.findById(id).orElseThrow(() ->new StudentNotFoundException(id));
    }

    public void deleteStd(int id){
        stdRepo.deleteById(id);
    }
}
