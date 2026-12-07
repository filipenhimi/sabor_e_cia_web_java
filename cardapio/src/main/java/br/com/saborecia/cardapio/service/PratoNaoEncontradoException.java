package br.com.saborecia.cardapio.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;


/**
 * Lançada quando o prato procurado não existe. Resulta em HTTP 404.
 */
@ResponseStatus(HttpStatus.NOT_FOUND)
public class PratoNaoEncontradoException extends RuntimeException {

    public PratoNaoEncontradoException(Long id) {
        super("Prato não encontrado: " + id);
    }
}
