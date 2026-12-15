package br.com.saborecia.cardapio.controller;

import java.math.BigDecimal;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.saborecia.cardapio.model.Categoria;
import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.service.PratoService;
import br.com.saborecia.cardapio.service.PromocaoService;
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
    private final PromocaoService promocaoService;

   public PratoController(PratoService service, PromocaoService promocaoService) {
        this.service = service;
        this.promocaoService = promocaoService;
    }

    // READ - lista todos os pratos
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("pratos", service.listarTodos());
        model.addAttribute("promocoes", promocaoService.promocoesVigentes());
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

    // UPDATE (1/2) - exibe o formulário preenchido
    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("prato", service.buscarPorId(id));
        return exibirFormulario(model);
    }

    // UPDATE (2/2) - recebe os dados alterados e atualiza
    @PostMapping("/{id}")
    public String atualizar(@PathVariable Long id, @Valid @ModelAttribute("prato") Prato prato,
            BindingResult result, Model model, RedirectAttributes redirect) {
        prato.setId(id);
        if (result.hasErrors()) {
            return exibirFormulario(model);
        }
        try {
            service.atualizar(id, prato);
        } catch (RegraNegocioException e) {
            result.rejectValue(e.getCampo(), "regra.negocio", e.getMessage());
            return exibirFormulario(model);
        }
        redirect.addFlashAttribute("mensagem", "Prato atualizado com sucesso.");
        return "redirect:/pratos";
    }

    // DELETE - exclui o prato
    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        service.excluir(id);
        redirect.addFlashAttribute("mensagem", "Prato excluído com sucesso.");
        return "redirect:/pratos";
    }

    private String exibirFormulario(Model model) {
        model.addAttribute("categorias", Categoria.values());
        return VIEW_FORMULARIO;
    }
}
