package com.petfriends.transporte.domain;

import jakarta.persistence.Embeddable;
import lombok.NonNull;

import java.io.Serializable;

@Embeddable
public record EnderecoEntrega(
        @NonNull String rua,
        @NonNull String numero,
        @NonNull String bairro,
        @NonNull String cidade,
        @NonNull String estado,
        @NonNull String cep
) implements Serializable {
    public EnderecoEntrega {
        if (rua.isBlank() || numero.isBlank() || bairro.isBlank() ||
                cidade.isBlank() || estado.isBlank() || cep.isBlank()) {
            throw new IllegalArgumentException("Todos os campos de endereço devem ser preenchidos.");
        }
    }

    @Override
    public String toString() {
        return String.format("%s, %s - %s, %s/%s - %s", rua, numero, bairro, cidade, estado, cep);
    }
}

