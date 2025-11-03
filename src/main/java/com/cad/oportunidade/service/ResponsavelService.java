package com.cad.oportunidade.service;


import com.cad.oportunidade.model.Responsavel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cad.oportunidade.repository.ResponsavelRepository;

import java.util.List;

@Service
public class ResponsavelService {

    @Autowired
    private ResponsavelRepository responsavelRepository;

    public List<Responsavel> findAll() {
        return responsavelRepository.findAll();
    }
}
