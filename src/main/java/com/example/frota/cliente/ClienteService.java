package com.example.frota.cliente;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.frota.cpfvalidator.service.CpfValidationService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // Componente da professora injetado
    @Autowired
    private CpfValidationService cpfValidationService;

    @Transactional
    public Cliente salvar(DadosCliente dados) {
        // Valida CPF com o servico da professora
        if (!cpfValidationService.isValid(dados.cpf())) {
            throw new IllegalArgumentException("CPF inválido: " + dados.cpf());
        }

        // Formata CPF antes de salvar (ex: 12345678909 → 123.456.789-09)
        String cpfFormatado = cpfValidationService.formatar(dados.cpf());

        if (dados.id() == null && clienteRepository.existsByCpf(cpfFormatado)) {
            throw new IllegalArgumentException("CPF já cadastrado: " + cpfFormatado);
        }
        if (dados.id() == null && clienteRepository.existsByEmail(dados.email())) {
            throw new IllegalArgumentException("Email já cadastrado: " + dados.email());
        }

        Cliente cliente;
        if (dados.id() != null) {
            cliente = clienteRepository.findById(dados.id())
                    .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado"));
        } else {
            cliente = new Cliente();
        }

        cliente.setNome(dados.nome());
        cliente.setCpf(cpfFormatado); // salva formatado: 123.456.789-09
        cliente.setEmail(dados.email());
        cliente.setTelefone(dados.telefone());
        cliente.setEndereco(dados.endereco());

        return clienteRepository.save(cliente);
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll(Sort.by("nome").ascending());
    }

    public Optional<Cliente> buscarPorId(Long id) {
        return clienteRepository.findById(id);
    }

    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }
}
