package view.framework.components.formulario_grid_frame;

import java.awt.BorderLayout;
import java.io.IOException;

import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSplitPane;
import javax.swing.event.ListSelectionEvent;

import contracts.Salvavel;
import view.framework.components.form.Formulario;
import view.framework.components.grid.Grid;

public class FormularioGridPanel<T extends Salvavel> extends JPanel {

    private final Formulario<T> formulario;
    private final Grid<T> grid;

    public FormularioGridPanel(Formulario<T> formulario, Grid<T> grid) {
        super(new BorderLayout());
        if (formulario == null || grid == null) {
            throw new IllegalArgumentException("Formulário e grid são obrigatórios.");
        }

        this.formulario = formulario;
        this.grid = grid;

        JSplitPane painelPrincipal = new JSplitPane(JSplitPane.VERTICAL_SPLIT, formulario, grid);
        painelPrincipal.setResizeWeight(0.42);
        painelPrincipal.setContinuousLayout(true);
        painelPrincipal.setBorder(BorderFactory.createEmptyBorder());
        painelPrincipal.setDividerLocation(350);
        add(painelPrincipal, BorderLayout.CENTER);

        grid.getTabela().getSelectionModel().addListSelectionListener(this::carregarEntidadeSelecionada);
        formulario.adicionarListenerAlteracao(this::atualizarGrid);
    }

    private void carregarEntidadeSelecionada(ListSelectionEvent evento) {
        if (evento.getValueIsAdjusting()) {
            return;
        }

        T entidadeSelecionada = grid.getEntidadeSelecionada();
        if (entidadeSelecionada != null) {
            formulario.carregarEntidade(entidadeSelecionada);
        }
    }

    private void atualizarGrid() {
        try {
            grid.atualizar();
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this,
                    "O registro foi salvo, mas não foi possível atualizar a grid.\n" + erro.getMessage(),
                    "Erro ao atualizar a grid", JOptionPane.ERROR_MESSAGE);
        }
    }
}
