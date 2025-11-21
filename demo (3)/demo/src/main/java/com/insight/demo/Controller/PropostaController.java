package com.insight.demo.Controller;

import com.insight.demo.Model.PropostaModel;
import com.insight.demo.Service.PropostaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/propostas")
@CrossOrigin(origins = "*")
public class PropostaController {

    @Autowired
    private PropostaService propostaService;

    @PostMapping
    public ResponseEntity<PropostaModel> criar(@RequestBody PropostaModel proposta) {
        return ResponseEntity.ok(propostaService.criarProposta(proposta));
    }

    @GetMapping
    public List<PropostaModel> listar() {
        return propostaService.listarTodas();
    }

    @GetMapping("/freelancer/{email}")
    public List<PropostaModel> porFreelancer(@PathVariable String email) {
        return propostaService.listarPorFreelancer(email);
    }

    @GetMapping("/servico/{idServico}")
    public List<PropostaModel> porServico(@PathVariable Long idServico) {
        return propostaService.listarPorServico(idServico);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<PropostaModel> atualizarStatus(@PathVariable Long id, @RequestParam String status) {
        Optional<PropostaModel> atualizado = propostaService.atualizarStatus(id, status);
        return atualizado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
