package view.frames;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import model.Usuario;
import view.formularios.AdministradorFormulario;
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
import view.framework.components.formulario_grid_frame.FormularioGridFrame;
import view.grids.AdministradoresGrid;

public class AdministradoresFrame extends FormularioGridFrame<Usuario> {

    public AdministradoresFrame() throws IOException {
        this(criarPainel());
    }

    private AdministradoresFrame(FormularioGridPanel<Usuario> painel) {
        super("GiroBlu - Administradores", painel);
    }

    public static FormularioGridPanel<Usuario> criarPainel() throws IOException {
        return new FormularioGridPanel<>(new AdministradorFormulario(), new AdministradoresGrid());
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new AdministradoresFrame().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao abrir administradores",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
