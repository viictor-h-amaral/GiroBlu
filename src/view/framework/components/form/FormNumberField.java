package view.framework.components.form;

import javax.swing.text.AttributeSet;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;

public class FormNumberField extends FormTextField {

    private boolean valueTypeInteger;

    public FormNumberField(String titulo, boolean integer) {
        super(titulo);
        this.valueTypeInteger = integer;
        setDocumentFilter(new FiltroNumerico());
    }

    public FormNumberField(String titulo, String conteudo, boolean integer) {
        super(titulo, conteudo.trim());
        validarConteudo(conteudo);
        this.valueTypeInteger = integer;
        setDocumentFilter(new FiltroNumerico());
    }

    @Override
    public void setConteudo(String conteudo) {
        validarConteudo(conteudo);
        super.setConteudo(conteudo.trim());
    }

    public double getValor() {
        String conteudo = getConteudo().replace(',', '.');
        if (conteudo.isEmpty() || ".".equals(conteudo)) {
            throw new IllegalStateException("Informe um número completo.");
        }
        double valor = Double.parseDouble(conteudo);
        if (!Double.isFinite(valor)) {
            throw new IllegalStateException("O número informado está fora do intervalo permitido.");
        }
        return valor;
    }

    private void validarConteudo(String conteudo) {
        if (!numberFilter(conteudo.trim())) {
            throw new IllegalArgumentException(this.valueTypeInteger ?
                "O campo aceita apenas números."
                : "O campo aceita apenas números e separador decimal.");
        }
    }

    private class FiltroNumerico extends DocumentFilter {

        @Override
        public void insertString(FilterBypass bypass, int offset, String texto, AttributeSet atributos)
                throws BadLocationException {
            replace(bypass, offset, 0, texto, atributos);
        }

        @Override
        public void replace(FilterBypass bypass, int offset, int tamanho, String texto, AttributeSet atributos)
                throws BadLocationException {
            String atual = bypass.getDocument().getText(0, bypass.getDocument().getLength());
            String inserido = texto == null ? "" : texto;
            String resultado = atual.substring(0, offset) + inserido + atual.substring(offset + tamanho);

            if (numberFilter(resultado)) {
                bypass.replace(offset, tamanho, texto, atributos);
            }
        }
    }

    private boolean numberFilter(String valor) {
        if (valueTypeInteger) {
            return valor.matches("[0-9]+") || valor.isBlank();
        }
        return valor.matches("[0-9]*(?:[.,][0-9]*)?") || valor.isBlank();
    }
}
