package com.example.frota.caixa;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.transaction.Transactional;

@Controller
@RequestMapping("/caixa")
public class CaixaController {
    @Autowired
    private CaixaService caixaService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("listaCaixas", caixaService.listarTodos());
        return "caixa/listagem";
    }
}
