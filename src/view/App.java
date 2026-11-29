package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.io.IOException;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import view.frames.AdministradoresFrame;
import view.frames.ClientesFrame;
import view.frames.EstacoesFrame;
import view.frames.VeiculosFrame;
import view.frames.ViagensFrame;
import view.framework.components.side_bar.MenuLateral;
import view.framework.components.side_bar.MenuLateral.ItemMenu;

public class App extends JFrame {

    private static final String CARD_VEICULOS = "veiculos";
    private static final String CARD_VIAGENS = "viagens";
    private static final String CARD_ESTACOES = "estacoes";
    private static final String CARD_CLIENTES = "clientes";
    private static final String CARD_ADMINISTRADORES = "administradores";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel painelTelas = new JPanel(cardLayout);

    public App() throws IOException {
        super("GiroBlu");

        MenuLateral menuLateral = new MenuLateral();
        painelTelas.add(VeiculosFrame.criarPainel(), CARD_VEICULOS);
        painelTelas.add(EstacoesFrame.criarPainel(), CARD_ESTACOES);
        painelTelas.add(ViagensFrame.criarPainel(), CARD_VIAGENS);
        painelTelas.add(ClientesFrame.criarPainel(), CARD_CLIENTES);
        painelTelas.add(AdministradoresFrame.criarPainel(), CARD_ADMINISTRADORES);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.add(menuLateral, BorderLayout.WEST);
        painelPrincipal.add(painelTelas, BorderLayout.CENTER);
        setContentPane(painelPrincipal);

        menuLateral.adicionarActionListener(ItemMenu.VEICULOS,
                evento -> cardLayout.show(painelTelas, CARD_VEICULOS));
        menuLateral.adicionarActionListener(ItemMenu.ESTACOES,
                evento -> cardLayout.show(painelTelas, CARD_ESTACOES));
        menuLateral.adicionarActionListener(ItemMenu.VIAGENS,
                evento -> cardLayout.show(painelTelas, CARD_VIAGENS));
        menuLateral.adicionarActionListener(ItemMenu.CLIENTES,
                evento -> cardLayout.show(painelTelas, CARD_CLIENTES));
        menuLateral.adicionarActionListener(ItemMenu.ADMINISTRADORES,
                evento -> cardLayout.show(painelTelas, CARD_ADMINISTRADORES));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setSize(1200, 850);
        setLocationRelativeTo(null);
        cardLayout.show(painelTelas, CARD_VEICULOS);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new App().setVisible(true);
            } catch (IOException erro) {
                JOptionPane.showMessageDialog(null, erro.getMessage(), "Erro ao iniciar o GiroBlu",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
