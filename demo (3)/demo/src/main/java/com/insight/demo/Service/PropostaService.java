package com.insight.demo.Service;

import com.insight.demo.Model.PropostaModel;
import com.insight.demo.Repository.PropostaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class PropostaService {

    @Autowired
    private PropostaRepository propostaRepository;

    public PropostaModel criarProposta(PropostaModel proposta) {
        proposta.setDataEnvio(LocalDate.now());
        proposta.setStatus("PENDENTE");
        return propostaRepository.save(proposta);
    }

    public List<PropostaModel> listarTodas() {
        return propostaRepository.findAll();
    }

    public List<PropostaModel> listarPorFreelancer(String email) {
        return propostaRepository.findByEmailFreelancer(email);
    }

    public List<PropostaModel> listarPorServico(Long idServico) {
        return propostaRepository.findByIdServico(idServico);
    }

    public Optional<PropostaModel> atualizarStatus(Long id, String status) {
        Optional<PropostaModel> prop = propostaRepository.findById(id);
        if (prop.isPresent()) {
            prop.get().setStatus(status);
            propostaRepository.save(prop.get());
        }
        return prop;
    }
}
