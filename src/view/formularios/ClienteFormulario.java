package view.formularios;

import java.io.IOException;

import auxiliares.TipoPlano;
import model.Cliente;
import model.Plano;
import model.Usuario;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;
import repository.repositories.PlanoRepository;
import repository.repositories.UsuarioRepository;
import view.framework.components.form.FormComboBox;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;

public class ClienteFormulario extends Formulario<Usuario> {
    public static void main(String[] args) {
        abrirJanela("GiroBlu - Cliente", ClienteFormulario::new);
    }

    private final FormNumberField numCodigo = new FormNumberField("Código", true);
    private final FormTextField txtNome = new FormTextField("Nome");
    private final FormTextField txtEmail = new FormTextField("Email");
    private final FormTextField txtCpf = new FormTextField("CPF");
    private final FormTextField numSaldoCarteira = new FormNumberField("Saldo carteira", false);
    private final FormComboBox<TipoPlano> cmbTipoPlano = new FormComboBox<>("Plano");
    private final FormNumberField numMensalidadePlano = new FormNumberField("Mensalidade do plano", false);
    private final FormTextField txtInstituicao = new FormTextField("Instituição");
    private final FormNumberField numMatricula = new FormNumberField("Matrícula", true);

    public ClienteFormulario() throws IOException {
        super("Cliente", UsuarioRepository.getInstance());

        configurarComboBoxTipoPlano();
        configurarCampos();
        atualizarCamposEspecificosTipoPlano();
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
        numSaldoCarteira.setConteudo(String.valueOf(cliente.getCarteira().getSaldo()));
        cmbTipoPlano.setOpcaoSelecionada(obterTipoPlano(cliente.getPlano()));

        if (cliente.getPlano() instanceof PlanoUniversitario planoUniversitario) {
            txtInstituicao.setConteudo(planoUniversitario.getInstituicao());
            numMatricula.setConteudo(String.valueOf(planoUniversitario.getMatricula()));
        }
        numMensalidadePlano.setConteudo(String.valueOf(cliente.getPlano().calcularMensalidade()));
        atualizarCamposEspecificosTipoPlano();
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
        adicionarCampoSomenteLeitura(numSaldoCarteira);
        adicionarCampo(cmbTipoPlano);
        adicionarCampoSomenteLeitura(numMensalidadePlano);
        adicionarCampo(txtInstituicao);
        adicionarCampo(numMatricula);
    }
    
    @Override
    public void limparCampos() {
        super.limparCampos();
        atualizarCamposEspecificosTipoPlano();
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
