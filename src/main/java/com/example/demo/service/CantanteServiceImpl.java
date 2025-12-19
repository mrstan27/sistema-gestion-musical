package com.example.demo.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Cantante;
import com.example.demo.repository.CantanteRepository;

@Service
public class CantanteServiceImpl implements CantanteService {

    @Autowired
    private CantanteRepository repository;

    @Override
    @Transactional
    public void insert(Cantante cantante) {
        repository.save(cantante);
    }

    @Override
    @Transactional(readOnly=true)
    public Collection<Cantante> findAll() {
        return repository.findAll();
    }
}