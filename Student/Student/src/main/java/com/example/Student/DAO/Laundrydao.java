package com.example.Student.DAO;

import org.springframework.stereotype.Component;

import com.example.Student.Repositary.Laundryrepo;
import com.example.Student.Model.Laundrymodel;

@Component 
public class Laundrydao {
    private final Laundryrepo recive;

    Laundrydao(Laundryrepo recive){
        this.recive=recive;
    }

    public Laundrymodel addLaundry(Laundrymodel laundry) {
        return recive.save(laundry);
    }
}
