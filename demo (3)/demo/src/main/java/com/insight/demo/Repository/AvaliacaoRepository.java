package com.insight.demo.Repository;

import com.insight.demo.Model.AvaliacaoModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AvaliacaoRepository extends JpaRepository<AvaliacaoModel, Long> {

    // Consultas específicas (customizadas)
    List<AvaliacaoModel> findByIdAvaliado(Long idAvaliado);
    List<AvaliacaoModel> findByIdAvaliador(Long idAvaliador);
    List<AvaliacaoModel> findByTipoAvaliador(Integer tipoAvaliador);
}

