package com.example.frota.caminhao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.frota.events.CaminhaoSalvoEvent;
import com.example.frota.marca.Marca;
import com.example.frota.marca.MarcaService;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class CaminhaoService {

    @Autowired
    private CaminhaoRepository caminhaoRepository;

    @Autowired
    private MarcaService marcaService;

    @Autowired
    private CaminhaoMapper caminhaoMapper;

    // TOPICO 4: publisher de eventos assincronos
    @Autowired
    private ApplicationEventPublisher eventPublisher;

    // TOPICO 6: Circuit Breaker + Retry na busca da marca (dependencia externa)
    @CircuitBreaker(name = "marcaService", fallbackMethod = "buscarMarcaFallback")
    @Retry(name = "marcaService")
    public Marca buscarMarca(Long marcaId) {
        return marcaService.procurarPorId(marcaId)
                .orElseThrow(() -> new EntityNotFoundException("Marca não encontrada com ID: " + marcaId));
    }

    // TOPICO 6: Fallback executado quando o circuito abre
    public Marca buscarMarcaFallback(Long marcaId, Exception ex) {
        throw new EntityNotFoundException(
            "Serviço de marcas indisponível. Tente novamente em instantes. (ID: " + marcaId + ")");
    }

    @Transactional
    public Caminhao salvarOuAtualizar(AtualizacaoCaminhao dto) {
        Marca marca = buscarMarca(dto.marcaId());

        Caminhao caminhao;
        if (dto.id() != null) {
            caminhao = caminhaoRepository.findById(dto.id())
                    .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado com ID: " + dto.id()));
            caminhaoMapper.updateEntityFromDto(dto, caminhao);
            caminhao.setMarca(marca);
        } else {
            caminhao = caminhaoMapper.toEntityFromAtualizacao(dto);
            caminhao.setMarca(marca);
        }

        Caminhao salvo = caminhaoRepository.save(caminhao);

        // TOPICO 4: publica evento assincrono (nao bloqueia a resposta HTTP)
        eventPublisher.publishEvent(new CaminhaoSalvoEvent(this, salvo));

        return salvo;
    }

    public List<Caminhao> procurarTodos() {
        return caminhaoRepository.findAll(Sort.by("modelo").ascending());
    }

    public void apagarPorId(Long id) {
        caminhaoRepository.deleteById(id);
    }

    public Optional<Caminhao> procurarPorId(Long id) {
        return caminhaoRepository.findById(id);
    }
}
