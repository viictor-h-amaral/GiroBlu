package view.framework.components.form;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class FormComboBox<T> extends JPanel {

    private final JLabel titulo;
    private final JComboBox<T> selecao;

    public FormComboBox(String titulo) {
        this.titulo = new JLabel(titulo);
        this.selecao = new JComboBox<>();
        formatarElementos();
    }

    private void formatarElementos() {
        setLayout(new BorderLayout(0, 2));
        setOpaque(false);

        titulo.setForeground(Paleta.CINZA_ESCURO);
        titulo.setFont(SystemFont.FONTE_TITULO_CAMPO_FORMULARIO);
        titulo.setHorizontalAlignment(JLabel.CENTER);

        selecao.setBackground(Paleta.CINZA_CLARO);
        selecao.setForeground(Paleta.CINZA_ESCURO);
        selecao.setFont(SystemFont.FONTE_TEXTO_CAMPO_FORMULARIO);
        selecao.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        selecao.setPreferredSize(new Dimension(112, 31));

        add(titulo, BorderLayout.NORTH);
        add(selecao, BorderLayout.CENTER);
    }

    public void adicionarOpcao(T opcao) {
        selecao.addItem(opcao);
    }

    public T getOpcaoSelecionada() {
        int indice = selecao.getSelectedIndex();
        return indice < 0
                ? null
                : selecao.getItemAt(indice);
    }

    public void setOpcaoSelecionada(T opcao) {
        selecao.setSelectedItem(opcao);
    }

    public void addActionListener(ActionListener listener) {
        selecao.addActionListener(listener);
    }

    public void setEditavel(boolean editavel) {
        selecao.setEnabled(editavel);
    }
}
