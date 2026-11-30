package view.framework.components.side_bar;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.RenderingHints;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.EnumMap;
import java.util.Map;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import view.framework.system.Paleta;

public class MenuLateral extends JPanel {

    public enum ItemMenu {
        ESTACOES,
        VEICULOS,
        VIAGENS,
        CLIENTES,
        ADMINISTRADORES
    }

    private final Map<ItemMenu, MenuButton> botoes = new EnumMap<>(ItemMenu.class);

    public MenuLateral() {
        setLayout(new BorderLayout());
        setPreferredSize(new Dimension(190, 700));
        setOpaque(true);
        setBackground(Paleta.CINZA_ESCURO);
        criarCabecalho();
        criarBotoesMenu();
    }

    public void adicionarActionListener(ItemMenu item, ActionListener listener) {
        if (item == null || listener == null) {
            throw new IllegalArgumentException("Opção do menu e listener são obrigatórios.");
        }
        MenuButton botao = botoes.get(item);
        if (botao == null) {
            throw new IllegalArgumentException("Opção de menu não encontrada: " + item);
        }
        botao.addActionListener(listener);
    }

    private void criarCabecalho() {
        JPanel header = new JPanel(new BorderLayout(4, 0));
        header.setBackground(Paleta.CINZA_ESCURO);
        header.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        header.setPreferredSize(new Dimension(190, 100));

        VerticalLabel brand = new VerticalLabel("GIROBLU");
        brand.setForeground(Paleta.BRANCO);
        brand.setFont(new Font("Roboto", Font.BOLD, 14));
        header.add(brand, BorderLayout.WEST);

        ImageIcon javaIcon = new ImageIcon("resources" + File.separator + "imgs"
                + File.separator + "java-brand.png");
        if (javaIcon.getIconWidth() <= 0 || javaIcon.getIconHeight() <= 0) {
            throw new IllegalArgumentException("Não foi possível carregar o logo Java.");
        }
        Image scaledJavaIcon = javaIcon.getImage().getScaledInstance(56, 56, Image.SCALE_SMOOTH);
        JLabel javaLogo = new JLabel(new ImageIcon(scaledJavaIcon), SwingConstants.CENTER);
        header.add(javaLogo, BorderLayout.CENTER);

        add(header, BorderLayout.NORTH);
    }

    private void criarBotoesMenu() {
        JPanel painelBotoes = new JPanel();
        painelBotoes.setLayout(new BoxLayout(painelBotoes, BoxLayout.Y_AXIS));
        painelBotoes.setBackground(Paleta.CINZA_ESCURO);
        painelBotoes.setBorder(BorderFactory.createEmptyBorder(0, 4, 8, 4));

        adicionarBotao(painelBotoes, ItemMenu.ESTACOES, "ESTAÇÕES", "map-location-dot-solid_GREEN.png");
        painelBotoes.add(Box.createVerticalGlue());
        adicionarBotao(painelBotoes, ItemMenu.VEICULOS, "VEÍCULOS", "bicycle-solid_GREEN.png");
        painelBotoes.add(Box.createVerticalGlue());
        adicionarBotao(painelBotoes, ItemMenu.VIAGENS, "VIAGENS", "plane-departure-solid_GREEN.png");
        painelBotoes.add(Box.createVerticalGlue());
        adicionarBotao(painelBotoes, ItemMenu.CLIENTES, "CLIENTES", "user-regular_GREEN.png");
        painelBotoes.add(Box.createVerticalGlue());
        adicionarBotao(painelBotoes, ItemMenu.ADMINISTRADORES, "ADMINISTRADORES", "users-gear-solid_GREEN.png");

        add(painelBotoes, BorderLayout.CENTER);
    }

    private void adicionarBotao(JPanel painel, ItemMenu item, String label, String imageName) {
        String iconPath = "resources" + File.separator + "imgs" + File.separator
                + "menu" + File.separator + imageName;
        MenuButton botao = new MenuButton(label, iconPath);
        botao.setAlignmentX(CENTER_ALIGNMENT);
        botao.setMaximumSize(new Dimension(Integer.MAX_VALUE, 110));
        botao.setPreferredSize(new Dimension(180, 110));
        botoes.put(item, botao);
        painel.add(botao);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("GiroBlu - Menu lateral");
            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setContentPane(new MenuLateral());
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);
        });
    }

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
