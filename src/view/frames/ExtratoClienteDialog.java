package view.frames;

import java.awt.BorderLayout;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.awt.Window;
import java.io.IOException;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;

import auxiliares.TipoOperacaoCarteira;
import model.Cliente;
import model.OperacaoCarteira;
import model.Viagem;
import repository.repositories.OperacaoCarteiraRepository;
import repository.repositories.ViagemRepository;
import view.framework.components.form.FormButton;
import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public class ExtratoClienteDialog extends JDialog {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    public ExtratoClienteDialog(Window proprietario, Cliente cliente) throws IOException {
        super(proprietario, "Extrato do cliente", Dialog.ModalityType.APPLICATION_MODAL);
        if (cliente == null || cliente.getCodigo() == null) {
            throw new IllegalArgumentException("Selecione um cliente salvo para emitir o extrato.");
        }

        List<OperacaoCarteira> operacoes = OperacaoCarteiraRepository.getInstance()
                .selectMany("carteira", String.valueOf(cliente.getCarteira().getCodigo()));
        List<Viagem> viagensFinalizadas = new ArrayList<>();
        for (Viagem viagem : ViagemRepository.getInstance()
                .selectMany("viajante", String.valueOf(cliente.getCodigo()))) {
            if (viagem.getDataHoraFinal() != null) {
                viagensFinalizadas.add(viagem);
            }
        }
        operacoes.sort(Comparator.comparing(OperacaoCarteira::getDataOperacao).reversed());
        viagensFinalizadas.sort(Comparator.comparing(Viagem::getDataHoraFinal).reversed());

        montarInterface(cliente, operacoes, viagensFinalizadas);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setMinimumSize(new Dimension(760, 480));
        setSize(1000, 620);
        setLocationRelativeTo(proprietario);
    }

    private void montarInterface(Cliente cliente, List<OperacaoCarteira> operacoes, List<Viagem> viagens) {
        JPanel conteudo = new JPanel(new BorderLayout(0, 12));
        conteudo.setBorder(BorderFactory.createEmptyBorder(18, 20, 16, 20));
        conteudo.setBackground(Paleta.BRANCO);

        JPanel cabecalho = new JPanel(new GridLayout(2, 1, 0, 4));
        cabecalho.setOpaque(false);
        JLabel titulo = new JLabel("Extrato de " + cliente.getNome());
        titulo.setFont(SystemFont.FONTE_CABECALHO_FORMULARIO);
        titulo.setForeground(Paleta.CINZA_ESCURO);
        JLabel saldo = new JLabel("Saldo atual: " + formatoMoeda.format(cliente.getCarteira().getSaldo()));
        saldo.setFont(SystemFont.FONTE_TEXTO_GRID);
        saldo.setForeground(Paleta.CINZA_ESCURO);
        cabecalho.add(titulo);
        cabecalho.add(saldo);
        conteudo.add(cabecalho, BorderLayout.NORTH);

        JTabbedPane abas = new JTabbedPane();
        abas.addTab("Movimentações da carteira", criarTabela(
                new String[] { "Data", "Operação", "Valor" },
                criarLinhasOperacoes(operacoes)));
        abas.addTab("Viagens finalizadas", criarPainelViagens(viagens));
        conteudo.add(abas, BorderLayout.CENTER);

        FormButton botaoFechar = new FormButton("Fechar");
        botaoFechar.addActionListener(evento -> dispose());
        JPanel painelFechar = new JPanel();
        painelFechar.setOpaque(false);
        painelFechar.add(botaoFechar);
        conteudo.add(painelFechar, BorderLayout.SOUTH);

        setContentPane(conteudo);
    }

    private JPanel criarPainelViagens(List<Viagem> viagens) {
        String[] colunas = { "Código", "Veículo", "Origem", "Início", "Término", "Duração", "Valor total" };
        Object[][] linhas = new Object[viagens.size()][colunas.length];
        double valorTotalViagens = 0;

        for (int indice = 0; indice < viagens.size(); indice++) {
            Viagem viagem = viagens.get(indice);
            double valorViagem = viagem.calcularValorViagem();
            valorTotalViagens += valorViagem;
            linhas[indice] = new Object[] {
                    viagem.getCodigo(),
                    viagem.getVeiculo().getModelo(),
                    viagem.getEstacaoOrigem().getNome(),
                    viagem.getDataHoraInicio().format(FORMATO_DATA),
                    viagem.getDataHoraFinal().format(FORMATO_DATA),
                    viagem.calcularMinutosViagem() + " min",
                    formatoMoeda.format(valorViagem)
            };
        }

        JPanel painel = new JPanel(new BorderLayout(0, 8));
        painel.setOpaque(false);
        painel.add(criarTabela(colunas, linhas), BorderLayout.CENTER);

        JLabel total = new JLabel("Total das viagens finalizadas: " + formatoMoeda.format(valorTotalViagens));
        total.setFont(SystemFont.FONTE_COMANDO_FORMULARIO);
        total.setForeground(Paleta.CINZA_ESCURO);
        total.setHorizontalAlignment(SwingConstants.RIGHT);
        painel.add(total, BorderLayout.SOUTH);
        return painel;
    }

    private Object[][] criarLinhasOperacoes(List<OperacaoCarteira> operacoes) {
        Object[][] linhas = new Object[operacoes.size()][3];
        for (int indice = 0; indice < operacoes.size(); indice++) {
            OperacaoCarteira operacao = operacoes.get(indice);
            linhas[indice] = new Object[] {
                    operacao.getDataOperacao().format(FORMATO_DATA),
                    obterDescricao(operacao.getTipoOperacao()),
                    formatoMoeda.format(operacao.getValorOperacao())
            };
        }
        return linhas;
    }

    private JScrollPane criarTabela(String[] colunas, Object[][] linhas) {
        DefaultTableModel modelo = new DefaultTableModel(linhas, colunas) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        JTable tabela = new JTable(modelo);
        tabela.setFillsViewportHeight(true);
        tabela.setRowHeight(30);
        tabela.setFont(SystemFont.FONTE_TEXTO_GRID);
        tabela.setForeground(Paleta.CINZA_ESCURO);
        tabela.setBackground(Paleta.CINZA_CLARO);
        tabela.setSelectionBackground(Paleta.AZUL);
        tabela.setSelectionForeground(Paleta.CINZA_ESCURO);
        tabela.setGridColor(Paleta.BRANCO);
        tabela.setShowGrid(false);

        JTableHeader cabecalho = tabela.getTableHeader();
        cabecalho.setFont(SystemFont.FONTE_TITULO_CAMPO_FORMULARIO);
        cabecalho.setForeground(Paleta.BRANCO);
        cabecalho.setBackground(Paleta.CINZA_ESCURO);
        cabecalho.setPreferredSize(new Dimension(0, 36));
        cabecalho.setReorderingAllowed(false);

        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(BorderFactory.createEmptyBorder());
        rolagem.getViewport().setBackground(Paleta.BRANCO);
        return rolagem;
    }

    private String obterDescricao(TipoOperacaoCarteira tipoOperacao) {
        switch (tipoOperacao) {
            case CREDITO:
                return "Crédito";
            case DEBITO:
                return "Débito";
            default:
                throw new IllegalStateException("Tipo de operação de carteira desconhecido: " + tipoOperacao);
        }
    }
}
