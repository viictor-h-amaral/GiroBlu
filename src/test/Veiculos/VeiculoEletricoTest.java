package test.Veiculos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import auxiliares.TipoOperacaoManutensivel;
import exceptions.BateriaInsuficienteException;
import exceptions.EstacaoLotadaException;
import exceptions.VeiculoIndisponivelException;
import model.Administrador;
import model.BicicletaMecanica;
import model.Estacao;
import model.OperacaoManutensivel;
import model.VeiculoEletrico;

class VeiculoEletricoTest {

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Estacao criarEstacaoLotada() throws EstacaoLotadaException {
        Estacao estacao = Estacao.criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
        BicicletaMecanica.criarBicicletaMecanica(estacao);
        return estacao;
    }

    private VeiculoEletrico criarVeiculoEletrico(int bateria, int consumoPorMinuto, Estacao estacao)
            throws EstacaoLotadaException {
        return new VeiculoEletrico("Bicicleta Elétrica", 2.00, 0.30, bateria, consumoPorMinuto, estacao) {
        };
    }

    @Nested
    @DisplayName("PL13 - Validar construtor de criação de Veículo Elétrico com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um veículo elétrico com Bateria válida")
        void bateriaValida() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, criarEstacaoTeste());

            assertEquals(100, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo elétrico com Bateria válida (limite mínimo)")
        void bateriaValidaLimiteMinimo() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(0, 1, criarEstacaoTeste());

            assertEquals(0, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo elétrico com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, criarEstacaoTeste());

            assertEquals(1, veiculo.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo elétrico com Estado Atual válido")
        void estadoAtualValido() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, criarEstacaoTeste());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo elétrico com Estação válida")
        void estacaoValida() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, estacao);

            assertEquals("teste", veiculo.getEstacao().getNome());
            assertTrue(estacao.getVeiculos().contains(veiculo));
        }
    }

    @Nested
    @DisplayName("PL14 - Validar construtor de criação de Veículo Elétrico com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um veículo elétrico com Bateria inválida")
        void bateriaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculoEletrico(-1, 1, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo elétrico com Bateria inválida")
        void bateriaInvalidaAcimaDoLimite() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculoEletrico(101, 1, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo elétrico com Consumo por Minuto inválido")
        void consumoPorMinutoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculoEletrico(100, 0, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo elétrico com Consumo por Minuto inválido")
        void consumoPorMinutoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculoEletrico(100, -1, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo elétrico com Estação inválida")
        void estacaoInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculoEletrico(100, 1, null));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um veículo elétrico em uma Estação lotada")
        void estacaoLotada() throws Exception {
            Estacao estacaoLotada = criarEstacaoLotada();

            assertThrows(EstacaoLotadaException.class,
                    () -> criarVeiculoEletrico(100, 1, estacaoLotada));
        }
    }

    private VeiculoEletrico carregarVeiculoEletrico(int codigo, int bateria, int consumoPorMinuto, Estacao estacao,
            EstadoAtualVeiculo estadoAtual) throws EstacaoLotadaException {
        return new VeiculoEletrico(codigo, "Bicicleta Elétrica", 2.00, 0.30, bateria, consumoPorMinuto, estacao,
                estadoAtual) {
        };
    }

    @Nested
    @DisplayName("PL15 - Validar construtor de carregamento de Veículo Elétrico do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, veiculo.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo elétrico com Bateria válida")
        void bateriaValida() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(50, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo elétrico com Bateria válida (limite mínimo)")
        void bateriaValidaLimiteMinimo() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 0, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo elétrico com Bateria válida (limite máximo)")
        void bateriaValidaLimiteMaximo() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 100, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(100, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo elétrico com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, veiculo.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 6 - inserindo um veículo elétrico com Estado Atual válido")
        void estadoAtualValido() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 7 - inserindo um veículo elétrico em viagem sem Estação")
        void veiculoEmViagemSemEstacao() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 8 - inserindo um veículo elétrico com Estação válida")
        void estacaoValida() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("teste", veiculo.getEstacao().getNome());
        }
    }

    @Nested
    @DisplayName("PL16 - Validar construtor de carregamento de Veículo Elétrico do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(0, 50, 1, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(-1, 50, 1, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmVeiculoCarregado() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);
            assertThrows(IllegalArgumentException.class, () -> {
                veiculo.setCodigo(2);
            });
            assertEquals(1, veiculo.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo elétrico com Bateria inválida")
        void bateriaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, -1, 1, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo elétrico com Bateria inválida")
        void bateriaInvalidaAcimaDoLimite() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 101, 1, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um veículo elétrico com Consumo por Minuto inválido")
        void consumoPorMinutoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 50, 0, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um veículo elétrico com Consumo por Minuto inválido")
        void consumoPorMinutoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 50, -1, criarEstacaoTeste(), EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um veículo elétrico com Estado Atual inválido")
        void estadoAtualInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 50, 1, criarEstacaoTeste(), null));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um veículo elétrico disponível sem Estação")
        void veiculoDisponivelSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 50, 1, null, EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 10 - inserindo um veículo elétrico em manutenção sem Estação")
        void veiculoEmManutencaoSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculoEletrico(1, 50, 1, null, EstadoAtualVeiculo.EM_MANUTENCAO));
        }
    }

    @Nested
    @DisplayName("PL17 - Validar regra de bateria mínima para liberação")
    class ValidarBateriaMinimaParaLiberacao {

        @Test
        @DisplayName("Caso 1 - Veículo elétrico DISPONIVEL com bateria acima do mínimo")
        void bateriaAcimaDoMinimo() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, criarEstacaoTeste());

            veiculo.liberarParaViagem();

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - Veículo elétrico DISPONIVEL com bateria logo acima do mínimo")
        void bateriaLogoAcimaDoMinimo() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(21, 1, criarEstacaoTeste());

            veiculo.liberarParaViagem();

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 3 - Veículo elétrico DISPONIVEL com bateria exatamente no mínimo")
        void bateriaExatamenteNoMinimo() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(20, 1, criarEstacaoTeste());

            veiculo.liberarParaViagem();

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL18 - Validar exceção ao tentar liberar veículo elétrico com bateria abaixo do mínimo")
    class ValidarExcecaoBateriaAbaixoDoMinimo {

        @Test
        @DisplayName("Caso 1 - Veículo elétrico DISPONIVEL com bateria abaixo do mínimo")
        void bateriaAbaixoDoMinimo() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            VeiculoEletrico veiculo = criarVeiculoEletrico(19, 1, estacao);

            assertThrows(BateriaInsuficienteException.class,
                    () -> veiculo.liberarParaViagem());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
            assertEquals(estacao, veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - Veículo elétrico DISPONIVEL com bateria descarregada")
        void bateriaDescarregada() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            VeiculoEletrico veiculo = criarVeiculoEletrico(0, 1, estacao);

            assertThrows(BateriaInsuficienteException.class,
                    () -> veiculo.liberarParaViagem());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
            assertEquals(estacao, veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 3 - Veículo elétrico EM_VIAGEM com bateria abaixo do mínimo")
        void veiculoEmViagemBateriaAbaixoDoMinimo() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 10, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(VeiculoIndisponivelException.class,
                    () -> veiculo.liberarParaViagem());

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - Veículo elétrico EM_MANUTENCAO com bateria abaixo do mínimo")
        void veiculoEmManutencaoBateriaAbaixoDoMinimo() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 10, 1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertThrows(VeiculoIndisponivelException.class,
                    () -> veiculo.liberarParaViagem());

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL19 - Validar método de recarga de bateria para 100%")
    class ValidarRecargaDeBateria {

        @Test
        @DisplayName("Caso 1 - Veículo elétrico DISPONIVEL com bateria parcial")
        void bateriaParcial() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(50, 1, criarEstacaoTeste());
            veiculo.enviarParaManutencao();

            veiculo.recarregarBateria();

            assertEquals(100, veiculo.getBateria());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - Veículo elétrico DISPONIVEL com bateria descarregada")
        void bateriaDescarregada() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(0, 1, criarEstacaoTeste());
            veiculo.enviarParaManutencao();

            veiculo.recarregarBateria();

            assertEquals(100, veiculo.getBateria());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - Veículo elétrico DISPONIVEL com bateria já cheia")
        void bateriaJaCheia() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(100, 1, criarEstacaoTeste());
            veiculo.enviarParaManutencao();

            veiculo.recarregarBateria();

            assertEquals(100, veiculo.getBateria());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - Registro da operação de recarga")
        void registroOperacaoRecarga() throws Exception {
            VeiculoEletrico veiculo = criarVeiculoEletrico(50, 1, criarEstacaoTeste());
            veiculo.setCodigo(1);
            veiculo.enviarParaManutencao();
            Administrador administrador = Administrador.carregarAdministrador(1, "Ana", "ana@email.com", 123456);

            veiculo.recarregarBateria();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(
                    veiculo, TipoOperacaoManutensivel.CARREGAR_BATERIA, administrador);

            assertSame(veiculo, operacao.getVeiculo());
            assertEquals(TipoOperacaoManutensivel.CARREGAR_BATERIA, operacao.getTipoOperacao());
            assertSame(administrador, operacao.getAdministrador());
        }

        @Test
        @DisplayName("Caso 5 - Veículo elétrico EM_VIAGEM")
        void veiculoEmViagem() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalStateException.class,
                    () -> veiculo.recarregarBateria());

            assertEquals(50, veiculo.getBateria());
            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL20 - Validar método calcularBateria para não retornar uma bateria negativa")
    class ValidarCalcularBateria {

        @Test
        @DisplayName("Caso 1 - Consumo maior que a bateria restante")
        void consumoMaiorQueaBateriaRestante() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 20, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            veiculo.calcularBateria(30);

            assertEquals(0, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - Consumo exatamente igual à bateria restante")
        void consumoExatamenteIgualABateriaRestante() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 20, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            veiculo.calcularBateria(20);

            assertEquals(0, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 3 - Consumo menor que a bateria restante")
        void consumoMenorQueaBateriaRestante() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 100, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            veiculo.calcularBateria(30);

            assertEquals(70, veiculo.getBateria());
        }

        @Test
        @DisplayName("Caso 4 - Tempo de uso inválido")
        void tempoDeUsoInvalido() throws EstacaoLotadaException {
            VeiculoEletrico veiculo = carregarVeiculoEletrico(1, 50, 1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalArgumentException.class,
                    () -> veiculo.calcularBateria(-1));

            assertEquals(50, veiculo.getBateria());
        }
    }
}


