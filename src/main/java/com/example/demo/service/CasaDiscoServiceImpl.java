package com.example.demo.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.CasaDisco;
import com.example.demo.repository.CasaDiscoRepository;

@Service
public class CasaDiscoServiceImpl implements CasaDiscoService {

    @Autowired
    private CasaDiscoRepository repository;

    @Override
    @Transactional
    public void insert(CasaDisco casaDisco) {
        repository.save(casaDisco);
    }

    @Override
    @Transactional
    public void update(CasaDisco casaDisco) {
        repository.save(casaDisco);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public CasaDisco findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<CasaDisco> findAll() {
        return repository.findAll();
    }
}