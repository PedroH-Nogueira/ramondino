package com.insight.demo.Service;


import com.insight.demo.Model.AvaliacaoModel;
import com.insight.demo.Repository.AvaliacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AvaliacaoService {

    @Autowired
    private AvaliacaoRepository avaliacaoRepository;

    // Criar avaliação
    public AvaliacaoModel criarAvaliacao(AvaliacaoModel avaliacao) {
        return avaliacaoRepository.save(avaliacao);
    }

    // Listar todas as avaliações
    public List<AvaliacaoModel> listarTodas() {
        return avaliacaoRepository.findAll();
    }

    // Buscar por ID
    public Optional<AvaliacaoModel> buscarPorId(Long id) {
        return avaliacaoRepository.findById(id);
    }

    // Buscar por idAvaliado
    public List<AvaliacaoModel> buscarPorIdAvaliado(Long idAvaliado) {
        return avaliacaoRepository.findByIdAvaliado(idAvaliado);
    }

    // Buscar por tipoAvaliador
    public List<AvaliacaoModel> buscarPorTipoAvaliador(Integer tipoAvaliador) {
        return avaliacaoRepository.findByTipoAvaliador(tipoAvaliador);
    }

    // Atualizar avaliação existente
    public AvaliacaoModel atualizarAvaliacao(Long id, AvaliacaoModel dadosAtualizados) {
        return avaliacaoRepository.findById(id)
                .map(avaliacao -> {
                    avaliacao.setAvaliacaoTexto(dadosAtualizados.getAvaliacaoTexto());
                    avaliacao.setEstrelas(dadosAtualizados.getEstrelas());
                    return avaliacaoRepository.save(avaliacao);
                })
                .orElse(null);
    }

    // Deletar por ID
    public void deletar(Long id) {
        avaliacaoRepository.deleteById(id);
    }
}

