package com.clinica.controller.medico;

import com.clinica.model.Medico;
import com.clinica.repository.MedicoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Controller
@RequestMapping("/medico")
public class AuthController {

    public static final String SESSION_KEY = "MEDICO_LOGADO";

    private final MedicoRepository medicoRepository;

    public AuthController(MedicoRepository medicoRepository) {
        this.medicoRepository = medicoRepository;
    }

    @GetMapping("/login")
    public String loginForm(Model model) {
        model.addAttribute("erro", false);
        return "medico/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String crm, @RequestParam String senha,
                         HttpSession session, Model model) {
        Optional<Medico> medico = medicoRepository.findByCrmAndSenha(crm, senha);
        if (medico.isEmpty()) {
            model.addAttribute("erro", true);
            return "medico/login";
        }
        session.setAttribute(SESSION_KEY, medico.get());
        return "redirect:/medico/home";
    }

    @PostMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/medico/login";
    }
}
