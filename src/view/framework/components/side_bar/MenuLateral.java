package view.framework.components.side_bar;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.io.File;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

import view.framework.system.Paleta;

public class MenuLateral extends JFrame {

    public static void main(String[] args) {
            MenuLateral menu = new MenuLateral();
            menu.setVisible(true);
    }

    public MenuLateral() {
        super("GiroBlu");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setUndecorated(true);
        setResizable(false);
        setEstrutura();
        setCores();
        addMenuButtons();
    }

    private void setCores() {
        getContentPane().setBackground(Paleta.CINZA_ESCURO);
    }

    private void setEstrutura() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setPreferredSize(new Dimension(150, 700));
        setContentPane(sidebar);
        setSize(150, 700);
        setLocationRelativeTo(null);

        JPanel header = new JPanel(new BorderLayout(8, 0));
        header.setBackground(Paleta.CINZA_ESCURO);
        header.setBorder(BorderFactory.createEmptyBorder(10, 10, 8, 10));
        header.setPreferredSize(new Dimension(139, 145));

        VerticalLabel brand = new VerticalLabel("GIROBLU");
        brand.setForeground(Paleta.BRANCO);
        brand.setFont(new Font("Roboto", Font.BOLD, 18));
        header.add(brand, BorderLayout.WEST);

        ImageIcon javaIcon = new ImageIcon("resources" + File.separator + "imgs"
                + File.separator + "java-brand.png");
        if (javaIcon.getIconWidth() <= 0 || javaIcon.getIconHeight() <= 0) {
            throw new IllegalArgumentException("Não foi possível carregar o logo Java.");
        }
        Image scaledJavaIcon = javaIcon.getImage().getScaledInstance(76, 76, Image.SCALE_SMOOTH);
        JLabel javaLogo = new JLabel(new ImageIcon(scaledJavaIcon), SwingConstants.CENTER);
        header.add(javaLogo, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
    }

    private void addMenuButtons() {
        JPanel buttons = new JPanel();
        buttons.setLayout(new BoxLayout(buttons, BoxLayout.Y_AXIS));
        buttons.setBackground(Paleta.CINZA_ESCURO);
        buttons.setBorder(BorderFactory.createEmptyBorder(0, 5, 12, 5));

        buttons.add(createMenuButton("ESTAÇÕES", "map-location-dot-solid_GREEN.png"));
        buttons.add(Box.createVerticalGlue());
        buttons.add(createMenuButton("VEÍCULOS", "bicycle-solid_GREEN.png"));
        buttons.add(Box.createVerticalGlue());
        buttons.add(createMenuButton("CLIENTES", "user-regular_GREEN.png"));
        buttons.add(Box.createVerticalGlue());
        buttons.add(createMenuButton("ADM", "users-gear-solid_GREEN.png"));
        buttons.add(Box.createVerticalGlue());

        add(buttons, BorderLayout.CENTER);
    }

    private MenuButton createMenuButton(String label, String imageName) {
        String iconPath = "resources" + File.separator + "imgs" + File.separator
                + "menu" + File.separator + imageName;
        MenuButton button = new MenuButton(label, iconPath);
        button.setAlignmentX(CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));
        button.setPreferredSize(new Dimension(138, 125));
        return button;
    }

    //classe aninhada
    private static class VerticalLabel extends JLabel {
        private VerticalLabel(String text) {
            super(text, SwingConstants.CENTER);
            setPreferredSize(new Dimension(22, 100));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                    RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            g2.rotate(-Math.PI / 2, getWidth() / 2.0, getHeight() / 2.0);
            int textWidth = g2.getFontMetrics().stringWidth(getText());
            int baseline = (getHeight() + g2.getFontMetrics().getAscent()
                    - g2.getFontMetrics().getDescent()) / 2;
            g2.setColor(getForeground());
            g2.drawString(getText(), (getWidth() - textWidth) / 2, baseline);
            g2.dispose();
        }
    }
}
