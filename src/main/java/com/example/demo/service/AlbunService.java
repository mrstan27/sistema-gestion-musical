package com.example.demo.service;
import java.util.Collection;
import com.example.demo.entity.Albun;

public interface AlbunService {
    void insert(Albun albun);
    void update(Albun albun);
    void delete(Integer albun_id);
    Albun findById(Integer albun_id);
    Collection<Albun> findAll();
}