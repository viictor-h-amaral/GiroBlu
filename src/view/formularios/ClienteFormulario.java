package view.formularios;

import java.io.IOException;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import auxiliares.TipoPlano;
import exceptions.ValorRecargaInvalidoException;
import model.Cliente;
import model.Plano;
import model.Usuario;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;
import repository.repositories.PlanoRepository;
import repository.repositories.UsuarioRepository;
import service.CarteiraService;
import view.framework.components.form.FormButton;
import view.framework.components.form.FormComboBox;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;
import view.frames.ExtratoClienteDialog;

public class ClienteFormulario extends Formulario<Usuario> {
    public static void main(String[] args) {
        abrirJanela("GiroBlu - Cliente", ClienteFormulario::new);
    }

    private final FormNumberField numCodigo = new FormNumberField("Código", true);
    private final FormTextField txtNome = new FormTextField("Nome");
    private final FormTextField txtEmail = new FormTextField("Email");
    private final FormTextField txtCpf = new FormTextField("CPF");
    private final FormTextField txtSituacaoViagem = new FormTextField("Situação da viagem");
    private final FormTextField numSaldoCarteira = new FormNumberField("Saldo carteira", false);
    private final FormComboBox<TipoPlano> cmbTipoPlano = new FormComboBox<>("Plano");
    private final FormNumberField numMensalidadePlano = new FormNumberField("Mensalidade do plano", false);
    private final FormTextField txtInstituicao = new FormTextField("Instituição");
    private final FormNumberField numMatricula = new FormNumberField("Matrícula", true);
    private final FormButton botaoRecarregarCarteira = new FormButton("Recarregar carteira");
    private final FormButton botaoEmitirExtrato = new FormButton("Emitir extrato");

    public ClienteFormulario() throws IOException {
        super("Cliente", UsuarioRepository.getInstance());

        configurarComboBoxTipoPlano();
        configurarCampos();
        configurarComandoRecarga();
        atualizarCamposEspecificosTipoPlano();
        atualizarSituacaoViagem(null);
    }

