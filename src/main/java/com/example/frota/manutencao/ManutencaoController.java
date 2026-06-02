package com.example.frota.manutencao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.frota.caminhao.CaminhaoService;
import com.example.frota.cliente.ClienteService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/manutencao")
public class ManutencaoController {

    @Autowired
    private ManutencaoService manutencaoService;

    @Autowired
    private CaminhaoService caminhaoService;

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public String listar(Model model,
                         @RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            model.addAttribute("lista",
                    manutencaoService.listarPorStatus(StatusManutencao.valueOf(status)));
            model.addAttribute("filtroStatus", status);
        } else {
            model.addAttribute("lista", manutencaoService.listarTodas());
        }
        model.addAttribute("statusOpcoes", StatusManutencao.values());
        return "manutencao/listagem";
    }

    @GetMapping("/formulario")
    public String formulario(@RequestParam(required = false) Long id, Model model) {
        preencherFormulario(model);
        if (id != null) {
            SolicitacaoManutencao sol = manutencaoService.buscarPorId(id)
                    .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
            model.addAttribute("manutencao", new DadosManutencao(
                    sol.getId(),
                    sol.getCaminhao().getId(),
                    sol.getCliente().getId(),
                    sol.getTipo(),
                    sol.getStatus(),
                    sol.getDescricao(),
                    sol.getDataAgendada(),
                    sol.getObservacoes()));
        } else {
            model.addAttribute("manutencao", new DadosManutencao(
                    null, null, null, null, StatusManutencao.ABERTA, "", null, ""));
        }
        return "manutencao/formulario";
    }

    @GetMapping("/formulario/{id}")
    public String formularioPorId(@PathVariable Long id, Model model, RedirectAttributes ra) {
        try {
            preencherFormulario(model);
            SolicitacaoManutencao sol = manutencaoService.buscarPorId(id)
                    .orElseThrow(() -> new RuntimeException("Solicitação não encontrada"));
            model.addAttribute("manutencao", new DadosManutencao(
                    sol.getId(), sol.getCaminhao().getId(), sol.getCliente().getId(),
                    sol.getTipo(), sol.getStatus(), sol.getDescricao(),
                    sol.getDataAgendada(), sol.getObservacoes()));
            return "manutencao/formulario";
        } catch (Exception e) {
            ra.addFlashAttribute("error", e.getMessage());
            return "redirect:/manutencao";
        }
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute("manutencao") @Valid DadosManutencao dados,
                         BindingResult result, Model model, RedirectAttributes ra) {
        if (result.hasErrors()) {
            preencherFormulario(model);
            return "manutencao/formulario";
        }
        try {
            manutencaoService.salvar(dados);
            ra.addFlashAttribute("message", "Solicitação salva com sucesso!");
            return "redirect:/manutencao";
        } catch (Exception e) {
            preencherFormulario(model);
            model.addAttribute("error", e.getMessage());
            return "manutencao/formulario";
        }
    }

    @GetMapping("/status/{id}")
    public String atualizarStatus(@PathVariable Long id,
                                  @RequestParam String status,
                                  RedirectAttributes ra) {
        try {
            manutencaoService.atualizarStatus(id, StatusManutencao.valueOf(status));
            ra.addFlashAttribute("message", "Status atualizado com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erro: " + e.getMessage());
        }
        return "redirect:/manutencao";
    }

    @GetMapping("/delete/{id}")
    public String deletar(@PathVariable Long id, RedirectAttributes ra) {
        try {
            manutencaoService.deletar(id);
            ra.addFlashAttribute("message", "Solicitação excluída com sucesso!");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Erro ao excluir: " + e.getMessage());
        }
        return "redirect:/manutencao";
    }

    private void preencherFormulario(Model model) {
        model.addAttribute("caminhoes", caminhaoService.procurarTodos());
        model.addAttribute("clientes", clienteService.listarTodos());
        model.addAttribute("tiposManutencao", TipoManutencao.values());
        model.addAttribute("statusOpcoes", StatusManutencao.values());
    }
}
