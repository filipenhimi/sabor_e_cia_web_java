package br.com.saborecia.cardapio.controller;

import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.model.Promocao;
import br.com.saborecia.cardapio.service.PratoService;
import br.com.saborecia.cardapio.service.PromocaoService;
import br.com.saborecia.cardapio.service.RegraNegocioException;
import jakarta.validation.Valid;

/**
 * CONTROLLER - Recebe as requisições sobre promoções e aciona a camada de negócio.
 * Nenhuma regra de desconto fica aqui: ele só coordena.
 */
@Controller
@RequestMapping("/promocoes")
public class PromocaoController {

    private static final String VIEW_LISTA = "promocoes/lista";
    private static final String VIEW_FORMULARIO = "promocoes/formulario";

    private final PromocaoService service;
    private final PratoService pratoService;

    public PromocaoController(PromocaoService service, PratoService pratoService) {
        this.service = service;
        this.pratoService = pratoService;
    }

    // READ - lista as promoções
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("promocoes", service.listarTodas());
        return VIEW_LISTA;
    }

    // CREATE (1/2) - exibe o formulário
    @GetMapping("/nova")
    public String nova(Model model) {
        Promocao promocao = new Promocao();
        promocao.setPrato(new Prato());
        promocao.setDataInicio(LocalDate.now());
        promocao.setDataFim(LocalDate.now());
        model.addAttribute("promocao", promocao);
        return exibirFormulario(model);
    }

    // CREATE (2/2) - recebe os dados e cadastra
    @PostMapping
    public String salvar(@Valid @ModelAttribute("promocao") Promocao promocao, BindingResult result,
                         Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            return exibirFormulario(model);
        }
        try {
            service.salvar(promocao);
        } catch (RegraNegocioException e) {
            result.rejectValue(e.getCampo(), "regra.negocio", e.getMessage());
            return exibirFormulario(model);
        }
        redirect.addFlashAttribute("mensagem", "Promoção cadastrada com sucesso.");
        return "redirect:/promocoes";
    }

    // Encerra a promoção
    @PostMapping("/{id}/encerrar")
    public String encerrar(@PathVariable Long id, RedirectAttributes redirect) {
        service.encerrar(id);
        redirect.addFlashAttribute("mensagem", "Promoção encerrada. O preço voltou ao normal.");
        return "redirect:/promocoes";
    }

    private String exibirFormulario(Model model) {
        model.addAttribute("pratos", pratoService.listarTodos());
        return VIEW_FORMULARIO;
    }
}
