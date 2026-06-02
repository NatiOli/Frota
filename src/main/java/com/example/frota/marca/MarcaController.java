package com.example.frota.marca;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.frota.config.PublicRoute;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/marca")
public class MarcaController {

    @Autowired
    private MarcaService marcaService;

    @GetMapping
    @PublicRoute
    public String listar(Model model) {
        model.addAttribute("lista", marcaService.procurarTodos());
        return "marca/listagem";
    }

    @GetMapping("/formulario")
    public String formulario(Long id, Model model) {
        if (id != null) {
            marcaService.procurarPorId(id)
                    .ifPresent(m -> model.addAttribute("marca", m));
        }
        return "marca/formulario";
    }

    @PostMapping
    @Transactional
    public String cadastrar(@Valid DadosCadastroMarca dados, RedirectAttributes ra) {
        marcaService.salvar(new Marca(dados));
        ra.addFlashAttribute("message", "Marca cadastrada com sucesso!");
        return "redirect:/marca";
    }

    @PutMapping
    @Transactional
    public String atualizar(DadosAtualizacaoMarca dados, RedirectAttributes ra) {
        marcaService.atualizarMarca(dados);
        ra.addFlashAttribute("message", "Marca atualizada com sucesso!");
        return "redirect:/marca";
    }

    @DeleteMapping
    @Transactional
    public String excluir(Long id, RedirectAttributes ra) {
        try {
            marcaService.apagarPorId(id);
            ra.addFlashAttribute("message", "Marca excluída com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erro ao excluir: " + e.getMessage());
        }
        return "redirect:/marca";
    }
}
