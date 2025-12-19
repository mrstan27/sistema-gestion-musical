package com.example.demo.service;

import java.util.Collection;
import com.example.demo.entity.Pais;

public interface PaisService {
    void insert(Pais pais);
    void update(Pais pais);
    void delete(Integer id);
    Pais findById(Integer id);
    Collection<Pais> findAll();
}