package com.insight.demo.Repository;

import com.insight.demo.Model.PropostaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PropostaRepository extends JpaRepository<PropostaModel, Long> {
    List<PropostaModel> findByEmailFreelancer(String emailFreelancer);
    List<PropostaModel> findByIdServico(Long idServico);
}

