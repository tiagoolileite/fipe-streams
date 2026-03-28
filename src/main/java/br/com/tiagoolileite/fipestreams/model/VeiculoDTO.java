package br.com.tiagoolileite.fipestreams.model;

import com.fasterxml.jackson.annotation.JsonProperty;

// Campos omitidos: codeFipe, fuelAcronym, referenceMonth, priceHistory, vehicleType
public record VeiculoDTO(
        @JsonProperty("brand")
        String marca,

        @JsonProperty("fuel")
        String combustivel,

        @JsonProperty("model")
        String modelo,

        @JsonProperty("modelYear")
        int anoModelo,

        @JsonProperty("price")
        String preco,

        @JsonProperty("vehicleType")
        int tipoVeiculo
) {
    @Override
    public String toString() {
        return "Veículo [" +
                "valor='" + preco + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", ano=" + anoModelo +
                ", combustível='" + combustivel + '\'' +
                ']';
    }
}

