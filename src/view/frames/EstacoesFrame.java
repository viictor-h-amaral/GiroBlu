package view.frames;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Estacao;
import view.formularios.EstacaoFormulario;
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
import view.framework.components.formulario_grid_frame.FormularioGridFrame;
import view.grids.EstacoesGrid;

public class EstacoesFrame extends FormularioGridFrame<Estacao> {

    public EstacoesFrame() throws IOException {
        this(criarPainel());
    }

    private EstacoesFrame(FormularioGridPanel<Estacao> painel) {
        super("GiroBlu - Estações", painel);
    }

    public static FormularioGridPanel<Estacao> criarPainel() throws IOException {
        return new FormularioGridPanel<>(new EstacaoFormulario(), new EstacoesGrid());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new EstacoesFrame().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir estações",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
