package com.clinica.controller.atendente;

import com.clinica.model.Medicamento;
import com.clinica.repository.MedicamentoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/atendente/medicamentos")
public class MedicamentoController {

    private final MedicamentoRepository medicamentoRepository;

    public MedicamentoController(MedicamentoRepository medicamentoRepository) {
        this.medicamentoRepository = medicamentoRepository;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("medicamentos", medicamentoRepository.findAll());
        return "atendente/medicamentos/list";
    }

    @GetMapping("/novo")
    public String novoForm(Model model) {
        model.addAttribute("medicamento", new Medicamento());
        model.addAttribute("edicao", false);
        return "atendente/medicamentos/form";
    }

    @GetMapping("/editar/{codigo}")
    public String editarForm(@PathVariable Integer codigo, Model model) {
        Medicamento medicamento = medicamentoRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Medicamento nao encontrado"));
        model.addAttribute("medicamento", medicamento);
        model.addAttribute("edicao", true);
        return "atendente/medicamentos/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Medicamento medicamento) {
        medicamentoRepository.save(medicamento);
        return "redirect:/atendente/medicamentos";
    }

    @PostMapping("/excluir/{codigo}")
    public String excluir(@PathVariable Integer codigo) {
        medicamentoRepository.deleteById(codigo);
        return "redirect:/atendente/medicamentos";
    }
}
