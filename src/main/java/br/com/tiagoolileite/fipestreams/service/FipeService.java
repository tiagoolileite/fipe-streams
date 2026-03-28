package br.com.tiagoolileite.fipestreams.service;

import br.com.tiagoolileite.fipestreams.model.AnoModeloDTO;
import br.com.tiagoolileite.fipestreams.model.MarcaDTO;
import br.com.tiagoolileite.fipestreams.model.ModeloDTO;
import br.com.tiagoolileite.fipestreams.model.VeiculoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "fipe", url = "https://fipe.parallelum.com.br/api/v2")
public interface FipeService {

    @GetMapping("/{categoria}/brands")
    List<MarcaDTO> buscarMarcas(@PathVariable String categoria);

    @GetMapping("/{categoria}/brands/{marcaId}/models")
    List<ModeloDTO> buscarModelos(
            @PathVariable String categoria,
            @PathVariable int marcaId
    );

    @GetMapping("/{categoria}/brands/{marcaId}/models/{modeloId}/years")
    List<AnoModeloDTO> buscarAnos(
            @PathVariable String categoria,
            @PathVariable int marcaId,
            @PathVariable int modeloId
    );

    @GetMapping("/{categoria}/brands/{marcaId}/models/{modeloId}/years/{anoId}")
    VeiculoDTO buscarDetalheVeiculo(
            @PathVariable String categoria,
            @PathVariable int marcaId,
            @PathVariable int modeloId,
            @PathVariable String anoId
    );
}
