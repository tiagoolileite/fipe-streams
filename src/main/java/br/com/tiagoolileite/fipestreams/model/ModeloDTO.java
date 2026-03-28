package br.com.tiagoolileite.fipestreams.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ModeloDTO (
        @JsonProperty("code") int codigo,
        @JsonProperty("name") String nome
) {}