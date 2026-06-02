package com.example.frota.cliente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/cliente")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaClientes", clienteService.listarTodos());
        return "cliente/listagem";
    }

    @GetMapping("/formulario")
    public String formulario(@RequestParam(required = false) Long id, Model model) {
        if (id != null) {
            Cliente c = clienteService.buscarPorId(id)
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
            model.addAttribute("cliente", new DadosCliente(
                    c.getId(), c.getNome(), c.getCpf(),
                    c.getEmail(), c.getTelefone(), c.getEndereco()));
        } else {
            model.addAttribute("cliente", new DadosCliente(null,"","","","",""));
        }
        return "cliente/formulario";
    }

    @GetMapping("/formulario/{id}")
    public String formularioPorId(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            Cliente c = clienteService.buscarPorId(id)
                    .orElseThrow(() -> new RuntimeException("Cliente não encontrado"));
            model.addAttribute("cliente", new DadosCliente(
                    c.getId(), c.getNome(), c.getCpf(),
                    c.getEmail(), c.getTelefone(), c.getEndereco()));
            return "cliente/formulario";
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/cliente";
        }
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("cliente") @Valid DadosCliente dados,
                         BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) return "cliente/formulario";
        try {
            clienteService.salvar(dados);
            ra.addFlashAttribute("message", "Cliente '" + dados.nome() + "' salvo com sucesso!");
            return "redirect:/cliente";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "cliente/formulario";
        }
    }

    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            clienteService.deletar(id);
            ra.addFlashAttribute("message", "Cliente excluído com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erro ao excluir: " + e.getMessage());
        }
        return "redirect:/cliente";
    }
}
