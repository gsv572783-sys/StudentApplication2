package com.example.Student.Services;

import com.example.Student.DAO.Laundrydao;
import com.example.Student.Model.Laundrymodel;

import org.springframework.stereotype.Service;

@Service
public class Laundryserv {
    private final Laundrydao dao;

    Laundryserv(Laundrydao dao) {
        this.dao = dao;
    }

    public Laundrymodel addLaundry(Laundrymodel laundry) {
        return dao.addLaundry(laundry);
    }
}

