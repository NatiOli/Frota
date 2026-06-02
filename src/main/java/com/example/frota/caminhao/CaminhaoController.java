package com.example.frota.caminhao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.frota.config.PublicRoute;
import com.example.frota.marca.MarcaService;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/caminhao")
public class CaminhaoController {

    @Autowired
    private CaminhaoService caminhaoService;

    @Autowired
    private CaminhaoMapper caminhaoMapper;

    @Autowired
    private MarcaService marcaService;

    @GetMapping
    @PublicRoute
    public String listar(Model model) {
        model.addAttribute("listaVeiculos", caminhaoService.procurarTodos());
        return "caminhao/listagem";
    }

    @GetMapping("/formulario")
    public String formulario(@RequestParam(required = false) Long id, Model model) {
        AtualizacaoCaminhao dto;
        if (id != null) {
            Caminhao caminhao = caminhaoService.procurarPorId(id)
                    .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado"));
            dto = caminhaoMapper.toAtualizacaoDto(caminhao);
        } else {
            dto = new AtualizacaoCaminhao(null, "", "", null, null, null);
        }
        model.addAttribute("caminhao", dto);
        model.addAttribute("marcas", marcaService.procurarTodos());
        return "caminhao/formulario";
    }

    @GetMapping("/formulario/{id}")
    public String formularioPorId(@PathVariable Long id, Model model,
                                  RedirectAttributes ra) {
        try {
            Caminhao caminhao = caminhaoService.procurarPorId(id)
                    .orElseThrow(() -> new EntityNotFoundException("Caminhão não encontrado"));
            model.addAttribute("caminhao", caminhaoMapper.toAtualizacaoDto(caminhao));
            model.addAttribute("marcas", marcaService.procurarTodos());
            return "caminhao/formulario";
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/caminhao";
        }
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("caminhao") @Valid AtualizacaoCaminhao dto,
                         BindingResult result,
                         RedirectAttributes ra,
                         Model model) {
        if (result.hasErrors()) {
            model.addAttribute("marcas", marcaService.procurarTodos());
            return "caminhao/formulario";
        }
        try {
            Caminhao salvo = caminhaoService.salvarOuAtualizar(dto);
            String msg = dto.id() != null
                    ? "Caminhão '" + salvo.getPlaca() + "' atualizado com sucesso!"
                    : "Caminhão '" + salvo.getPlaca() + "' criado com sucesso!";
            ra.addFlashAttribute("message", msg);
            return "redirect:/caminhao";
        } catch (EntityNotFoundException e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/caminhao/formulario" + (dto.id() != null ? "?id=" + dto.id() : "");
        }
    }

    @GetMapping("/delete/{id}")
    @Transactional
    public String deletar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            caminhaoService.apagarPorId(id);
            ra.addFlashAttribute("message", "Caminhão " + id + " apagado com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erro ao apagar: " + e.getMessage());
        }
        return "redirect:/caminhao";
    }
}
