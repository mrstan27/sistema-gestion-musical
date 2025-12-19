package com.example.demo.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Pais;
import com.example.demo.repository.PaisRepository;

@Service
public class PaisServiceImpl implements PaisService {

    @Autowired
    private PaisRepository repository;

    @Override
    @Transactional
    public void insert(Pais pais) {
        repository.save(pais);
    }

    @Override
    @Transactional
    public void update(Pais pais) {
        repository.save(pais);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Pais findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Pais> findAll() {
        return repository.findAll();
    }
}