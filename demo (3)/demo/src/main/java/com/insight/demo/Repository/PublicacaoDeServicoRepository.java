package com.insight.demo.Repository;

import com.insight.demo.Model.PublicacaoDeServicoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PublicacaoDeServicoRepository extends JpaRepository<PublicacaoDeServicoModel, Long> {
    List<PublicacaoDeServicoModel> findByTituloContainingIgnoreCase(String titulo);
    List<PublicacaoDeServicoModel> findByVtipoServicoIgnoreCase(String vtipoServico);
}
