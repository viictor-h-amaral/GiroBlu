package view.frames;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Viagem;
import view.formularios.ViagemFormulario;
import view.framework.components.formulario_grid_frame.FormularioGridFrame;
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
import view.grids.ViagensGrid;

public class ViagensFrame extends FormularioGridFrame<Viagem> {

    public ViagensFrame() throws IOException {
        this(criarPainel());
    }

    private ViagensFrame(FormularioGridPanel<Viagem> painel) {
        super("GiroBlu - Viagens", painel);
    }

    public static FormularioGridPanel<Viagem> criarPainel() throws IOException {
        return new FormularioGridPanel<>(new ViagemFormulario(), new ViagensGrid());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new ViagensFrame().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir viagens",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
