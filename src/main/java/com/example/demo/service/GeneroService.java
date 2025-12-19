package com.example.demo.service;

import java.util.Collection;
import com.example.demo.entity.Genero;

public interface GeneroService {
    void insert(Genero genero);
    void update(Genero genero);
    void delete(Integer id);
    Genero findById(Integer id);
    Collection<Genero> findAll();
}