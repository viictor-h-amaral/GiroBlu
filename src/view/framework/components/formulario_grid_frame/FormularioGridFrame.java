package view.framework.components.formulario_grid_frame;

import java.awt.Dimension;

import javax.swing.JFrame;

import contracts.Salvavel;
import view.framework.components.form.Formulario;
import view.framework.components.grid.Grid;

public class FormularioGridFrame<T extends Salvavel> extends JFrame {

    public FormularioGridFrame(String titulo, Formulario<T> formulario, Grid<T> grid) {
        this(titulo, new FormularioGridPanel<>(formulario, grid));
    }

    public FormularioGridFrame(String titulo, FormularioGridPanel<T> painel) {
        super(titulo);
        setContentPane(painel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setSize(1100, 800);
        setLocationRelativeTo(null);
    }
}
