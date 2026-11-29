package view.formularios;

import java.io.IOException;

import model.Estacao;
import repository.repositories.EstacaoRepository;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;

public class EstacaoFormulario extends Formulario<Estacao> {

    public static void main(String[] args) {
        abrirJanela("GiroBlu - Estação", EstacaoFormulario::new);
    }

    private final FormNumberField numCodigo = new FormNumberField("Código", true);
    private final FormTextField txtNome = new FormTextField("Nome");
    private final FormNumberField numLimiteVagas = new FormNumberField("LimiteVagas", true);
    private final FormNumberField numQuantidadeVeiculos = new FormNumberField("Quantidade veículos", true);
    private final FormTextField txtEstado = new FormTextField("Estado");
    private final FormTextField txtCidade = new FormTextField("Cidade");
    private final FormTextField txtLogradouro = new FormTextField("Logradouro");
    private final FormNumberField numNumero = new FormNumberField("Número", true);

    public EstacaoFormulario() throws IOException {
        super("ESTAÇÃO", EstacaoRepository.getInstance());

        adicionarCampoSomenteLeitura(numCodigo);
        adicionarCampo(txtNome);
        adicionarCampo(numLimiteVagas);
        adicionarCampoSomenteLeitura(numQuantidadeVeiculos);
        adicionarCampo(txtEstado);
        adicionarCampo(txtCidade);
        adicionarCampo(txtLogradouro);
        adicionarCampo(numNumero);
    }

    @Override
    protected Estacao criarEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String estado = txtEstado.getConteudo();
        String cidade = txtCidade.getConteudo();
        String logradouro = txtLogradouro.getConteudo();
        int numero = (int) numNumero.getValor();
        int limiteVagas = (int) numLimiteVagas.getValor();

        return Estacao.criarEstacao(nome, limiteVagas, estado, cidade, logradouro, numero);
    }

    @Override
    protected void aplicarCamposNaEntidade() throws Exception {
        String nome = txtNome.getConteudo();
        String estado = txtEstado.getConteudo();
        String cidade = txtCidade.getConteudo();
        String logradouro = txtLogradouro.getConteudo();
        int numero = (int) numNumero.getValor();
        int limiteVagas = (int) numLimiteVagas.getValor();

        entidade.setNome(nome);
        entidade.setEstado(estado);
        entidade.setCidade(cidade);
        entidade.setLogradouro(logradouro);
        entidade.setNumero(numero);
        entidade.setLimiteVagas(limiteVagas);
    }

    @Override
    protected void preencherCampos(Estacao entidade) {
        numCodigo.setConteudo(String.valueOf(entidade.getCodigo()));
        txtNome.setConteudo(entidade.getNome());
        txtEstado.setConteudo(entidade.getEstado());
        txtCidade.setConteudo(entidade.getCidade());
        txtLogradouro.setConteudo(entidade.getLogradouro());
        numNumero.setConteudo(String.valueOf(entidade.getNumero()));
        numLimiteVagas.setConteudo(String.valueOf(entidade.getLimiteVagas()));
        numQuantidadeVeiculos.setConteudo(String.valueOf(entidade.quantidadeVeiculosEstacionados()));
    }
}
