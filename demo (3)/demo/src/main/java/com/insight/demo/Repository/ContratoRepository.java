package com.insight.demo.Repository;

import com.insight.demo.Model.ContratoModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContratoRepository extends JpaRepository<ContratoModel, Long> {
    List<ContratoModel> findByEmailContratante(String emailContratante);
    List<ContratoModel> findByEmailFreelancer(String emailFreelancer);
}
