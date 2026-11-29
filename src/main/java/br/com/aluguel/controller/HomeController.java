
package br.com.aluguel.controller;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Authentication authentication, Model model) {

        boolean ehAgente = authentication.getAuthorities()
                .stream()
                .anyMatch(autoridade ->
                        autoridade.getAuthority().equals("ROLE_AGENTE"));

        model.addAttribute("ehAgente", ehAgente);
        model.addAttribute("emailUsuario", authentication.getName());

        return "index";
    }
}
