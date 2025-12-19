package com.example.demo.service;

import java.util.Collection;
import com.example.demo.entity.Cantante;

public interface CantanteService {
    public abstract void insert(Cantante cantante);
    public abstract Collection<Cantante> findAll();
}