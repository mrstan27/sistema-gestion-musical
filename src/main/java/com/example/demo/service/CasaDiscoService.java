package com.example.demo.service;

import java.util.Collection;
import com.example.demo.entity.CasaDisco;

public interface CasaDiscoService {
    void insert(CasaDisco casaDisco);
    void update(CasaDisco casaDisco);
    void delete(Integer id);
    CasaDisco findById(Integer id);
    Collection<CasaDisco> findAll();
}