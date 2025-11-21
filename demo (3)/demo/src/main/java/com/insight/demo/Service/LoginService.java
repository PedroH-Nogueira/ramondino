package com.insight.demo.Service;

import com.insight.demo.Model.LoginModel;
import com.insight.demo.Repository.LoginRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class LoginService {

    @Autowired
    private LoginRepository loginRepository;

    // Criar novo login
    public LoginModel criarLogin(LoginModel login) {
        return loginRepository.save(login);
    }

    // Buscar usuário autenticado
    public Optional<LoginModel> buscarPorEmailESenha(String email, String senha) {
        LoginModel u = loginRepository.findFirstByEmailAndSenha(email, senha);
        return Optional.ofNullable(u);
    }

    // Deletar usuário autenticado
    public boolean deletarPorEmailESenha(String email, String senha) {
        LoginModel u = loginRepository.findFirstByEmailAndSenha(email, senha);
        if (u != null) {
            loginRepository.delete(u);
            return true;
        }
        return false;
    }

    // Atualizar informações de um usuário autenticado
    public Optional<LoginModel> atualizarUsuario(String email, String senha, LoginModel novosDados) {
        LoginModel u = loginRepository.findFirstByEmailAndSenha(email, senha);
        if (u == null) return Optional.empty();

        if (novosDados.getNome() != null) u.setNome(novosDados.getNome());
        if (novosDados.getTelefone() != null) u.setTelefone(novosDados.getTelefone());
        if (novosDados.getDataNascimento() != null) u.setDataNascimento(novosDados.getDataNascimento());
        if (novosDados.getCidade() != null) u.setCidade(novosDados.getCidade());
        if (novosDados.getEstado() != null) u.setEstado(novosDados.getEstado());
        if (novosDados.getSexo() != null) u.setSexo(novosDados.getSexo());
        if (novosDados.getTipo() != null) u.setTipo(novosDados.getTipo());
        if (novosDados.getCpfCnpj() != null) u.setCpfCnpj(novosDados.getCpfCnpj());
        if (novosDados.getSenha() != null) u.setSenha(novosDados.getSenha());

        return Optional.of(loginRepository.save(u));
    }
}
