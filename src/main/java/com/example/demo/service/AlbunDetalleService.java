package com.example.demo.service;

import java.util.Collection;
import com.example.demo.entity.AlbunDetalle;

public interface AlbunDetalleService {
    void insert(AlbunDetalle detalle);
    void delete(Integer id);
    Collection<AlbunDetalle> listarPorAlbun(Integer idAlbun);
}