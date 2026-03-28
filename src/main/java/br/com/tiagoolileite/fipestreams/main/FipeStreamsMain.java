package br.com.tiagoolileite.fipestreams.main;

import br.com.tiagoolileite.fipestreams.model.*;
import br.com.tiagoolileite.fipestreams.service.FipeService;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.stream.Collectors;

@Component
public class FipeStreamsMain {

    private final Scanner scanner = new Scanner(System.in);

    private final FipeService fipeService;

    public FipeStreamsMain(FipeService fipeService) {
        this.fipeService = fipeService;
    }

    public void iniciar() {
        String categoria = selecionarCategoria();

        List<MarcaDTO> marcas = fipeService.buscarMarcas(categoria);
        MarcaDTO marca = selecionarMarca(marcas);

        List<ModeloDTO> modelos = fipeService.buscarModelos(categoria, marca.codigo());
        ModeloDTO modelo = selecionarModelo(modelos);

        List<AnoModeloDTO> anosModelo = fipeService.buscarAnos(categoria, marca.codigo(), modelo.codigo());
        List<VeiculoDTO> veiculosDoAnoSelecionado = new ArrayList<>();

        for  (AnoModeloDTO ano : anosModelo) {
            veiculosDoAnoSelecionado.add(
                    fipeService.buscarDetalheVeiculo(categoria, marca.codigo(), modelo.codigo(), ano.codigo())
            );
        }

        veiculosDoAnoSelecionado.forEach(System.out::println);

        scanner.close();
    }

    private String selecionarCategoria() {
        String opcaoCategoriaSelecionada;

        do {
            exibirMenuCategorias();
            opcaoCategoriaSelecionada = scanner.nextLine().trim();

            if (opcaoCategoriaInvalida(opcaoCategoriaSelecionada)) {
                System.out.println("\nOpção inválida! Digite 1, 2 ou 3.\n");
            }

        } while (opcaoCategoriaInvalida(opcaoCategoriaSelecionada));

        final String opcaoFinal = opcaoCategoriaSelecionada;
        return CategoriaVeiculo.fromOpcao(opcaoCategoriaSelecionada)
                .map(CategoriaVeiculo::getSlug)
                .orElseThrow(() -> new IllegalStateException(
                        "Opção inesperada: " + opcaoFinal
                ));
    }

    private void exibirMenuCategorias() {
        var opcoes = Arrays.stream(CategoriaVeiculo.values())
                .map(c -> c.getOpcao() + " - " + c.getLabel())
                .collect(Collectors.joining("\n"));

        System.out.println("Pesquisa FIPE - Escolha uma categoria:\n" + opcoes + "\n");
    }

    private boolean opcaoCategoriaInvalida(String opcao) {
        return CategoriaVeiculo.fromOpcao(opcao).isEmpty();
    }

    private MarcaDTO selecionarMarca(List<MarcaDTO> marcas) {
        String codigoMarcaSelecionada;
        Optional<MarcaDTO> marcaSelecionada;

        do {
            exibirMenuMarca(marcas);
            codigoMarcaSelecionada = scanner.nextLine().trim();

            String codigoFinal = codigoMarcaSelecionada;
            marcaSelecionada = marcas.stream()
                    .filter(m -> String.valueOf(m.codigo()).equalsIgnoreCase(codigoFinal))
                    .findFirst();

            if (marcaSelecionada.isEmpty()) {
                System.out.println("\nMarca não encontrada! Tente novamente.");
            }
        } while (marcaSelecionada.isEmpty());

        return marcaSelecionada.get();
    }

    private void exibirMenuMarca(List<MarcaDTO> marcas) {
        marcas.stream()
                .map(m -> "Código: " + m.codigo() + "  Marca: " + m.nome())
                .forEach(System.out::println);

        System.out.println("\nEscolha uma marca usando o código: \n");
    }

    private ModeloDTO selecionarModelo(List<ModeloDTO> modelos) {
        String nomeModelo;
        String codigoModelo;
        List<ModeloDTO> resultado;
        Optional<ModeloDTO> modeloSelecionado = Optional.empty();

        do {
            exibirMenuModeloBuscaParcial(modelos);
            nomeModelo = scanner.nextLine().trim();

            String nomeParcial = nomeModelo;
            resultado = modelos.stream()
                    .filter(m -> m.nome().toLowerCase().contains(nomeParcial.toLowerCase()))
                    .collect(Collectors.toList());

            if (resultado.isEmpty()) {
                System.out.println("\nModelo não encontrado! Tente novamente.");
            }
        } while (resultado.isEmpty());

        do {
            exibirMenuModeloFinal(resultado);
            codigoModelo = scanner.nextLine().trim();

            try {
                int codigoModeloFinal = Integer.parseInt(codigoModelo);
                modeloSelecionado = resultado.stream()
                        .filter(m -> m.codigo() == codigoModeloFinal)
                        .findFirst();

                if (modeloSelecionado.isEmpty()) {
                    System.out.println("\nModelo não encontrado! Tente novamente.");
                }
            } catch (NumberFormatException e) {
                System.out.println("\nEntrada inválida! Digite o código à ser pesquisado usando apenas números.");
            }
        } while (modeloSelecionado.isEmpty());

        return modeloSelecionado.get();
    }

    private void exibirMenuModeloBuscaParcial(List<ModeloDTO> modelos) {
        modelos.stream()
                .map(ModeloDTO::nome)
                .forEach(System.out::println);

        System.out.println("\nDigite um trecho do nome do veículo para consulta: \n");
    }

    private void exibirMenuModeloFinal(List<ModeloDTO> resultado) {
        resultado.stream()
                .map(m -> "Código: " + m.codigo() + "  Modelo: " + m.nome())
                .forEach(System.out::println);

        System.out.println("\nDigite o código do modelo para consultar valores: \n");
    }
}
