package com.gabriel.Spring_boot_security_v2.dto.produto;

import com.gabriel.Spring_boot_security_v2.model.Produto;

public record ProdutoResponseDTO(Long id, String nome, int valor) {

    public ProdutoResponseDTO(Produto produto) {
        this(
                produto.getId(),
                produto.getNome(),
                produto.getValor()
        );
    }
}
