package com.insight.demo.Service;

import com.insight.demo.Model.PublicacaoDeServicoModel;
import com.insight.demo.Repository.PublicacaoDeServicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PublicacaoDeServicoService {

    @Autowired
    private PublicacaoDeServicoRepository publicacaoDeServicoRepository;

    // Criar nova publicação
    public PublicacaoDeServicoModel criarPublicacaoDeServico(PublicacaoDeServicoModel publicacaoDeServico) {
        return publicacaoDeServicoRepository.save(publicacaoDeServico);
    }

    // Listar todas as publicações
    public List<PublicacaoDeServicoModel> listarTodas() {
        return publicacaoDeServicoRepository.findAll();
    }

    // Buscar publicações por título
    public List<PublicacaoDeServicoModel> buscarPorTitulo(String titulo) {
        return publicacaoDeServicoRepository.findByTituloContainingIgnoreCase(titulo);
    }

    // Buscar publicações por tipo de serviço
    public List<PublicacaoDeServicoModel> buscarPorVtipoServico(String vtipoServico) {
        return publicacaoDeServicoRepository.findByVtipoServicoIgnoreCase(vtipoServico);
    }

    // Deletar publicação por ID
    public boolean deletarPorId(Long id) {
        if (publicacaoDeServicoRepository.existsById(id)) {
            publicacaoDeServicoRepository.deleteById(id);
            return true;
        }
        return false;
    }

    // Atualizar publicação por ID
    public Optional<PublicacaoDeServicoModel> atualizarPorId(Long id, PublicacaoDeServicoModel novosDados) {
        Optional<PublicacaoDeServicoModel> existente = publicacaoDeServicoRepository.findById(id);
        if (existente.isPresent()) {
            PublicacaoDeServicoModel servico = existente.get();

            if (novosDados.getTitulo() != null) servico.setTitulo(novosDados.getTitulo());
            if (novosDados.getVtipoServico() != null) servico.setVtipoServico(novosDados.getVtipoServico());
            if (novosDados.getDescricao() != null) servico.setDescricao(novosDados.getDescricao());
            if (novosDados.getRequisitos() != null) servico.setRequisitos(novosDados.getRequisitos());
            if (novosDados.getEmailContato() != null) servico.setEmailContato(novosDados.getEmailContato());
            if (novosDados.getTelefoneContato() != null) servico.setTelefoneContato(novosDados.getTelefoneContato());
            if (novosDados.getDataPublicacao() != null) servico.setDataPublicacao(novosDados.getDataPublicacao());
            if (novosDados.getPublicadoPor() != null) servico.setPublicadoPor(novosDados.getPublicadoPor());
            if (novosDados.getNomePublicante() != null) servico.setNomePublicante(novosDados.getNomePublicante());
            if (novosDados.getTipoUsuarioPublicante() != null) servico.setTipoUsuarioPublicante(novosDados.getTipoUsuarioPublicante());

            publicacaoDeServicoRepository.save(servico);
            return Optional.of(servico);
        }
        return Optional.empty();
    }
}
