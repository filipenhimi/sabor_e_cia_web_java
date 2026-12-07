package br.com.saborecia.cardapio.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.repository.PratoRepository;

@Service
public class PratoService {
    private final PratoRepository repository;

    public PratoService(PratoRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Prato> listarTodos() {
        return repository.findAllByOrderByNomeAsc();
    }

    @Transactional(readOnly = true)
    public Prato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new PratoNaoEncontradoException(id));
    }

    @Transactional
    public Prato salvar(Prato prato) {
        validarRegras(prato);
        return repository.save(prato);
    }

    @Transactional
    public Prato atualizar(Long id, Prato dados) {
        Prato existente = buscarPorId(id);
        dados.setId(id);
        validarRegras(dados);

        existente.setNome(dados.getNome());
        existente.setDescricao(dados.getDescricao());
        existente.setPreco(dados.getPreco());
        existente.setCategoria(dados.getCategoria());
        existente.setDisponivel(dados.isDisponivel());
        return repository.save(existente);
    }

    @Transactional
    public void excluir(Long id) {
        Prato prato = buscarPorId(id);
        repository.delete(prato);
    }

    private void validarRegras(Prato prato) {
        // Regra 1: o preço deve ser maior que zero
        if (prato.getPreco() == null || prato.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RegraNegocioException("preco", "O preço deve ser maior que zero.");
        }

        // Regra 2: não pode haver dois pratos com o mesmo nome
        String nome = prato.getNome() == null ? "" : prato.getNome().trim();
        prato.setNome(nome);
        boolean nomeRepetido = (prato.getId() == null)
                ? repository.existsByNomeIgnoreCase(nome)
                : repository.existsByNomeIgnoreCaseAndIdNot(nome, prato.getId());
        if (nomeRepetido) {
            throw new RegraNegocioException("nome", "Já existe um prato com esse nome.");
        }
    }
}
