package com.insight.demo.Repository;

import com.insight.demo.Model.LoginModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LoginRepository extends JpaRepository<LoginModel, Long> {
    // pega sempre o primeiro registro encontrado, evitando NonUniqueResultException
    LoginModel findFirstByEmailAndSenha(String email, String senha);

    // útil para limpeza/remoção de duplicados por credenciais
    void deleteAllByEmailAndSenha(String email, String senha);
}
