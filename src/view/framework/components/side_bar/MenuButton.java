package view.framework.components.side_bar;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Image;

import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class MenuButton extends JButton {

    public MenuButton(String buttonName, String iconPath) {
        super(buttonName);
        ImageIcon sourceIcon = new ImageIcon(iconPath);
        if (sourceIcon.getIconWidth() <= 0 || sourceIcon.getIconHeight() <= 0) {
            throw new IllegalArgumentException("Não foi possível carregar o ícone: " + iconPath);
        }

        Image scaledImage = sourceIcon.getImage().getScaledInstance(72, 72, Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(scaledImage));
        setFont(SystemFont.FONTE_BOTAO_MENU);
        setForeground(Paleta.BRANCO);
        setBackground(Paleta.CINZA_ESCURO);
        setHorizontalAlignment(CENTER);
        setHorizontalTextPosition(CENTER);
        setVerticalTextPosition(BOTTOM);
        setIconTextGap(6);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
    }
}