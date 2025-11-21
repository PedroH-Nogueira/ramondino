package com.insight.demo.Service;

import com.insight.demo.Model.SuporteModel;
import com.insight.demo.Repository.SuporteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class SuporteService {

    @Autowired
    private SuporteRepository suporteRepository;

    public SuporteModel enviarMensagem(SuporteModel msg) {
        msg.setDataHora(LocalDateTime.now());
        return suporteRepository.save(msg);
    }

    public List<SuporteModel> listarMensagens() {
        return suporteRepository.findAll();
    }
}
