package com.clinica.controller.atendente;

import com.clinica.model.Consulta;
import com.clinica.repository.ConsultaRepository;
import com.clinica.repository.MedicoRepository;
import com.clinica.repository.PacienteRepository;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/atendente/consultas")
public class ConsultaController {

    private final ConsultaRepository consultaRepository;
    private final MedicoRepository medicoRepository;
    private final PacienteRepository pacienteRepository;

    public ConsultaController(ConsultaRepository consultaRepository,
                               MedicoRepository medicoRepository,
                               PacienteRepository pacienteRepository) {
        this.consultaRepository = consultaRepository;
        this.medicoRepository = medicoRepository;
        this.pacienteRepository = pacienteRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("consultas", consultaRepository.findAll());
        return "atendente/consultas/list";
    }

    @GetMapping("/nova")
    public String novoForm(Model model) {
        model.addAttribute("medicos", medicoRepository.findAll());
        model.addAttribute("pacientes", pacienteRepository.findAll());
        return "atendente/consultas/form";
    }

    @PostMapping("/salvar")
    public String salvar(@RequestParam String medicoCrm,
                          @RequestParam String pacienteCpf,
                          @RequestParam @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm") LocalDateTime dataHora,
                          @RequestParam(required = false) String observacao) {
        Consulta consulta = new Consulta();
        consulta.setMedicoCrm(medicoCrm);
        consulta.setPacienteCpf(pacienteCpf);
        consulta.setDataHora(dataHora);
        consulta.setObservacao(observacao);
        consultaRepository.save(consulta);
        return "redirect:/atendente/consultas";
    }
}
