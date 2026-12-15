package br.com.saborecia.cardapio.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.model.Promocao;
import br.com.saborecia.cardapio.repository.PratoRepository;
import br.com.saborecia.cardapio.repository.PromocaoRepository;

/**
 * CAMADA DE NEGÓCIO - Regras da promoção do dia.
 * As regras ficam aqui: nem no Controller, nem na página, nem no banco.
 */
@Service
public class PromocaoService {

    public static final int DESCONTO_MAXIMO = 30;

    private final PromocaoRepository repository;
    private final PratoRepository pratoRepository;

    public PromocaoService(PromocaoRepository repository, PratoRepository pratoRepository) {
        this.repository = repository;
        this.pratoRepository = pratoRepository;
    }

    @Transactional(readOnly = true)
    public List<Promocao> listarTodas() {
        LocalDate hoje = LocalDate.now();
        List<Promocao> promocoes = repository.findAllByOrderByDataInicioDescIdDesc();
        promocoes.forEach(p -> preencherCalculos(p, hoje));
        return promocoes;
    }

    /**
     * Promoções vigentes hoje, indexadas pelo id do prato.
     * Se houver mais de uma para o mesmo prato, vale a de maior desconto.
     */
    @Transactional(readOnly = true)
    public Map<Long, Promocao> promocoesVigentes() {
        LocalDate hoje = LocalDate.now();
        Map<Long, Promocao> porPrato = new HashMap<>();
        for (Promocao p : repository.findByDataInicioLessThanEqualAndDataFimGreaterThanEqual(hoje, hoje)) {
            preencherCalculos(p, hoje);
            porPrato.merge(p.getPrato().getId(), p,
                    (atual, nova) -> atual.getPercentual() >= nova.getPercentual() ? atual : nova);
        }
        return porPrato;
    }

    @Transactional
    public Promocao salvar(Promocao promocao) {
        Prato prato = buscarPrato(promocao);
        validarRegras(promocao, prato);
        promocao.setPrato(prato);
        return repository.save(promocao);
    }

    /** Encerra a promoção: o prato volta ao preço normal (o preço original nunca foi alterado). */
    @Transactional
    public void encerrar(Long id) {
        repository.deleteById(id);
    }

    /** Preço promocional = preço original menos o percentual de desconto, com 2 casas decimais. */
    public BigDecimal calcularPrecoPromocional(BigDecimal precoOriginal, int percentual) {
        return precoOriginal
                .multiply(BigDecimal.valueOf(100L - percentual))
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }

    private Prato buscarPrato(Promocao promocao) {
        if (promocao.getPrato() == null || promocao.getPrato().getId() == null) {
            throw new RegraNegocioException("prato", "Selecione o prato.");
        }
        Long idPrato = promocao.getPrato().getId();
        return pratoRepository.findById(idPrato)
                .orElseThrow(() -> new PratoNaoEncontradoException(idPrato));
    }

    private void validarRegras(Promocao promocao, Prato prato) {
        // Regra 1: o desconto não pode passar de 30%
        Integer percentual = promocao.getPercentual();
        if (percentual == null || percentual < 1 || percentual > DESCONTO_MAXIMO) {
            throw new RegraNegocioException("percentual",
                    "O desconto deve estar entre 1% e " + DESCONTO_MAXIMO + "%.");
        }

        // Regra 2: prato esgotado não pode entrar em promoção
        if (!prato.isDisponivel()) {
            throw new RegraNegocioException("prato", "Prato esgotado não pode entrar em promoção.");
        }

        // Regra 3: o período precisa ser válido (término não pode ser anterior ao início)
        if (promocao.getDataInicio() == null || promocao.getDataFim() == null
                || promocao.getDataFim().isBefore(promocao.getDataInicio())) {
            throw new RegraNegocioException("dataFim",
                    "A data de término não pode ser anterior à data de início.");
        }
    }

    private void preencherCalculos(Promocao promocao, LocalDate hoje) {
        promocao.setPrecoPromocional(
                calcularPrecoPromocional(promocao.getPrato().getPreco(), promocao.getPercentual()));
        if (promocao.getDataFim().isBefore(hoje)) {
            promocao.setSituacao("Encerrada");
        } else if (promocao.getDataInicio().isAfter(hoje)) {
            promocao.setSituacao("Agendada");
        } else {
            promocao.setSituacao("Vigente");
        }
    }
}
