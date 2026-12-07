package br.com.saborecia.cardapio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.com.saborecia.cardapio.service.PratoService;

/**
 * CONTROLLER - Recebe as requisições do navegador, aciona a camada de
 * negócio (PratoService) e escolhe qual View (template Thymeleaf) será exibida.
 */
@Controller
@RequestMapping("/pratos")
public class PratoController {

    private static final String VIEW_LISTA = "pratos/lista";

    private final PratoService service;

    public PratoController(PratoService service) {
        this.service = service;
    }

    // READ - lista todos os pratos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pratos", service.listarTodos());
        return VIEW_LISTA;
    }
}
