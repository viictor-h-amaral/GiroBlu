package view.framework.components.form;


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
        setOpaque(true);
        setContentAreaFilled(true);
        setBorderPainted(false);
        setFocusPainted(false);
        setBackground(Paleta.AZUL);
        setForeground(Paleta.CINZA_ESCURO);
        setFont(SystemFont.FONTE_COMANDO_FORMULARIO);
        setHorizontalAlignment(SwingConstants.CENTER);
        setBorder(BorderFactory.createEmptyBorder(8, 16, 8, 16));
    }
}
