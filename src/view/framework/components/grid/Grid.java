package view.framework.components.grid;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

import contracts.Salvavel;
import repository.Repository;
import view.framework.components.form.FormButton;
import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public abstract class Grid<T extends Salvavel> extends JPanel {

    private static final int ITENS_POR_PAGINA = 10;

    protected final Repository<T> repository;
    protected final JTable tabela;

    private final DefaultTableModel modelo;
    private final List<T> entidades = new ArrayList<>();
    private final List<Object[]> linhas = new ArrayList<>();
    private final JLabel indicadorPagina = new JLabel();
    private final FormButton botaoPaginaAnterior = new FormButton("Anterior");
    private final FormButton botaoProximaPagina = new FormButton("Próxima");

    private int paginaAtual;

    protected Grid(String cabecalho, Repository<T> repository, String... colunas) {
        if (cabecalho == null || cabecalho.isBlank()) {
            throw new IllegalArgumentException("O cabeçalho da grid é obrigatório.");
        }
        if (repository == null) {
            throw new IllegalArgumentException("O repositório da grid é obrigatório.");
        }
        if (colunas == null || colunas.length == 0
                || Arrays.stream(colunas).anyMatch(coluna -> coluna == null || coluna.isBlank())) {
            throw new IllegalArgumentException("Informe ao menos uma coluna válida para a grid.");
        }

        this.repository = repository;
        this.modelo = new DefaultTableModel(new Object[0][colunas.length], colunas) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };
        this.tabela = new JTable(modelo);

        setLayout(new BorderLayout(0, 8));
        setBorder(BorderFactory.createEmptyBorder(4, 5, 5, 5));
        setBackground(Paleta.BRANCO);

        JLabel titulo = new JLabel(cabecalho);
        titulo.setFont(SystemFont.FONTE_CABECALHO_GRID);
        titulo.setForeground(Paleta.CINZA_ESCURO);

        JPanel painelCabecalho = new JPanel(new BorderLayout());
        painelCabecalho.setOpaque(false);
        painelCabecalho.add(titulo, BorderLayout.WEST);
        add(painelCabecalho, BorderLayout.NORTH);

        configurarTabela();
        JScrollPane rolagem = new JScrollPane(tabela);
        rolagem.setBorder(BorderFactory.createEmptyBorder());
        rolagem.getViewport().setBackground(Paleta.BRANCO);
        add(rolagem, BorderLayout.CENTER);

        configurarPaginacao();
    }

    protected abstract Object[] obterValores(T entidade);

    protected List<T> filtrarEntidades(List<T> registros) {
        return registros;
    }

    public final void atualizar() throws IOException {
        List<T> registros = filtrarEntidades(repository.selectAll());
        if (registros == null) {
            throw new IllegalStateException("O filtro da grid não pode retornar uma lista nula.");
        }
        List<Object[]> novasLinhas = new ArrayList<>(registros.size());

        for (T entidade : registros) {
            Object[] valores = obterValores(entidade);
            if (valores == null || valores.length != modelo.getColumnCount()) {
                throw new IllegalStateException(
                        "A quantidade de valores deve corresponder às colunas configuradas na grid.");
            }
            novasLinhas.add(valores);
        }

        entidades.clear();
        entidades.addAll(registros);
        linhas.clear();
        linhas.addAll(novasLinhas);
        paginaAtual = Math.min(paginaAtual, obterQuantidadePaginas() - 1);
        exibirPaginaAtual();
    }

    public final T getEntidadeSelecionada() {
        int linhaSelecionada = tabela.getSelectedRow();
        if (linhaSelecionada < 0) {
            return null;
        }
        int linhaModelo = tabela.convertRowIndexToModel(linhaSelecionada);
        int indiceEntidade = paginaAtual * ITENS_POR_PAGINA + linhaModelo;
        return entidades.get(indiceEntidade);
    }

    public final JTable getTabela() {
        return tabela;
    }

    private void configurarTabela() {
        tabela.setFillsViewportHeight(true);
        tabela.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabela.setRowHeight(32);
        tabela.setFont(SystemFont.FONTE_TEXTO_GRID);
        tabela.setForeground(Paleta.CINZA_ESCURO);
        tabela.setBackground(Paleta.CINZA_CLARO);
        tabela.setSelectionBackground(Paleta.AZUL);
        tabela.setSelectionForeground(Paleta.CINZA_ESCURO);
        tabela.setGridColor(Paleta.CINZA_CLARO);
        tabela.setShowGrid(false);

        DefaultTableCellRenderer renderizadorCabecalho = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable tabela, Object valor, boolean selecionado, boolean foco, int linha, int coluna) {
                JLabel rotulo = (JLabel) super.getTableCellRendererComponent(
                        tabela, valor, selecionado, foco, linha, coluna);
                rotulo.setText(formatarTituloColuna(valor));
                rotulo.setHorizontalAlignment(JLabel.CENTER);
                rotulo.setForeground(Paleta.BRANCO);
                rotulo.setBackground(Paleta.CINZA_ESCURO);
                rotulo.setFont(SystemFont.FONTE_TITULO_CAMPO_FORMULARIO);
                rotulo.setOpaque(true);
                return rotulo;
            }
        };
        tabela.getTableHeader().setDefaultRenderer(renderizadorCabecalho);
        tabela.getTableHeader().setPreferredSize(new Dimension(0, 40));
        tabela.getTableHeader().setReorderingAllowed(false);
    }

    private void configurarPaginacao() {
        JPanel painelPaginacao = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        painelPaginacao.setOpaque(false);
        painelPaginacao.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));

        indicadorPagina.setFont(SystemFont.FONTE_COMANDO_FORMULARIO);
        indicadorPagina.setForeground(Paleta.CINZA_ESCURO);

        botaoPaginaAnterior.addActionListener(evento -> mudarPagina(paginaAtual - 1));
        botaoProximaPagina.addActionListener(evento -> mudarPagina(paginaAtual + 1));

        painelPaginacao.add(botaoPaginaAnterior);
        painelPaginacao.add(indicadorPagina);
        painelPaginacao.add(botaoProximaPagina);
        add(painelPaginacao, BorderLayout.SOUTH);

        exibirPaginaAtual();
    }

    private void mudarPagina(int novaPagina) {
        if (novaPagina < 0 || novaPagina >= obterQuantidadePaginas() || novaPagina == paginaAtual) {
            return;
        }
        paginaAtual = novaPagina;
        exibirPaginaAtual();
    }

    private void exibirPaginaAtual() {
        modelo.setRowCount(0);
        int primeiroIndice = paginaAtual * ITENS_POR_PAGINA;
        int ultimoIndice = Math.min(primeiroIndice + ITENS_POR_PAGINA, linhas.size());
        for (int indice = primeiroIndice; indice < ultimoIndice; indice++) {
            modelo.addRow(linhas.get(indice));
        }

        int quantidadePaginas = obterQuantidadePaginas();
        indicadorPagina.setText("Página " + (paginaAtual + 1) + " de " + quantidadePaginas);
        botaoPaginaAnterior.setEnabled(paginaAtual > 0);
        botaoProximaPagina.setEnabled(paginaAtual < quantidadePaginas - 1);
    }

    private int obterQuantidadePaginas() {
        return Math.max(1, (linhas.size() + ITENS_POR_PAGINA - 1) / ITENS_POR_PAGINA);
    }

    private String formatarTituloColuna(Object valor) {
        String titulo = String.valueOf(valor);
        String[] palavras = titulo.trim().split("\\s+");
        if (palavras.length < 2) {
            return titulo;
        }

        int quebraEscolhida = 1;
        int menorDiferenca = Integer.MAX_VALUE;
        for (int quebra = 1; quebra < palavras.length; quebra++) {
            String primeiraLinha = String.join(" ", Arrays.copyOfRange(palavras, 0, quebra));
            String segundaLinha = String.join(" ", Arrays.copyOfRange(palavras, quebra, palavras.length));
            int diferenca = Math.abs(primeiraLinha.length() - segundaLinha.length());
            if (diferenca < menorDiferenca) {
                menorDiferenca = diferenca;
                quebraEscolhida = quebra;
            }
        }

        String primeiraLinha = String.join(" ", Arrays.copyOfRange(palavras, 0, quebraEscolhida));
        String segundaLinha = String.join(" ", Arrays.copyOfRange(palavras, quebraEscolhida, palavras.length));
        return "<html><center>" + escaparHtml(primeiraLinha) + "<br>" + escaparHtml(segundaLinha)
                + "</center></html>";
    }

    private String escaparHtml(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