    @Override
    protected Usuario criarEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String email = txtEmail.getConteudo();
        String cpf = txtCpf.getConteudo();
        TipoPlano tipoPlano = cmbTipoPlano.getOpcaoSelecionada();
        Plano plano = criarPlano(tipoPlano);
        return Cliente.criarCliente(nome, email, plano, cpf);
    }

    @Override
    protected void aplicarCamposNaEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String email = txtEmail.getConteudo();
        String cpf = txtCpf.getConteudo();

        if (!(this.entidade instanceof Cliente cliente)) {
            throw new IllegalStateException("Entidade deve ser um cliente.");
        }

        cliente.setNome(nome);
        cliente.setEmail(email);
        cliente.setCpf(cpf);

        TipoPlano tipoPlano = cmbTipoPlano.getOpcaoSelecionada();
        if (!(obterTipoPlano(cliente.getPlano()).equals(tipoPlano))) {
            Plano plano = criarPlano(tipoPlano);
            cliente.atualizarPlano(plano);
        }

        this.entidade = cliente;
    }

    @Override
    protected void preencherCampos(Usuario entidade) {
        if (!(this.entidade instanceof Cliente cliente)) {
            throw new IllegalStateException("Entidade deve ser um cliente.");
        }

        numCodigo.setConteudo(String.valueOf(cliente.getCodigo()));
        txtNome.setConteudo(cliente.getNome());
        txtEmail.setConteudo(cliente.getEmail());
        txtCpf.setConteudo(cliente.getCpf());
        atualizarSituacaoViagem(cliente);
        numSaldoCarteira.setConteudo(String.valueOf(cliente.getCarteira().getSaldo()));
        cmbTipoPlano.setOpcaoSelecionada(obterTipoPlano(cliente.getPlano()));

        if (cliente.getPlano() instanceof PlanoUniversitario planoUniversitario) {
            txtInstituicao.setConteudo(planoUniversitario.getInstituicao());
            numMatricula.setConteudo(String.valueOf(planoUniversitario.getMatricula()));
        }
        numMensalidadePlano.setConteudo(String.valueOf(cliente.getPlano().calcularMensalidade()));
        atualizarCamposEspecificosTipoPlano();
    }

    @Override
    public void carregarEntidade(Usuario entidade) {
        super.carregarEntidade(entidade);
        botaoRecarregarCarteira.setEnabled(entidade instanceof Cliente);
        botaoEmitirExtrato.setEnabled(entidade instanceof Cliente);
    }
    
    private Plano criarPlano(TipoPlano tipoPlano) throws IOException {
        if (tipoPlano == null) {
            throw new IllegalStateException("Selecione o tipo do plano do cliente.");
        }

        Plano plano;

        switch (tipoPlano) {
            case TipoPlano.PLANO_AVULSO:
                plano = PlanoAvulso.criarPlanoAvulso();
                break;
            case TipoPlano.PLANO_UNIVERSITARIO:
                String instituicao = txtInstituicao.getConteudo();
                int matricula = (int) numMatricula.getValor();
                plano = PlanoUniversitario.criarPlanoUniversitario(instituicao, matricula);
                break;
            case TipoPlano.PLANO_MENSAL:
                plano = PlanoMensal.criarPlanoMensal();
                break;
            default:
                throw new IllegalStateException("Tipo de plano inválido.");
        }

        PlanoRepository.getInstance().insert(plano);
        return plano;
    }

    private void configurarComboBoxTipoPlano() {
        for (TipoPlano tipo : TipoPlano.values()) {
            cmbTipoPlano.adicionarOpcao(tipo);
        }
        cmbTipoPlano.addActionListener(x -> atualizarCamposEspecificosTipoPlano());
    }

    private void configurarCampos() {
        adicionarCampoSomenteLeitura(numCodigo);
        adicionarCampo(txtNome);
        adicionarCampo(txtEmail);
        adicionarCampo(txtCpf);
        adicionarCampoSomenteLeitura(txtSituacaoViagem);
        adicionarCampoSomenteLeitura(numSaldoCarteira);
        adicionarCampo(cmbTipoPlano);
        adicionarCampoSomenteLeitura(numMensalidadePlano);
        adicionarCampo(txtInstituicao);
        adicionarCampo(numMatricula);
    }

    private void configurarComandoRecarga() {
        botaoRecarregarCarteira.setEnabled(false);
        botaoRecarregarCarteira.addActionListener(evento -> recarregarCarteira());
        adicionarComando(botaoRecarregarCarteira);

        botaoEmitirExtrato.setEnabled(false);
        botaoEmitirExtrato.addActionListener(evento -> emitirExtrato());
        adicionarComando(botaoEmitirExtrato);
    }

    private void emitirExtrato() {
        if (!(entidade instanceof Cliente cliente)) {
            return;
        }

        try {
            new ExtratoClienteDialog(SwingUtilities.getWindowAncestor(this), cliente).setVisible(true);
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(),
                    "Não foi possível emitir o extrato", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void recarregarCarteira() {
        if (!(entidade instanceof Cliente cliente)) {
            return;
        }

        FormNumberField campoValor = new FormNumberField("Valor da recarga", false);
        int opcao = JOptionPane.showConfirmDialog(
                this,
                campoValor,
                "Recarga da carteira",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);
        if (opcao != JOptionPane.OK_OPTION) {
            return;
        }

        try {
            new CarteiraService().realizarRecarga(cliente.getCarteira(), campoValor.getValor());
            carregarEntidade(cliente);
            notificarAlteracao();
            JOptionPane.showMessageDialog(this, "Recarga realizada com sucesso.",
                    "Carteira recarregada", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException | ValorRecargaInvalidoException | IllegalStateException
                | IllegalArgumentException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(),
                    "Não foi possível realizar a recarga", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    @Override
    public void limparCampos() {
        super.limparCampos();
        atualizarCamposEspecificosTipoPlano();
        atualizarSituacaoViagem(null);
        botaoRecarregarCarteira.setEnabled(false);
        botaoEmitirExtrato.setEnabled(false);
    }

    private void atualizarSituacaoViagem(Cliente cliente) {
        if (cliente == null) {
            txtSituacaoViagem.setConteudo("Nenhum cliente selecionado");
            return;
        }
        txtSituacaoViagem.setConteudo(cliente.isEmViagem() ? "Em viagem" : "Disponível");
    }

    private void atualizarCamposEspecificosTipoPlano() {
        var tipoPlano = cmbTipoPlano.getOpcaoSelecionada();
        boolean tipoPlanoUniversitario = tipoPlano == TipoPlano.PLANO_UNIVERSITARIO;

        txtInstituicao.setVisible(tipoPlanoUniversitario);
        numMatricula.setVisible(tipoPlanoUniversitario);

        boolean entidadeNotNull = this.entidade != null;
        txtInstituicao.setConteudo(tipoPlanoUniversitario && entidadeNotNull ?
            ((PlanoUniversitario)((Cliente) entidade).getPlano()).getInstituicao()
            : ""
        );
        numMatricula.setConteudo(tipoPlanoUniversitario && entidadeNotNull ?
            String.valueOf(((PlanoUniversitario)((Cliente) entidade).getPlano()).getMatricula())
            : ""
        );

        numMensalidadePlano.setConteudo(tipoPlano != null ?
            String.valueOf(tipoPlano.getValorMensal())
            : ""
        );
    }
    
    private TipoPlano obterTipoPlano(Plano plano) {
        if (plano instanceof PlanoAvulso) {
            return TipoPlano.PLANO_AVULSO;
        } 
        else if (plano instanceof PlanoUniversitario) {
            return TipoPlano.PLANO_UNIVERSITARIO;
        } 
        else if (plano instanceof PlanoMensal) {
            return TipoPlano.PLANO_MENSAL;
        }
        throw new IllegalArgumentException("Tipo de plano inválido.");
    }
}
