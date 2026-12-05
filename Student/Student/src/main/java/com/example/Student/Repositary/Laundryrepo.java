package com.example.Student.Repositary;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.Student.Model.Laundrymodel;


public interface Laundryrepo extends JpaRepository<Laundrymodel,Integer> {

    
}
