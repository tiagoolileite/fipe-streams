package br.com.tiagoolileite.fipestreams.model;

import java.util.Arrays;
import java.util.Optional;

public enum CategoriaVeiculo {
    CARROS("1", "cars", "Carro"),
    MOTOS("2", "motorcycles", "Moto"),
    CAMINHOES("3", "trucks", "Caminhão");

    private final String opcao;
    private final String slug;
    private final String label;

    CategoriaVeiculo(String opcao, String slug, String label) {
        this.opcao = opcao;
        this.slug = slug;
        this.label = label;
    }

    public static Optional<CategoriaVeiculo> fromOpcao(String opcao) {
        return Arrays.stream(values())
                .filter(c -> c.opcao.equals(opcao))
                .findFirst();
    }

    public String getOpcao() {
        return opcao;
    }

    public String getSlug() {
        return slug;
    }

    public String getLabel() {
        return label;
    }
}
