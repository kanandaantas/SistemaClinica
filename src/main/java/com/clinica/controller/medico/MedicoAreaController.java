package com.clinica.controller.medico;

import com.clinica.model.Medico;
import com.clinica.model.Prontuario;
import com.clinica.model.Receituario;
import com.clinica.repository.ConsultaRepository;
import com.clinica.repository.ItemReceituarioRepository;
import com.clinica.repository.ProntuarioRepository;
import com.clinica.repository.ReceituarioRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Optional;

@Controller
@RequestMapping("/medico")
public class MedicoAreaController {

    private final ConsultaRepository consultaRepository;
    private final ProntuarioRepository prontuarioRepository;
    private final ReceituarioRepository receituarioRepository;
    private final ItemReceituarioRepository itemReceituarioRepository;

    public MedicoAreaController(ConsultaRepository consultaRepository,
                                 ProntuarioRepository prontuarioRepository,
                                 ReceituarioRepository receituarioRepository,
                                 ItemReceituarioRepository itemReceituarioRepository) {
        this.consultaRepository = consultaRepository;
        this.prontuarioRepository = prontuarioRepository;
        this.receituarioRepository = receituarioRepository;
        this.itemReceituarioRepository = itemReceituarioRepository;
    }

    static Medico medicoLogado(HttpSession session) {
        return (Medico) session.getAttribute(AuthController.SESSION_KEY);
    }

    @GetMapping("/home")
    public String home(HttpSession session, Model model) {
        Medico medico = medicoLogado(session);
        model.addAttribute("medico", medico);
        model.addAttribute("consultas", consultaRepository.findPendentesByMedico(medico.getCrm()));
        return "medico/home";
    }

    @GetMapping("/historico")
    public String historico(HttpSession session, Model model) {
        Medico medico = medicoLogado(session);
        model.addAttribute("medico", medico);
        model.addAttribute("consultas", consultaRepository.findRealizadasByMedico(medico.getCrm()));
        return "medico/historico";
    }

    @GetMapping("/historico/{codigoConsulta}")
    public String historicoDetalhe(@PathVariable Integer codigoConsulta, HttpSession session, Model model) {
        Medico medico = medicoLogado(session);
        model.addAttribute("medico", medico);
        model.addAttribute("consulta", consultaRepository.findById(codigoConsulta)
                .orElseThrow(() -> new IllegalArgumentException("Consulta nao encontrada")));

        Optional<Prontuario> prontuario = prontuarioRepository.findByConsultaCodigo(codigoConsulta);
        model.addAttribute("prontuario", prontuario.orElse(null));

        if (prontuario.isPresent()) {
            Optional<Receituario> receituario = receituarioRepository.findByProntuarioCodigo(prontuario.get().getCodigo());
            if (receituario.isPresent()) {
                receituario.get().setItens(itemReceituarioRepository.findByReceituarioCodigo(receituario.get().getCodigo()));
            }
            model.addAttribute("receituario", receituario.orElse(null));
        }

        return "medico/historico_detalhe";
    }
}
