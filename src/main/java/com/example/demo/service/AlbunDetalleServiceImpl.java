package com.example.demo.service;

import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.AlbunDetalle;
import com.example.demo.repository.AlbunDetalleRepository;

@Service
public class AlbunDetalleServiceImpl implements AlbunDetalleService {

    @Autowired
    private AlbunDetalleRepository repository;

    @Override
    @Transactional
    public void insert(AlbunDetalle detalle) {
        repository.save(detalle);
    }

    @Override
    @Transactional
    public void delete(Integer id) {
        repository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Collection<AlbunDetalle> listarPorAlbun(Integer idAlbun) {
        return repository.listarPorAlbun(idAlbun);
    }
}