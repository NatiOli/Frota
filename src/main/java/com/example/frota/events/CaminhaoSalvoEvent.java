package com.example.frota.events;

import com.example.frota.caminhao.Caminhao;
import org.springframework.context.ApplicationEvent;

// TOPICO 4: Evento assincrono disparado apos salvar caminhao
public class CaminhaoSalvoEvent extends ApplicationEvent {

    private final Caminhao caminhao;

    public CaminhaoSalvoEvent(Object source, Caminhao caminhao) {
        super(source);
        this.caminhao = caminhao;
    }

    public Caminhao getCaminhao() {
        return caminhao;
    }
}
