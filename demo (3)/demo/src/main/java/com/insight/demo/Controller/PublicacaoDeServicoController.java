package com.insight.demo.Controller;

import com.insight.demo.Model.PublicacaoDeServicoModel;
import com.insight.demo.Service.PublicacaoDeServicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/publicacoes")
public class PublicacaoDeServicoController {

    @Autowired
    private PublicacaoDeServicoService publicacaoDeServicoService;

    // Criar nova publicação
    @PostMapping
    public ResponseEntity<PublicacaoDeServicoModel> criar(@RequestBody PublicacaoDeServicoModel publicacao) {
        PublicacaoDeServicoModel nova = publicacaoDeServicoService.criarPublicacaoDeServico(publicacao);
        return ResponseEntity.ok(nova);
    }

    // Listar todas as publicações
    @GetMapping
    public List<PublicacaoDeServicoModel> listarTodas() {
        return publicacaoDeServicoService.listarTodas();
    }

    // Buscar por título
    @GetMapping("/titulo/{titulo}")
    public List<PublicacaoDeServicoModel> buscarPorTitulo(@PathVariable String titulo) {
        return publicacaoDeServicoService.buscarPorTitulo(titulo);
    }

    // Buscar por tipo de serviço
    @GetMapping("/tipo/{vtipoServico}")
    public List<PublicacaoDeServicoModel> buscarPorVtipoServico(@PathVariable String vtipoServico) {
        return publicacaoDeServicoService.buscarPorVtipoServico(vtipoServico);
    }

    // Deletar por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletarPorId(@PathVariable Long id) {
        boolean deletado = publicacaoDeServicoService.deletarPorId(id);
        if (deletado) {
            return ResponseEntity.ok("Publicação deletada com sucesso.");
        } else {
            return ResponseEntity.status(404).body("Publicação não encontrada.");
        }
    }

    // Atualizar publicação por ID
    @PutMapping("/{id}")
    public ResponseEntity<PublicacaoDeServicoModel> atualizarPorId(
            @PathVariable Long id,
            @RequestBody PublicacaoDeServicoModel novosDados) {
        Optional<PublicacaoDeServicoModel> atualizado = publicacaoDeServicoService.atualizarPorId(id, novosDados);
        return atualizado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(404).build());
    }
}

