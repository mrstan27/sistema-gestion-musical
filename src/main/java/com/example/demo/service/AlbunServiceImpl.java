package com.example.demo.service;
import java.util.Collection;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.entity.Albun;
import com.example.demo.repository.AlbunRepository;

@Service
public class AlbunServiceImpl implements AlbunService {
    @Autowired
    private AlbunRepository repository;
    @Override @Transactional
    public void insert(Albun albun) { repository.save(albun); }
    @Override @Transactional
    public void update(Albun albun) { repository.save(albun); }
    @Override @Transactional
    public void delete(Integer albun_id) { repository.deleteById(albun_id); }
    @Override @Transactional(readOnly=true)
    public Albun findById(Integer albun_id) { return repository.findById(albun_id).orElse(null); }
    @Override @Transactional(readOnly=true)
    public Collection<Albun> findAll() { return repository.findAll(); }
}