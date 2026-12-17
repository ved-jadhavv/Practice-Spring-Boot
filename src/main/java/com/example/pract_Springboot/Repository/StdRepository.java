package com.example.pract_Springboot.Repository;

import com.example.pract_Springboot.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StdRepository extends JpaRepository<Students, Integer> {

}
