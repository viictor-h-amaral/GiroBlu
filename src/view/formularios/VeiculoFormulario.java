package view.formularios;

import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.Map;

import auxiliares.EstadoAtualVeiculo;
import auxiliares.TipoVeiculo;

import exceptions.EstacaoLotadaException;

import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.Estacao;
import model.PatineteEletrico;
import model.Veiculo;
import model.VeiculoEletrico;

import repository.repositories.EstacaoRepository;
import repository.repositories.VeiculoRepository;

import view.framework.components.form.FormComboBox;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;

public class VeiculoFormulario extends Formulario<Veiculo> {

    private final Map<String, Estacao> estacoesPorRotulo = new LinkedHashMap<>();

    private final FormNumberField txtCodigo = new FormNumberField("Código", true);
    private final FormTextField txtEstado = new FormTextField("Situação");
    private final FormNumberField txtValorDesbloqueio = new FormNumberField("Valor desbloqueio", false);
    private final FormNumberField txtValorMinuto = new FormNumberField("Valor por minuto", false);
    private final FormNumberField txtBateria = new FormNumberField("Bateria (%)",true);
    private final FormComboBox<TipoVeiculo> cmbTipoVeiculo = new FormComboBox<>("Modelo");
    private final FormComboBox<String> cmbEstacao = new FormComboBox<>("Estação");

    public static void main(String[] args) {
        abrirJanela("GiroBlu - Veículos", VeiculoFormulario::new);
    }

    public VeiculoFormulario() throws IOException {
        super("VEICULO", VeiculoRepository.getInstance());

        configurarTiposVeiculos();
        carregarEstacoes();
        carregarCampos();
    }

    private void carregarCampos() {
        adicionarCampoSomenteLeitura(txtCodigo);
        adicionarCampo(cmbTipoVeiculo);
        adicionarCampoSomenteLeitura(txtEstado);
        adicionarCampoSomenteLeitura(txtValorDesbloqueio);
        adicionarCampoSomenteLeitura(txtValorMinuto);
        adicionarCampoSomenteLeitura(txtBateria);
        adicionarCampo(cmbEstacao);
        atualizarCamposEspecificosTipoVeiculo();
    }

    @Override
    protected void preencherCampos(Veiculo veiculo) {
        txtCodigo.setConteudo(String.valueOf(veiculo.getCodigo()));
        txtEstado.setConteudo(String.valueOf(veiculo.getEstadoAtual()));
        txtValorDesbloqueio.setConteudo(String.valueOf(veiculo.getValorDesbloqueio()));
        txtValorMinuto.setConteudo(String.valueOf(veiculo.getValorPorMinuto()));

        cmbTipoVeiculo.setOpcaoSelecionada(obterTipo(veiculo));
        atualizarCamposEspecificosTipoVeiculo();
        if (veiculo instanceof VeiculoEletrico) {
            txtBateria.setConteudo(String.valueOf(((VeiculoEletrico) veiculo).getBateria()));
        }

        cmbEstacao.setOpcaoSelecionada(criarRotuloEstacao(veiculo.getEstacao()));
    }

    @Override
    protected void limparCampos() {
        super.limparCampos();
        atualizarCamposEspecificosTipoVeiculo();
    }

    @Override
    public void carregarEntidade(Veiculo entidade) {
        super.carregarEntidade(entidade);
        atualizarEdicaoSeletores();
    }

    @Override
    public void setEditavel() {
        super.setEditavel();
        atualizarEdicaoSeletores();
    }

    protected void atualizarEdicaoSeletores() {
        cmbTipoVeiculo.setEditavel(entidade == null);
        cmbEstacao.setEditavel(entidade == null || entidade.getEstadoAtual() != EstadoAtualVeiculo.EM_VIAGEM);
    }

    @Override
    protected Veiculo criarEntidade() throws EstacaoLotadaException {
        Estacao estacao = obterEstacaoSelecionada();
        TipoVeiculo tipo = cmbTipoVeiculo.getOpcaoSelecionada();

        if (tipo == null) {
            throw new IllegalStateException("Selecione o tipo de veículo.");
        }

        switch (tipo) {
            case BICICLETA_MECANICA:
                return BicicletaMecanica.criarBicicletaMecanica(estacao);
            case BICICLETA_ELETRICA:
                return BicicletaEletrica.criarBicicletaEletrica(estacao);
            case PATINETE_ELETRICO:
                return PatineteEletrico.criarPatineteEletrico(estacao);
            default:
                throw new IllegalStateException("Tipo de veículo inválido.");
        }
    }

    @Override
    protected void aplicarCamposNaEntidade() throws EstacaoLotadaException {
        entidade.alterarEstacao(obterEstacaoSelecionada());
    }

    private void atualizarCamposEspecificosTipoVeiculo() {
        TipoVeiculo tipo = cmbTipoVeiculo.getOpcaoSelecionada();
        boolean eletrico = tipo != null && tipo.isEletrico();

        txtValorDesbloqueio.setConteudo(tipo == null ? "" : String.valueOf(tipo.getValorDesbloqueio()));
        txtValorMinuto.setConteudo(tipo == null ? "" : String.valueOf(tipo.getValorPorMinuto()));
        txtBateria.setVisible(eletrico);
        txtBateria.setConteudo(eletrico ? "100" : "");
    }

    private void configurarTiposVeiculos() {
        for (TipoVeiculo tipo : TipoVeiculo.values()) {
            cmbTipoVeiculo.adicionarOpcao(tipo);
        }
        cmbTipoVeiculo.addActionListener(x -> atualizarCamposEspecificosTipoVeiculo());
    }

    private void carregarEstacoes() throws IOException {
        for (Estacao estacao : EstacaoRepository.getInstance().selectAll()) {
            String rotulo = criarRotuloEstacao(estacao);
            estacoesPorRotulo.put(rotulo, estacao);
            cmbEstacao.adicionarOpcao(rotulo);
        }
    }

    private String criarRotuloEstacao(Estacao estacao) {
        return estacao == null
                ? null
                : estacao.getCodigo() + " - " + estacao.getNome();
    }

    private Estacao obterEstacaoSelecionada() {
        Estacao estacao = estacoesPorRotulo.get(cmbEstacao.getOpcaoSelecionada());
        if (estacao == null) {
            throw new IllegalStateException("Selecione uma estação.");
        }
        return estacao;
    }

    private TipoVeiculo obterTipo(Veiculo veiculo) {
        if (veiculo instanceof BicicletaMecanica) {
            return TipoVeiculo.BICICLETA_MECANICA;
        } 
        else if (veiculo instanceof BicicletaEletrica) {
            return TipoVeiculo.BICICLETA_ELETRICA;
        } 
        else if (veiculo instanceof PatineteEletrico) {
            return TipoVeiculo.PATINETE_ELETRICO;
        }
        throw new IllegalArgumentException("Tipo de veículo não reconhecido.");
    }
}