package br.com.tiagoolileite.fipestreams.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record AnoModeloDTO (
        @JsonProperty("code") String codigo,
        @JsonProperty("name") String nome
) {}