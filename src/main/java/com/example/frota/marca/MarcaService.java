package com.example.frota.marca;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.frota.events.MarcaCriadaEvent;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class MarcaService {

    @Autowired
    private MarcaRepository marcaRepository;

    // TOPICO 4: publisher de eventos assincronos internos
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    @Transactional
    public Marca salvar(Marca marca) {
        Marca salva = marcaRepository.save(marca);
        // TOPICO 4: dispara evento assincrono (nao bloqueia a resposta HTTP)
        eventPublisher.publishEvent(new MarcaCriadaEvent(this, salva));
        return salva;
    }

    public List<Marca> procurarTodos() {
        return marcaRepository.findAll(Sort.by("nome").ascending());
    }

    public void apagarPorId(Long id) {
        marcaRepository.deleteById(id);
    }

    public Optional<Marca> procurarPorId(Long id) {
        return marcaRepository.findById(id);
    }

    @Transactional
    public void atualizarMarca(DadosAtualizacaoMarca dados) {
        Marca marca = marcaRepository.findById(dados.id())
                .orElseThrow(() -> new EntityNotFoundException("Marca nao encontrada"));
        marca.atualizarInformacoes(dados);
    }
}
