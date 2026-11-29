package view.grids;

import java.io.IOException;
import java.text.NumberFormat;
import java.util.Locale;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import auxiliares.EstadoAtualVeiculo;
import model.Veiculo;
import repository.repositories.VeiculoRepository;
import view.framework.components.grid.Grid;

public class VeiculosGrid extends Grid<Veiculo> {

    public VeiculosGrid() throws IOException {
        super("VEICULOS", VeiculoRepository.getInstance(),
                "Código", "Modelo", "Situação", "Valor desbloqueio", "Valor por minuto", "Estação");
        atualizar();
    }

    @Override
    protected Object[] obterValores(Veiculo entidade) {
        String nomeEstacao = entidade.getEstacao() == null
                ? ""
                : entidade.getEstacao().getNome();

        var formatadorMoeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

        return new Object[] {
                entidade.getCodigo(),
                entidade.getModelo(),
                obterSituacao(entidade.getEstadoAtual()),
                formatadorMoeda.format(entidade.getValorDesbloqueio()),
                formatadorMoeda.format(entidade.getValorPorMinuto()),
                nomeEstacao
        };
    }

    private String obterSituacao(EstadoAtualVeiculo estado) {
        switch (estado) {
            case DISPONIVEL:
                return "Disponível";
            case EM_MANUTENCAO:
                return "Em manutenção";
            case EM_VIAGEM:
                return "Em viagem";
            default:
                throw new IllegalStateException("Estado de veículo não reconhecido: " + estado);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                JFrame janela = new JFrame("GiroBlu - Veículos");
                janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                janela.setContentPane(new VeiculosGrid());
                janela.setSize(900, 500);
                janela.setLocationRelativeTo(null);
                janela.setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir a grid",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
