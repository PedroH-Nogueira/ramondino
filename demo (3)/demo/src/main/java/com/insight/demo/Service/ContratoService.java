package com.insight.demo.Service;

import com.insight.demo.Model.ContratoModel;
import com.insight.demo.Repository.ContratoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ContratoService {

    @Autowired
    private ContratoRepository contratoRepository;

    public ContratoModel criarContrato(ContratoModel contrato) {
        contrato.setStatus("EM_ANDAMENTO");
        contrato.setDataInicio(LocalDate.now());
        return contratoRepository.save(contrato);
    }

    public List<ContratoModel> listarTodos() {
        return contratoRepository.findAll();
    }

    public List<ContratoModel> listarPorContratante(String email) {
        return contratoRepository.findByEmailContratante(email);
    }

    public List<ContratoModel> listarPorFreelancer(String email) {
        return contratoRepository.findByEmailFreelancer(email);
    }

    public Optional<ContratoModel> finalizarContrato(Long id) {
        Optional<ContratoModel> c = contratoRepository.findById(id);
        if (c.isPresent()) {
            c.get().setStatus("FINALIZADO");
            c.get().setDataFim(LocalDate.now());
            contratoRepository.save(c.get());
        }
        return c;
    }
}
