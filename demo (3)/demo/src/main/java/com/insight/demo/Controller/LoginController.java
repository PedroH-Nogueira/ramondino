package com.insight.demo.Controller;

import com.insight.demo.Model.LoginModel;
import com.insight.demo.Service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping(path = "/logins")
public class LoginController {

    @Autowired
    private LoginService loginService;

    // Criar novo login
    @PostMapping
    public ResponseEntity<LoginModel> criar(@RequestBody LoginModel login) {
        LoginModel novo = loginService.criarLogin(login);
        return ResponseEntity.ok(novo);
    }

    // Buscar usuário autenticado
    @PostMapping("/login")
    public ResponseEntity<LoginModel> autenticar(@RequestBody LoginModel credenciais) {
        Optional<LoginModel> usuario = loginService.buscarPorEmailESenha(
                credenciais.getEmail(), credenciais.getSenha()
        );

        return usuario.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.status(404).build());
    }

    // Deletar usuário autenticado
    @DeleteMapping
    public ResponseEntity<String> deletar(@RequestBody LoginModel credenciais) {
        boolean deletado = loginService.deletarPorEmailESenha(
                credenciais.getEmail(), credenciais.getSenha()
        );

        if (deletado) {
            return ResponseEntity.ok("Usuário deletado com sucesso.");
        } else {
            return ResponseEntity.status(404).body("Usuário não encontrado ou credenciais inválidas.");
        }
    }

    // Atualizar informações do usuário autenticado
    @PutMapping
    public ResponseEntity<LoginModel> atualizar(
            @RequestParam String email,
            @RequestParam String senha,
            @RequestBody LoginModel novosDados
    ) {
        Optional<LoginModel> atualizado = loginService.atualizarUsuario(email, senha, novosDados);
        return atualizado.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.status(404).build());
    }
}
