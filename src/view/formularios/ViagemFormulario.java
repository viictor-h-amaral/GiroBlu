package view.formularios;

import java.io.IOException;
import java.text.NumberFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

import javax.swing.JOptionPane;

import exceptions.EstacaoLotadaException;
import exceptions.PeriodoInvalidoException;
import exceptions.ProblemaViagemException;
import model.Cliente;
import model.Estacao;
import model.Usuario;
import model.Veiculo;
import model.Viagem;
import repository.repositories.EstacaoRepository;
import repository.repositories.UsuarioRepository;
import repository.repositories.VeiculoRepository;
import repository.repositories.ViagemRepository;
import service.ViagemService;
import view.framework.components.form.FormButton;
import view.framework.components.form.FormComboBox;
import view.framework.components.form.FormNumberField;
import view.framework.components.form.FormTextField;
import view.framework.components.form.Formulario;
import view.framework.system.Paleta;

public class ViagemFormulario extends Formulario<Viagem> {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private static final NumberFormat FORMATO_MOEDA = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));

    private final ViagemService viagemService;
    private final Map<String, Cliente> clientesPorRotulo = new LinkedHashMap<>();
    private final Map<String, Veiculo> veiculosPorRotulo = new LinkedHashMap<>();
    private final Map<String, Estacao> estacoesPorRotulo = new LinkedHashMap<>();

    private final FormNumberField numCodigo = new FormNumberField("Código", true);
    private final FormComboBox<String> cmbViajante = new FormComboBox<>("Cliente");
    private final FormComboBox<String> cmbVeiculo = new FormComboBox<>("Veículo");
    private final FormTextField txtEstacaoOrigem = new FormTextField("Estação origem");
    private final FormComboBox<String> cmbEstacaoRetorno = new FormComboBox<>("Estação de retorno");
    private final FormTextField txtDataHoraInicio = new FormTextField("Início");
    private final FormTextField txtDataHoraFinal = new FormTextField("Término");
    private final FormTextField txtDuracao = new FormTextField("Duração");
    private final FormTextField txtValor = new FormTextField("Valor");

    private final FormButton botaoNovaViagem = new FormButton("+Nova viagem");
    private final FormButton botaoIniciarViagem = new FormButton("Iniciar viagem");
    private final FormButton botaoFinalizarViagem = new FormButton("Finalizar viagem");

    public ViagemFormulario() throws IOException {
        super("VIAGEM", ViagemRepository.getInstance(), false);
        this.viagemService = new ViagemService();

        carregarOpcoesParaNovaViagem();
        configurarCampos();
        configurarComandos();
        carregarEntidade(null);
    }

    @Override
    protected void salvarEntidade() {
        try {
            if (entidade == null) {
                var novaEntidade = criarEntidade();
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

    @Override
    protected Viagem criarEntidade() throws Exception {
        Cliente cliente = clientesPorRotulo.get(cmbViajante.getOpcaoSelecionada());
        Veiculo veiculo = veiculosPorRotulo.get(cmbVeiculo.getOpcaoSelecionada());
        if (cliente == null) {
            throw new IllegalStateException("Selecione um cliente com saldo suficiente e sem viagem em andamento.");
        }
        if (veiculo == null) {
            throw new IllegalStateException("Selecione um veículo disponível em uma estação.");
        }
        return viagemService.iniciarViagem(cliente, veiculo);
    }

    @Override
    protected void aplicarCamposNaEntidade() {
        throw new IllegalStateException("Viagens iniciadas não podem ser editadas.");
    }

    @Override
    protected void preencherCampos(Viagem viagem) {
        numCodigo.setConteudo(String.valueOf(viagem.getCodigo()));
        cmbViajante.setOpcaoSelecionada(adicionarClienteSeNecessario(viagem.getViajante()));
        cmbVeiculo.setOpcaoSelecionada(adicionarVeiculoSeNecessario(viagem.getVeiculo()));
        txtEstacaoOrigem.setConteudo(viagem.getEstacaoOrigem().getNome());
        cmbEstacaoRetorno.setOpcaoSelecionada(null);
        txtDataHoraInicio.setConteudo(viagem.getDataHoraInicio().format(FORMATO_DATA));

        LocalDateTime dataHoraFinal = viagem.getDataHoraFinal();
        txtDataHoraFinal.setConteudo(dataHoraFinal == null
                ? "Em andamento"
                : dataHoraFinal.format(FORMATO_DATA));

        long minutos = dataHoraFinal == null
                ? Math.max(0, Duration.between(viagem.getDataHoraInicio(), LocalDateTime.now()).toMinutes())
                : viagem.calcularMinutosViagem();
        txtDuracao.setConteudo(minutos + " min");
        txtValor.setConteudo(dataHoraFinal == null
                ? "Calculado ao finalizar"
                : FORMATO_MOEDA.format(viagem.calcularValorViagem()));

        cmbViajante.setEditavel(false);
        cmbVeiculo.setEditavel(false);
        cmbEstacaoRetorno.setEditavel(dataHoraFinal == null);
    }

    @Override
    protected void limparCampos() {
        super.limparCampos();
        cmbViajante.setEditavel(true);
        cmbVeiculo.setEditavel(true);
        cmbEstacaoRetorno.setEditavel(false);
    }

    @Override
    public void carregarEntidade(Viagem viagem) {
        super.carregarEntidade(viagem);
        atualizarComandos();
    }

    private void carregarOpcoesParaNovaViagem() throws IOException {
        cmbViajante.limparOpcoes();
        cmbVeiculo.limparOpcoes();
        cmbEstacaoRetorno.limparOpcoes();
        clientesPorRotulo.clear();
        veiculosPorRotulo.clear();
        estacoesPorRotulo.clear();

        for (Usuario usuario : UsuarioRepository.getInstance().selectAll()) {
            if (usuario instanceof Cliente cliente
                    && !cliente.isEmViagem()
                    && cliente.getCarteira().getSaldo() >= 5.0) {
                String rotulo = criarRotulo(cliente.getCodigo(), cliente.getNome());
                clientesPorRotulo.put(rotulo, cliente);
                cmbViajante.adicionarOpcao(rotulo);
            }
        }

        for (Veiculo veiculo : VeiculoRepository.getInstance().selectAll()) {
            if (veiculo.getEstacao() != null
                    && veiculo.getEstadoAtual() == auxiliares.EstadoAtualVeiculo.DISPONIVEL) {
                String rotulo = criarRotulo(veiculo.getCodigo(), veiculo.getModelo());
                veiculosPorRotulo.put(rotulo, veiculo);
                cmbVeiculo.adicionarOpcao(rotulo);
            }
        }

        for (Estacao estacao : EstacaoRepository.getInstance().selectAll()) {
            if (estacao.isLotada()) {
                continue;
            }
            String rotulo = criarRotulo(estacao.getCodigo(), estacao.getNome());
            estacoesPorRotulo.put(rotulo, estacao);
            cmbEstacaoRetorno.adicionarOpcao(rotulo);
        }
    }

    private void configurarCampos() {
        adicionarCampoSomenteLeitura(numCodigo);
        adicionarCampo(cmbViajante);
        adicionarCampo(cmbVeiculo);
        adicionarCampoSomenteLeitura(txtEstacaoOrigem);
        adicionarCampo(cmbEstacaoRetorno);
        adicionarCampoSomenteLeitura(txtDataHoraInicio);
        adicionarCampoSomenteLeitura(txtDataHoraFinal);
        adicionarCampoSomenteLeitura(txtDuracao);
        adicionarCampoSomenteLeitura(txtValor);
    }

    private void configurarComandos() {
        botaoNovaViagem.addActionListener(evento -> iniciarNovoFormulario());
        botaoIniciarViagem.addActionListener(evento -> salvarEntidade());
        botaoFinalizarViagem.setBackground(Paleta.VERDE);
        botaoFinalizarViagem.addActionListener(evento -> finalizarViagem());

        adicionarComando(botaoNovaViagem);
        adicionarComando(botaoIniciarViagem);
        adicionarComando(botaoFinalizarViagem);
    }

    private void iniciarNovoFormulario() {
        try {
            carregarOpcoesParaNovaViagem();
            limparFormulario();
        } catch (IOException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Erro ao carregar opções de viagem",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void finalizarViagem() {
        if (entidade == null || entidade.getDataHoraFinal() != null) {
            return;
        }

        Estacao estacaoRetorno = estacoesPorRotulo.get(cmbEstacaoRetorno.getOpcaoSelecionada());
        if (estacaoRetorno == null) {
            JOptionPane.showMessageDialog(this, "Selecione uma estação de retorno.",
                    "Não foi possível finalizar a viagem", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            viagemService.finalizarViagem(entidade, estacaoRetorno);
            carregarEntidade(entidade);
            notificarAlteracao();
        } catch (IOException | ProblemaViagemException | EstacaoLotadaException
                | PeriodoInvalidoException | IllegalStateException | IllegalArgumentException erro) {
            JOptionPane.showMessageDialog(this, erro.getMessage(), "Não foi possível finalizar a viagem",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void atualizarComandos() {
        boolean novaViagem = entidade == null;
        botaoIniciarViagem.setEnabled(novaViagem);
        botaoFinalizarViagem.setEnabled(!novaViagem && entidade.getDataHoraFinal() == null);
    }

    private String adicionarClienteSeNecessario(Cliente cliente) {
        String rotulo = criarRotulo(cliente.getCodigo(), cliente.getNome());
        if (!clientesPorRotulo.containsKey(rotulo)) {
            clientesPorRotulo.put(rotulo, cliente);
            cmbViajante.adicionarOpcao(rotulo);
        }
        return rotulo;
    }

    private String adicionarVeiculoSeNecessario(Veiculo veiculo) {
        String rotulo = criarRotulo(veiculo.getCodigo(), veiculo.getModelo());
        if (!veiculosPorRotulo.containsKey(rotulo)) {
            veiculosPorRotulo.put(rotulo, veiculo);
            cmbVeiculo.adicionarOpcao(rotulo);
        }
        return rotulo;
    }

    private String criarRotulo(Integer codigo, String descricao) {
        return codigo + " - " + descricao;
    }
}
