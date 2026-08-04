package com.clinica.controller.atendente;

import com.clinica.model.Paciente;
import com.clinica.repository.PacienteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/atendente/pacientes")
public class PacienteController {

    private final PacienteRepository pacienteRepository;

    public PacienteController(PacienteRepository pacienteRepository) {
        this.pacienteRepository = pacienteRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pacientes", pacienteRepository.findAll());
        return "atendente/pacientes/list";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("paciente", new Paciente());
        model.addAttribute("edicao", false);
        return "atendente/pacientes/form";
    }

    @GetMapping("/editar/{cpf}")
    public String editarForm(@PathVariable String cpf, Model model) {
        Paciente paciente = pacienteRepository.findByCpf(cpf)
                .orElseThrow(() -> new IllegalArgumentException("Paciente nao encontrado"));
        model.addAttribute("paciente", paciente);
        model.addAttribute("edicao", true);
        return "atendente/pacientes/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Paciente paciente) {
        pacienteRepository.save(paciente);
        return "redirect:/atendente/pacientes";
    }

    @PostMapping("/excluir/{cpf}")
    public String excluir(@PathVariable String cpf) {
        pacienteRepository.deleteByCpf(cpf);
        return "redirect:/atendente/pacientes";
    }
}
