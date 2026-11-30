package view.frames;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Usuario;
import view.formularios.ClienteFormulario;
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
import view.framework.components.formulario_grid_frame.FormularioGridFrame;
import view.grids.ClientesGrid;

public class ClientesFrame extends FormularioGridFrame<Usuario> {

    public ClientesFrame() throws IOException {
        this(criarPainel());
    }

    private ClientesFrame(FormularioGridPanel<Usuario> painel) {
        super("GiroBlu - Clientes", painel);
    }

    public static FormularioGridPanel<Usuario> criarPainel() throws IOException {
        return new FormularioGridPanel<>(new ClienteFormulario(), new ClientesGrid());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new ClientesFrame().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir clientes",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
