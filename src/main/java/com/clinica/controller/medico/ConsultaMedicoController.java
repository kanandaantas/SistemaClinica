package com.clinica.controller.medico;

import com.clinica.model.*;
import com.clinica.repository.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/medico/consultas")
public class ConsultaMedicoController {

    private final ConsultaRepository consultaRepository;
    private final ProntuarioRepository prontuarioRepository;
    private final ReceituarioRepository receituarioRepository;
    private final ItemReceituarioRepository itemReceituarioRepository;
    private final MedicamentoRepository medicamentoRepository;

    public ConsultaMedicoController(ConsultaRepository consultaRepository,
                                     ProntuarioRepository prontuarioRepository,
                                     ReceituarioRepository receituarioRepository,
                                     ItemReceituarioRepository itemReceituarioRepository,
                                     MedicamentoRepository medicamentoRepository) {
        this.consultaRepository = consultaRepository;
        this.prontuarioRepository = prontuarioRepository;
        this.receituarioRepository = receituarioRepository;
        this.itemReceituarioRepository = itemReceituarioRepository;
        this.medicamentoRepository = medicamentoRepository;
    }

    private void carregarModel(Integer codigo, Model model) {
        Consulta consulta = consultaRepository.findById(codigo)
                .orElseThrow(() -> new IllegalArgumentException("Consulta nao encontrada"));
        model.addAttribute("consulta", consulta);

        Optional<Prontuario> prontuario = prontuarioRepository.findByConsultaCodigo(codigo);
        model.addAttribute("prontuario", prontuario.orElse(null));

        Receituario receituario = null;
        if (prontuario.isPresent()) {
            Optional<Receituario> r = receituarioRepository.findByProntuarioCodigo(prontuario.get().getCodigo());
            if (r.isPresent()) {
                r.get().setItens(itemReceituarioRepository.findByReceituarioCodigo(r.get().getCodigo()));
                receituario = r.get();
            }
        }
        model.addAttribute("receituario", receituario);
        model.addAttribute("medicamentos", medicamentoRepository.findAll());
    }

    @GetMapping("/{codigo}")
    public String detalhe(@PathVariable Integer codigo, HttpSession session, Model model) {
        model.addAttribute("medico", MedicoAreaController.medicoLogado(session));
        carregarModel(codigo, model);
        return "medico/consulta";
    }

    @PostMapping("/{codigo}/prontuario")
    public String salvarProntuario(@PathVariable Integer codigo,
                                    @RequestParam String descricao,
                                    @RequestParam(required = false) String observacao) {
        Prontuario prontuario = new Prontuario();
        prontuario.setDescricao(descricao);
        prontuario.setObservacao(observacao);
        prontuario.setConsultaCodigo(codigo);
        prontuarioRepository.save(prontuario);
        return "redirect:/medico/consultas/" + codigo;
    }

    @PostMapping("/{codigo}/receituario")
    public String salvarReceituario(@PathVariable Integer codigo,
                                     @RequestParam(required = false) String observacaoReceituario,
                                     @RequestParam(required = false) List<String> medicamentoCodigo,
                                     @RequestParam(required = false) List<String> dosagem,
                                     @RequestParam(required = false) List<String> intervalo,
                                     @RequestParam(required = false) List<String> obsItem) {

        Prontuario prontuario = prontuarioRepository.findByConsultaCodigo(codigo)
                .orElseThrow(() -> new IllegalStateException("Cadastre o prontuario antes do receituario"));

        Receituario receituario = new Receituario();
        receituario.setObservacao(observacaoReceituario);
        receituario.setProntuarioCodigo(prontuario.getCodigo());
        receituario = receituarioRepository.save(receituario);

        if (medicamentoCodigo != null) {
            for (int i = 0; i < medicamentoCodigo.size(); i++) {
                Integer medCodigo = parseIntOrNull(medicamentoCodigo.get(i));
                if (medCodigo == null) continue;

                ItemReceituario item = new ItemReceituario();
                item.setMedicamentoCodigo(medCodigo);
                item.setDosagem(dosagem != null && i < dosagem.size() ? parseIntOrNull(dosagem.get(i)) : null);
                item.setIntervaloEntreDoses(intervalo != null && i < intervalo.size() ? parseIntOrNull(intervalo.get(i)) : null);
                item.setObservacao(obsItem != null && i < obsItem.size() ? obsItem.get(i) : null);
                item.setReceituarioCodigo(receituario.getCodigo());
                itemReceituarioRepository.save(item);
            }
        }

        return "redirect:/medico/consultas/" + codigo;
    }

    private Integer parseIntOrNull(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
