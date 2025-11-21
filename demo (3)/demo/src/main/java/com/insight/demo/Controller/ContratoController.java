package com.insight.demo.Controller;

import com.insight.demo.Model.ContratoModel;
import com.insight.demo.Service.ContratoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/contratos")
@CrossOrigin(origins = "*")
public class ContratoController {

    @Autowired
    private ContratoService contratoService;

    @PostMapping
    public ResponseEntity<ContratoModel> criar(@RequestBody ContratoModel contrato) {
        return ResponseEntity.ok(contratoService.criarContrato(contrato));
    }

    @GetMapping
    public List<ContratoModel> listar() {
        return contratoService.listarTodos();
    }

    @GetMapping("/freelancer/{email}")
    public List<ContratoModel> porFreelancer(@PathVariable String email) {
        return contratoService.listarPorFreelancer(email);
    }

    @GetMapping("/contratante/{email}")
    public List<ContratoModel> porContratante(@PathVariable String email) {
        return contratoService.listarPorContratante(email);
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<ContratoModel> finalizar(@PathVariable Long id) {
        Optional<ContratoModel> atualizado = contratoService.finalizarContrato(id);
        return atualizado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }
}
