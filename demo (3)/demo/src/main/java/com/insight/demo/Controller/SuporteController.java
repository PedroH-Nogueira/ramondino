package com.insight.demo.Controller;

import com.insight.demo.Model.SuporteModel;
import com.insight.demo.Service.SuporteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/suporte")
@CrossOrigin(origins = "*")
public class SuporteController {

    @Autowired
    private SuporteService suporteService;

    @PostMapping
    public ResponseEntity<SuporteModel> enviar(@RequestBody SuporteModel msg) {
        return ResponseEntity.ok(suporteService.enviarMensagem(msg));
    }

    @GetMapping
    public List<SuporteModel> listar() {
        return suporteService.listarMensagens();
    }
}
