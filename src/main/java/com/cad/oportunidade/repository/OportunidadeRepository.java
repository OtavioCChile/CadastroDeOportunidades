package com.cad.oportunidade.repository;

import com.cad.oportunidade.model.Oportunidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OportunidadeRepository extends JpaRepository<Oportunidade, Long> {

    Long id(long id);
}
