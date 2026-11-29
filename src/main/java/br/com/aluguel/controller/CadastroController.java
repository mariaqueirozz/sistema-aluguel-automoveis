
package br.com.aluguel.controller;

import br.com.aluguel.service.UsuarioService;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class CadastroController {

    private final UsuarioService usuarioService;

    public CadastroController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }

    @PostMapping("/cadastro")
    public String cadastrar(
            @RequestParam String cpf,
            @RequestParam String email,
            @RequestParam String senha,
            RedirectAttributes redirectAttributes) {

        try {
            usuarioService.cadastrarCliente(cpf, email, senha);
            redirectAttributes.addFlashAttribute(
                    "sucesso", "Conta criada! Faça login para acessar o sistema.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/cadastro";
        }
    }

    @GetMapping("/cadastro/agente")
    public String cadastroAgente() {
        return "cadastro-agente";
    }

    @PostMapping("/cadastro/agente")
    public String cadastrarAgente(
            @RequestParam String cnpj,
            @RequestParam String email,
            @RequestParam String senha,
            @RequestParam String chave,
            RedirectAttributes redirectAttributes) {

        try {
            usuarioService.cadastrarAgente(cnpj, email, senha, chave);
            redirectAttributes.addFlashAttribute(
                    "sucesso", "Conta de agente criada! Faça login.");
            return "redirect:/login";
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("erro", e.getMessage());
            return "redirect:/cadastro/agente";
        }
    }
}
