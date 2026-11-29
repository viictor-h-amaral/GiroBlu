package view.framework.components.form;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class FormTextField extends JPanel {

    public FormTextField(String titulo, String conteudo) {
        this.titulo = new JLabel(titulo);
        this.entradaDados = new JTextField(conteudo);
        formatarElementos();
    }

    public FormTextField(String titulo) {
        this.titulo = new JLabel(titulo);
        this.entradaDados = new JTextField();
        formatarElementos();
    }

    private void formatarElementos() {
        setLayout(new BorderLayout(0, 2));
        setOpaque(false);

        this.titulo.setForeground(Paleta.CINZA_ESCURO);
        this.titulo.setFont(SystemFont.FONTE_TITULO_CAMPO_FORMULARIO);
        this.titulo.setHorizontalAlignment(JLabel.CENTER);

        this.entradaDados.setBackground(Paleta.CINZA_CLARO);
        this.entradaDados.setForeground(Paleta.CINZA_ESCURO);
        this.entradaDados.setFont(SystemFont.FONTE_TEXTO_CAMPO_FORMULARIO);
        this.entradaDados.setHorizontalAlignment(JTextField.CENTER);
        this.entradaDados.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        this.entradaDados.setPreferredSize(new Dimension(112, 31));

        add(this.titulo, BorderLayout.NORTH);
        add(this.entradaDados, BorderLayout.CENTER);
    }

    private final JTextField entradaDados;

    public void setEditavel(boolean editavel) {
        entradaDados.setEditable(editavel);
    }

    public String getConteudo() {
        return entradaDados.getText().trim();
    }

    public void setConteudo(String conteudo) {
        this.entradaDados.setText(conteudo.trim());
    }

    private final JLabel titulo;

}
