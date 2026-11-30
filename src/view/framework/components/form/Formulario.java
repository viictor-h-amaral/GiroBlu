package view.framework.components.form;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import contracts.Salvavel;
import repository.Repository;
import view.framework.auxiliares.EstadoFormulario;
import view.framework.system.Paleta;
import view.framework.system.SystemFont;

public abstract class Formulario<T extends Salvavel> extends JPanel {

    protected Repository<T> repository;

    private final JPanel painelCampos;
    private final JPanel painelComandos;
    private final List<FormTextField> campos = new ArrayList<>();
    private final Set<FormTextField> camposSomenteLeitura = new HashSet<>();
    private final List<FormComboBox<?>> seletores = new ArrayList<>();
    private final List<FormButton> comandos = new ArrayList<>();
    private final List<Runnable> listenersAlteracao = new ArrayList<>();

    protected T entidade;
    private EstadoFormulario estadoFormulario;

    public Formulario(String cabecalho, Repository<T> repository) {
        this(cabecalho, repository, true);
    }

    protected Formulario(String cabecalho, Repository<T> repository, boolean incluirComandosPadrao) {

        this.repository = repository;

        setLayout(new BorderLayout(0, 16));
        setBorder(BorderFactory.createEmptyBorder(16, 20, 20, 20));
        setBackground(Paleta.BRANCO);

        JLabel lbl_titulo = new JLabel(cabecalho);
        lbl_titulo.setFont(SystemFont.FONTE_CABECALHO_FORMULARIO);
        lbl_titulo.setForeground(Paleta.CINZA_ESCURO);

        painelComandos = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        painelComandos.setOpaque(false);

        JPanel cabecalhoPanel = new JPanel(new BorderLayout());
        cabecalhoPanel.setOpaque(false);
        cabecalhoPanel.add(lbl_titulo, BorderLayout.WEST);
        cabecalhoPanel.add(painelComandos, BorderLayout.EAST);
        add(cabecalhoPanel, BorderLayout.NORTH);

        painelCampos = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 12));
        painelCampos.setOpaque(false);
        add(painelCampos, BorderLayout.CENTER);

        if (incluirComandosPadrao) {
            criarComandosPadrao();
        }
    }

    //#region [ENTIDADE]

    protected abstract T criarEntidade() throws Exception;

    protected abstract void aplicarCamposNaEntidade() throws Exception;

    protected abstract void preencherCampos(T entidade);

    protected void inserir(T entidade) throws Exception {
        repository.insert(entidade);
    }

    protected void atualizar(T entidade) throws Exception {
        repository.update(entidade);
    }

    protected void deletar(T entidade) throws Exception {
        repository.delete(entidade.getCodigo());
    }

    public void adicionarListenerAlteracao(Runnable listener) {
        if (listener == null || listenersAlteracao.contains(listener)) {
            throw new IllegalArgumentException("Listener de alteração não pode ser nulo ou repetido.");
        }
        listenersAlteracao.add(listener);
    }

    protected void limparCampos() {
        for (FormTextField campo : campos) {
            campo.setConteudo("");
        }
        for (FormComboBox<?> seletor : seletores) {
            seletor.setOpcaoSelecionada(null);
        }
    }

    public void carregarEntidade(T entidade) {
        if (entidade != null && entidade.getCodigo() == null) {
            throw new IllegalArgumentException(
                    "Entidade deve ser nula (para criação de novo registro) ou já existir no banco de dados (para atualização de registro)");
        }

        this.entidade = entidade;
        if (entidade == null) {
            limparCampos();
        } else {
            preencherCampos(entidade);
        }
    }

    protected void limparFormulario() {
        carregarEntidade(null);
    }

    protected void salvarEntidade() {
        try {
            if (entidade == null) {
                T novaEntidade = criarEntidade();
                inserir(novaEntidade);
                carregarEntidade(novaEntidade);
            } else {
                aplicarCamposNaEntidade();
                atualizar(entidade);
            }
        } catch (Exception e) {
            mostrarErro("Erro ao salvar o registro.", e);
            return;
        }
        notificarAlteracao();
    }

    protected void deletarEntidade() {
        try {
            if (entidade == null || entidade.getCodigo() == null) {
                throw new IllegalStateException(
                        "Não é possível deletar a entidade, pois esta não está salva no banco de dados.");
            }
            deletar(entidade);
            limparFormulario();
        } catch (Exception e) {
            mostrarErro("Erro ao apagar o registro.", e);
            return;
        }
        notificarAlteracao();
    }

    //#endregion [ENTIDADE]

    //#region [COMANDOS DEFAULT]

    private void criarComandosPadrao() {
        FormButton comandoSalvar = new FormButton("Salvar");
        comandoSalvar.addActionListener(x -> salvarEntidade());
        adicionarComando(comandoSalvar);

        FormButton comandoNovo = new FormButton("+Novo");
        comandoNovo.addActionListener(x -> limparFormulario());
        adicionarComando(comandoNovo);

        FormButton comandoDeletar = new FormButton("Apagar");
        comandoDeletar.setBackground(Paleta.ROSA);
        comandoDeletar.addActionListener(x -> deletarEntidade());
        adicionarComando(comandoDeletar);
    }

    //#endregion [COMANDOS DEFAULT]

    //#region [ESTADO]

    public boolean isVisualizacao() {
        return this.estadoFormulario.equals(EstadoFormulario.VISUALIZACAO);
    }

    public boolean isEditavel() {
        return this.estadoFormulario.equals(EstadoFormulario.EM_EDICAO);
    }

    public void setVisualizaoApenas() {
        this.estadoFormulario = EstadoFormulario.VISUALIZACAO;
        for (FormTextField campo : campos) {
            campo.setEditavel(false);
        }
        for (FormComboBox<?> seletor : seletores) {
            seletor.setEditavel(false);
        }
    }

    public void setEditavel() {
        this.estadoFormulario = EstadoFormulario.EM_EDICAO;
        for (FormTextField campo : campos) {
            boolean podeSerEditado = !camposSomenteLeitura.contains(campo);
            campo.setEditavel(podeSerEditado);
        }
        for (FormComboBox<?> seletor : seletores) {
            seletor.setEditavel(true);
        }
    }

    //#endregion [ESTADO]

    //#region [MONTAGEM]

    //protected void atualizarEdicaoSeletores() { }

    protected List<FormTextField> getCampos() {
        return this.campos;
    }

    protected void adicionarCampo(FormTextField campo) {
        if (campo == null || campos.contains(campo)) {
            throw new IllegalArgumentException("Campo não pode ser nulo e não pode já existir no formulário!");
        }
        campos.add(campo);
        painelCampos.add(campo);
    }

    protected void adicionarCampoSomenteLeitura(FormTextField campo) {
        adicionarCampo(campo);
        camposSomenteLeitura.add(campo);
        campo.setEditavel(false);
    }

    protected void adicionarCampos(FormTextField... camposAdicionar) {
        for (FormTextField campo : camposAdicionar) {
            adicionarCampo(campo);
        }
    }

    protected void adicionarCampo(FormComboBox<?> seletor) {
        if (seletor == null || seletores.contains(seletor)) {
            throw new IllegalArgumentException("Seletor não pode ser nulo e não pode já existir no formulário!");
        }
        seletores.add(seletor);
        painelCampos.add(seletor);
    }

    protected void adicionarComando(FormButton comando) {
        if (comando == null || comandos.contains(comando)) {
            throw new IllegalArgumentException("comandos não pode ser nulo e não pode já existir no formulário!");
        }
        comandos.add(comando);
        painelComandos.add(comando);
    }

    public static void abrirJanela(String titulo, Callable<? extends Formulario<?>> criador) {
        SwingUtilities.invokeLater(() -> {
            try {
                JFrame frame = new JFrame(titulo);
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setContentPane(criador.call());
                frame.pack();
                frame.setLocationRelativeTo(null);
                frame.setVisible(true);
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Erro ao abrir formulário",
                        JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    protected void mostrarErro(String titulo, Exception e) {
        JOptionPane.showMessageDialog(this, e.getMessage(), titulo, JOptionPane.ERROR_MESSAGE);
    }

    protected final void notificarAlteracao() {
        for (Runnable listener : listenersAlteracao) {
            listener.run();
        }
    }

    //#endregion [MONTAGEM]
}