package com.example.frota.manutencao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.frota.caminhao.CaminhaoRepository;
import com.example.frota.cliente.ClienteRepository;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class ManutencaoService {

    @Autowired
    private ManutencaoRepository manutencaoRepository;

    @Autowired
    private CaminhaoRepository caminhaoRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Transactional
    public SolicitacaoManutencao salvar(DadosManutencao dados) {
        var caminhao = caminhaoRepository.findById(dados.caminhaoId())
                .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado"));
        var cliente = clienteRepository.findById(dados.clienteId())
                .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));

        SolicitacaoManutencao sol;
        if (dados.id() != null) {
            sol = manutencaoRepository.findById(dados.id())
                    .orElseThrow(() -> new EntityNotFoundException("Solicitação não encontrada"));
        } else {
            sol = new SolicitacaoManutencao();
        }

        sol.setCaminhao(caminhao);
        sol.setCliente(cliente);
        sol.setTipo(dados.tipo());
        sol.setStatus(dados.status() != null ? dados.status() : StatusManutencao.ABERTA);
        sol.setDescricao(dados.descricao());
        sol.setDataAgendada(dados.dataAgendada());
        sol.setObservacoes(dados.observacoes());

        return manutencaoRepository.save(sol);
    }

    public List<SolicitacaoManutencao> listarTodas() {
        return manutencaoRepository.findAllOrderByDataDesc();
    }

    public List<SolicitacaoManutencao> listarPorStatus(StatusManutencao status) {
        return manutencaoRepository.findByStatus(status);
    }

    public Optional<SolicitacaoManutencao> buscarPorId(Long id) {
        return manutencaoRepository.findById(id);
    }

    @Transactional
    public void atualizarStatus(Long id, StatusManutencao novoStatus) {
        SolicitacaoManutencao sol = manutencaoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Solicitação não encontrada"));
        sol.setStatus(novoStatus);
        manutencaoRepository.save(sol);
    }

    public void deletar(Long id) {
        manutencaoRepository.deleteById(id);
    }
}
