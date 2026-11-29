package view.framework.components.form;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.SwingConstants;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class FormButton extends JButton {

    public FormButton(String texto) {
        super(texto);
        formatarElemento();
    }

    private void formatarElemento() {
        setOpaque(false);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setBackground(Paleta.AZUL);
        setForeground(Paleta.CINZA_ESCURO);
        setFont(SystemFont.FONTE_COMANDO_FORMULARIO);
        setHorizontalAlignment(SwingConstants.CENTER);
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        Graphics2D graficoNovoCantosRedondos = (Graphics2D) graphics.create();
        graficoNovoCantosRedondos.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graficoNovoCantosRedondos.setColor(getBackground());
        graficoNovoCantosRedondos.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
        graficoNovoCantosRedondos.dispose();
        super.paintComponent(graphics);
    }
}
