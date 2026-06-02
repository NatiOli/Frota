package com.example.frota.caixa;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

@Service
public class CaixaService {
    @Autowired
    private CaixaRepository caixaRepository;

    @Transactional
    public Caixa salvar(Caixa caixa) { return caixaRepository.save(caixa); }

    public List<Caixa> listarTodos() { return caixaRepository.findAll(); }

    public Optional<Caixa> buscarPorId(Long id) { return caixaRepository.findById(id); }

    public void deletar(Long id) { caixaRepository.deleteById(id); }
}
