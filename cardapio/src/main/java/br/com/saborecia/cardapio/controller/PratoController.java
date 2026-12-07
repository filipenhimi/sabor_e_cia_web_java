package br.com.saborecia.cardapio.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.saborecia.cardapio.model.Categoria;
import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.service.PratoService;
import br.com.saborecia.cardapio.service.RegraNegocioException;
import jakarta.validation.Valid;

/**
 * CONTROLLER - Recebe as requisições do navegador, aciona a camada de
 * negócio (PratoService) e escolhe qual View (template Thymeleaf) será exibida.
 */
@Controller
@RequestMapping("/pratos")
public class PratoController {

    private static final String VIEW_LISTA = "pratos/lista";
    private static final String VIEW_FORMULARIO = "pratos/formulario";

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

    // CREATE (1/2) - exibe o formulário vazio
    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("prato", new Prato());
        return exibirFormulario(model);
    }

    // CREATE (2/2) - recebe os dados do formulário e cadastra
    @PostMapping
    public String salvar(@Valid @ModelAttribute("prato") Prato prato, BindingResult result,
                         Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return exibirFormulario(model);
        }
        try {
            service.salvar(prato);
        } catch (RegraNegocioException e) {
            result.rejectValue(e.getCampo(), "regra.negocio", e.getMessage());
            return exibirFormulario(model);
        }
        redirect.addFlashAttribute("mensagem", "Prato cadastrado com sucesso.");
        return "redirect:/pratos";
    }

    private String exibirFormulario(Model model) {
        model.addAttribute("categorias", Categoria.values());
        return VIEW_FORMULARIO;
    }
}
