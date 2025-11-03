package com.cad.oportunidade.service;


import com.cad.oportunidade.model.Oportunidade;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cad.oportunidade.repository.OportunidadeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class OportunidadeService {

    @Autowired
    private OportunidadeRepository repository; // injeta repositorio

    public List<Oportunidade> findAll(){
        return repository.findAll();
    }

    public Optional<Oportunidade> findOne(Long id){
        return repository.findById(id);
    }

    public Oportunidade save(Oportunidade oportunidade){
        return repository.saveAndFlush(oportunidade);
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}
