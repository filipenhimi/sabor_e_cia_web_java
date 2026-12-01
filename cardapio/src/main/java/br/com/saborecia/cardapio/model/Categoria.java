package br.com.saborecia.cardapio.model;

/**
 * Categorias possíveis de um prato do cardápio.
 */
public enum Categoria {

    ENTRADA("Entrada"),
    PRATO_PRINCIPAL("Prato principal"),
    SOBREMESA("Sobremesa"),
    BEBIDA("Bebida");

    private final String descricao;

    Categoria(String descricao) {
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }
}
