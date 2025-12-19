package com.example.demo.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Genero;
import com.example.demo.repository.GeneroRepository;

@Service
public class GeneroServiceImpl implements GeneroService {

    @Autowired
    private GeneroRepository repository;

    @Override
    @Transactional
    public void insert(Genero genero) {
        repository.save(genero);
    }

    @Override
    @Transactional
    public void update(Genero genero) {
        repository.save(genero);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Genero findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<Genero> findAll() {
        return repository.findAll();
    }
}