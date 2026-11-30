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
import view.framework.components.formulario_grid_frame.FormularioGridPanel;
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
        FormularioGridPanel<?> painelVeiculos = VeiculosFrame.criarPainel();
        FormularioGridPanel<?> painelEstacoes = EstacoesFrame.criarPainel();
        FormularioGridPanel<?> painelViagens = ViagensFrame.criarPainel();
        FormularioGridPanel<?> painelClientes = ClientesFrame.criarPainel();
        FormularioGridPanel<?> painelAdministradores = AdministradoresFrame.criarPainel();
        painelTelas.add(painelVeiculos, CARD_VEICULOS);
        painelTelas.add(painelEstacoes, CARD_ESTACOES);
        painelTelas.add(painelViagens, CARD_VIAGENS);
        painelTelas.add(painelClientes, CARD_CLIENTES);
        painelTelas.add(painelAdministradores, CARD_ADMINISTRADORES);

        JPanel painelPrincipal = new JPanel(new BorderLayout());
        painelPrincipal.add(menuLateral, BorderLayout.WEST);
        painelPrincipal.add(painelTelas, BorderLayout.CENTER);
        setContentPane(painelPrincipal);

        menuLateral.adicionarActionListener(ItemMenu.VEICULOS,
                evento -> mostrarTela(CARD_VEICULOS, painelVeiculos));
        menuLateral.adicionarActionListener(ItemMenu.ESTACOES,
                evento -> mostrarTela(CARD_ESTACOES, painelEstacoes));
        menuLateral.adicionarActionListener(ItemMenu.VIAGENS,
                evento -> mostrarTela(CARD_VIAGENS, painelViagens));
        menuLateral.adicionarActionListener(ItemMenu.CLIENTES,
                evento -> mostrarTela(CARD_CLIENTES, painelClientes));
        menuLateral.adicionarActionListener(ItemMenu.ADMINISTRADORES,
                evento -> mostrarTela(CARD_ADMINISTRADORES, painelAdministradores));

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(900, 600));
        setSize(1200, 850);
        setLocationRelativeTo(null);
        cardLayout.show(painelTelas, CARD_VEICULOS);
    }

    private void mostrarTela(String nomeCard, FormularioGridPanel<?> painel) {
        painel.atualizarGrid();
        cardLayout.show(painelTelas, nomeCard);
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
