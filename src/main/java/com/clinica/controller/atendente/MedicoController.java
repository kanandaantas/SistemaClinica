package com.clinica.controller.atendente;

import com.clinica.model.Medico;
import com.clinica.repository.MedicoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/atendente/medicos")
public class MedicoController {

    private final MedicoRepository medicoRepository;

    public MedicoController(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("medicos", medicoRepository.findAll());
        return "atendente/medicos/list";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("medico", new Medico());
        model.addAttribute("edicao", false);
        return "atendente/medicos/form";
    }

    @GetMapping("/editar/{crm}")
    public String editarForm(@PathVariable String crm, Model model) {
        Medico medico = medicoRepository.findByCrm(crm)
                .orElseThrow(() -> new IllegalArgumentException("Medico nao encontrado"));
        model.addAttribute("medico", medico);
        model.addAttribute("edicao", true);
        return "atendente/medicos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medico medico) {
        if (medico.getSenha() == null || medico.getSenha().isBlank()) {
            medico.setSenha("123456");
        }
        medicoRepository.save(medico);
        return "redirect:/atendente/medicos";
    }

    @PostMapping("/excluir/{crm}")
    public String excluir(@PathVariable String crm) {
        medicoRepository.deleteByCrm(crm);
        return "redirect:/atendente/medicos";
    }
}
