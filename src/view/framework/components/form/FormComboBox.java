package view.framework.components.form;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.plaf.basic.BasicComboBoxUI;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class FormComboBox<T> extends JPanel {

    private static final int LARGURA_MINIMA = 112;
    private static final int ALTURA_CAMPO = 31;
    private static final int ESPACO_TITULO = 2;
    private static final int FOLGA_TITULO = 16;
    private static final int FOLGA_OPCOES = 64;

    private final JLabel titulo;
    private final JComboBox<T> selecao = new JComboBox<>();
    private final PanelArredondado fundoSelecao = new PanelArredondado();

    public FormComboBox(String titulo) {
        this.titulo = new JLabel(titulo);
        formatarElementos();
    }

    private void formatarElementos() {
        setLayout(new BorderLayout(0, ESPACO_TITULO));
        setOpaque(false);

        titulo.setForeground(Paleta.CINZA_ESCURO);
        titulo.setFont(SystemFont.FONTE_TITULO_CAMPO_FORMULARIO);
        titulo.setHorizontalAlignment(JLabel.CENTER);

        configurarSelecao();

        fundoSelecao.setLayout(new BorderLayout());
        fundoSelecao.setBackground(Paleta.CINZA_CLARO);
        fundoSelecao.add(selecao, BorderLayout.CENTER);

        add(titulo, BorderLayout.NORTH);
        add(fundoSelecao, BorderLayout.CENTER);
        atualizarLargura();
    }

    private void configurarSelecao() {
        selecao.setOpaque(false);
        selecao.setForeground(Paleta.CINZA_ESCURO);
        selecao.setBackground(Paleta.CINZA_CLARO);
        selecao.setFont(SystemFont.FONTE_TEXTO_CAMPO_FORMULARIO);
        selecao.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 4));

        selecao.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> lista, Object valor, int indice, boolean selecionado, boolean foco) {
                super.getListCellRendererComponent(lista, valor, indice, false, false);
                setHorizontalAlignment(CENTER);
                setFont(SystemFont.FONTE_TEXTO_CAMPO_FORMULARIO);
                setForeground(Paleta.CINZA_ESCURO);
                setBackground(Paleta.CINZA_CLARO);
                setOpaque(true);
                return this;
            }
        });

        selecao.setUI(new BasicComboBoxUI() {
            @Override
            public void paintCurrentValue(Graphics g, Rectangle area, boolean foco) {
                Component valor = comboBox.getRenderer()
                        .getListCellRendererComponent(listBox, comboBox.getSelectedItem(), -1, false, false);
                currentValuePane.paintComponent(g, valor, comboBox, area.x, area.y, area.width, area.height, false);
            }

            @Override
            protected JButton createArrowButton() {
                return new BotaoSeta();
            }
        });
    }

    public void adicionarOpcao(T opcao) {
        selecao.addItem(opcao);
        atualizarLargura();
    }

    public void limparOpcoes() {
        selecao.removeAllItems();
        atualizarLargura();
    }

    public T getOpcaoSelecionada() {
        return selecao.getItemAt(selecao.getSelectedIndex());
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

    private void atualizarLargura() {
        FontMetrics metricasTitulo = titulo.getFontMetrics(titulo.getFont());
        FontMetrics metricasOpcoes = selecao.getFontMetrics(selecao.getFont());

        int largura = Math.max(LARGURA_MINIMA, metricasTitulo.stringWidth(titulo.getText()) + FOLGA_TITULO);
        for (int i = 0; i < selecao.getItemCount(); i++) {
            String texto = String.valueOf(selecao.getItemAt(i));
            largura = Math.max(largura, metricasOpcoes.stringWidth(texto) + FOLGA_OPCOES);
        }

        int altura = titulo.getPreferredSize().height + ESPACO_TITULO + ALTURA_CAMPO;
        setPreferredSize(new Dimension(largura, altura));
        revalidate();
    }

    private static class BotaoSeta extends JButton {

        BotaoSeta() {
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusable(false);
            setPreferredSize(new Dimension(22, ALTURA_CAMPO));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D designBotao = (Graphics2D) g.create();
            designBotao.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            designBotao.setColor(isEnabled() ? Paleta.CINZA_ESCURO : Paleta.CINZA_CLARO);

            int x = getWidth() / 2;
            int y = getHeight() / 2;
            designBotao.fillPolygon(
                                    new int[] { x - 4, x + 4, x },
                                    new int[] { y - 2, y - 2, y + 2 },
                                    3
                                );
            designBotao.dispose();
        }
    }
}