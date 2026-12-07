package br.com.saborecia.cardapio;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import br.com.saborecia.cardapio.model.Categoria;
import br.com.saborecia.cardapio.model.Prato;
import br.com.saborecia.cardapio.repository.PratoRepository;
import br.com.saborecia.cardapio.service.PratoService;
import br.com.saborecia.cardapio.service.RegraNegocioException;

@ExtendWith(MockitoExtension.class)
public class PratoServiceTests {
    
    @Mock
    private PratoRepository repository;

    @InjectMocks
    private PratoService service;

    @Test
    void deveSalvarPratoValido() {
        Prato prato = new Prato("  Feijoada  ", "Completa", new BigDecimal("49.90"), Categoria.PRATO_PRINCIPAL, true);
        when(repository.existsByNomeIgnoreCase("Feijoada")).thenReturn(false);
        when(repository.save(prato)).thenReturn(prato);

        Prato salvo = service.salvar(prato);

        assertEquals("Feijoada", salvo.getNome());
        verify(repository).save(prato);
    }

    @Test
    void deveRejeitarPrecoZero() {
        Prato prato = new Prato("Pudim", null, BigDecimal.ZERO, Categoria.SOBREMESA, true);

        RegraNegocioException erro = assertThrows(RegraNegocioException.class, () -> service.salvar(prato));

        assertEquals("preco", erro.getCampo());
        verify(repository, never()).save(any());
    }

    @Test
    void deveRejeitarNomeRepetido() {
        Prato prato = new Prato("Feijoada", null, new BigDecimal("49.90"), Categoria.PRATO_PRINCIPAL, true);
        when(repository.existsByNomeIgnoreCase("Feijoada")).thenReturn(true);

        RegraNegocioException erro = assertThrows(RegraNegocioException.class, () -> service.salvar(prato));

        assertEquals("nome", erro.getCampo());
        verify(repository, never()).save(any());
    }
}
