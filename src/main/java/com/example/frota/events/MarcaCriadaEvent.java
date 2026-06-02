package com.example.frota.events;

import com.example.frota.marca.Marca;
import org.springframework.context.ApplicationEvent;

// TOPICO 4: Evento assincrono disparado apos criar marca
public class MarcaCriadaEvent extends ApplicationEvent {

    private final Marca marca;

    public MarcaCriadaEvent(Object source, Marca marca) {
        super(source);
        this.marca = marca;
    }

    public Marca getMarca() {
        return marca;
    }
}
