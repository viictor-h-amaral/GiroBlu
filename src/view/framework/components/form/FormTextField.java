package view.framework.components.form;

import java.awt.BorderLayout;
import java.awt.Dimension;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.text.AbstractDocument;
import javax.swing.text.DocumentFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class FormTextField extends JPanel {

    private static final int LARGURA_MINIMA = 112;
    private static final int ALTURA_CAMPO = 31;

    private final JLabel titulo;
    private final JTextField entradaDados;
    private final PanelArredondado fundoEntrada = new PanelArredondado();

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

        this.fundoEntrada.setLayout(new BorderLayout());
        this.fundoEntrada.add(this.entradaDados, BorderLayout.CENTER);

        this.entradaDados.setOpaque(false);
        this.entradaDados.setForeground(Paleta.CINZA_ESCURO);
        this.entradaDados.setFont(SystemFont.FONTE_TEXTO_CAMPO_FORMULARIO);
        this.entradaDados.setHorizontalAlignment(JTextField.CENTER);
        this.entradaDados.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
        this.entradaDados.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent event) {
                atualizarLargura();
            }

            @Override
            public void removeUpdate(DocumentEvent event) {
                atualizarLargura();
            }

            @Override
            public void changedUpdate(DocumentEvent event) {
                atualizarLargura();
            }
        });

        add(this.titulo, BorderLayout.NORTH);
        add(this.fundoEntrada, BorderLayout.CENTER);
        atualizarLargura();
    }

    public void setEditavel(boolean editavel) {
        entradaDados.setEditable(editavel);
    }

    public String getConteudo() {
        return entradaDados.getText().trim();
    }

    public void setConteudo(String conteudo) {
        this.entradaDados.setText(conteudo.trim());
    }

    protected final void setDocumentFilter(DocumentFilter filter) {
        if (!(entradaDados.getDocument() instanceof AbstractDocument)) {
            throw new IllegalStateException("O documento do campo não aceita filtros de entrada.");
        }
        ((AbstractDocument) entradaDados.getDocument()).setDocumentFilter(filter);
    }

    private void atualizarLargura() {
        int larguraTitulo = titulo.getFontMetrics(titulo.getFont()).stringWidth(titulo.getText()) + 16;
        int larguraConteudo = entradaDados.getFontMetrics(entradaDados.getFont())
                .stringWidth(entradaDados.getText()) + 24;
        int largura = Math.max(LARGURA_MINIMA, Math.max(larguraTitulo, larguraConteudo));
        fundoEntrada.setPreferredSize(new Dimension(largura, ALTURA_CAMPO));
        revalidate();
    }

}
