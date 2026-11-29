package view.formularios;

import java.io.IOException;

import model.Administrador;
import model.Usuario;
import repository.repositories.UsuarioRepository;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;

public class AdministradorFormulario extends Formulario<Usuario> {

    public static void main(String[] args) {
        abrirJanela("GiroBlu - Administrador", AdministradorFormulario::new);
    }

    private final FormNumberField numCodigo = new FormNumberField("Código", true);
    private final FormTextField txtNome = new FormTextField("Nome");
    private final FormTextField txtEmail = new FormTextField("Email");
    private final FormNumberField numCodigoAcesso = new FormNumberField("Código de acesso", true);

    public AdministradorFormulario() throws IOException {
        super("Administrador", UsuarioRepository.getInstance());

        configurarCampos();
    }

    @Override
    protected Usuario criarEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String email = txtEmail.getConteudo();
        int codigoAcesso = (int) numCodigoAcesso.getValor();

        return Administrador.criarAdministrador(nome, email, codigoAcesso);
    }

    @Override
    protected void aplicarCamposNaEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String email = txtEmail.getConteudo();
        int codigoAcesso = (int) numCodigoAcesso.getValor();

        if (!(this.entidade instanceof Administrador adm)) {
            throw new IllegalStateException("Entidade deve ser um administrador.");
        }

        adm.setNome(nome);
        adm.setEmail(email);
        adm.setCodigoAcesso(codigoAcesso);

        this.entidade = adm;
    }

    @Override
    protected void preencherCampos(Usuario entidade) {
        if (!(this.entidade instanceof Administrador adm)) {
            throw new IllegalStateException("Entidade deve ser um administrador.");
        }

        numCodigo.setConteudo(String.valueOf(adm.getCodigo()));
        txtNome.setConteudo(adm.getNome());
        txtEmail.setConteudo(adm.getEmail());
        numCodigoAcesso.setConteudo(String.valueOf(adm.getCodigoAcesso()));
    }
    
    private void configurarCampos() {
        adicionarCampoSomenteLeitura(numCodigo);
        adicionarCampo(txtNome);
        adicionarCampo(txtEmail);
        adicionarCampo(numCodigoAcesso);
    }
}
