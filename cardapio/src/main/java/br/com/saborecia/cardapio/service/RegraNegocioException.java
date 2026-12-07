package br.com.saborecia.cardapio.service;

public class RegraNegocioException extends RuntimeException {
    private final String campo;

    public RegraNegocioException(String campo, String mensagem) {
        super(mensagem);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}