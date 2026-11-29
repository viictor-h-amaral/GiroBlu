package view.grids;

import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import model.Viagem;
import repository.repositories.ViagemRepository;
import view.framework.components.grid.Grid;

public class ViagensGrid extends Grid<Viagem> {

    private static final DateTimeFormatter FORMATADOR_DE_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final NumberFormat FORMATADOR_DE_MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public ViagensGrid() throws IOException {
        super("VIAGENS", ViagemRepository.getInstance(),
                "Código", "Cliente", "Veículo", "Origem", "Início", "Término", "Duração", "Valor");
        atualizar();
    }

    @Override
    protected Object[] obterValores(Viagem viagem) {
        boolean finalizada = viagem.getDataHoraFinal() != null;
        String termino = finalizada ? viagem.getDataHoraFinal().format(FORMATADOR_DE_DATA) : "Em andamento";
        String duracao = finalizada
                ? viagem.calcularMinutosViagem() + " min"
                : "Em andamento";
        String valor = finalizada
                ? FORMATADOR_DE_MOEDA.format(viagem.calcularValorViagem())
                : "-";

        return new Object[] {
                viagem.getCodigo(),
                viagem.getViajante().getNome(),
                viagem.getVeiculo().getModelo(),
                viagem.getEstacaoOrigem().getNome(),
                viagem.getDataHoraInicio().format(FORMATADOR_DE_DATA),
                termino,
                duracao,
                valor
        };
    }
}
