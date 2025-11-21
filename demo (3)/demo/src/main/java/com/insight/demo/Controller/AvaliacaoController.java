package com.insight.demo.Controller;

import com.insight.demo.Model.AvaliacaoModel;
import com.insight.demo.Service.AvaliacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping(path = "/avaliacoes")
public class AvaliacaoController {

    @Autowired
    private AvaliacaoService avaliacaoService;

    @PostMapping
    public AvaliacaoModel criar(@RequestBody AvaliacaoModel avaliacao) {
        return avaliacaoService.criarAvaliacao(avaliacao);
    }

    @GetMapping
    public List<AvaliacaoModel> listarTodas() {
        return avaliacaoService.listarTodas();
    }

    @GetMapping("/{id}")
    public Optional<AvaliacaoModel> buscarPorId(@PathVariable Long id) {
        return avaliacaoService.buscarPorId(id);
    }

    @GetMapping("/avaliado/{idAvaliado}")
    public List<AvaliacaoModel> buscarPorIdAvaliado(@PathVariable Long idAvaliado) {
        return avaliacaoService.buscarPorIdAvaliado(idAvaliado);
    }

    @GetMapping("/tipo/{tipoAvaliador}")
    public List<AvaliacaoModel> buscarPorTipoAvaliador(@PathVariable Integer tipoAvaliador) {
        return avaliacaoService.buscarPorTipoAvaliador(tipoAvaliador);
    }

    @PutMapping("/{id}")
    public AvaliacaoModel atualizar(@PathVariable Long id, @RequestBody AvaliacaoModel avaliacao) {
        return avaliacaoService.atualizarAvaliacao(id, avaliacao);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        avaliacaoService.deletar(id);
    }
}
