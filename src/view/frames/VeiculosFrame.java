package view.frames;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Veiculo;
import view.formularios.VeiculoFormulario;
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
import view.framework.components.formulario_grid_frame.FormularioGridFrame;
import view.grids.VeiculosGrid;

public class VeiculosFrame extends FormularioGridFrame<Veiculo> {

    public VeiculosFrame() throws IOException {
        this(criarPainel());
    }

    private VeiculosFrame(FormularioGridPanel<Veiculo> painel) {
        super("GiroBlu - Veículos", painel);
    }

    public static FormularioGridPanel<Veiculo> criarPainel() throws IOException {
        return new FormularioGridPanel<>(new VeiculoFormulario(), new VeiculosGrid());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new VeiculosFrame().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir veículos",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
