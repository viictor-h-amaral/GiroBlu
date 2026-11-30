package test.Veiculos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import exceptions.EstacaoLotadaException;
import model.PatineteEletrico;
import model.BicicletaMecanica;
import model.Estacao;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;

class PatineteEletricoTest {

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Estacao criarEstacaoLotada() throws EstacaoLotadaException {
        Estacao estacao = Estacao.criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
        BicicletaMecanica.criarBicicletaMecanica(estacao);
        return estacao;
    }

    @Nested
    @DisplayName("PL41 - Validar construtor de criação de Patinete Elétrico com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um patinete elétrico com Modelo válido")
        void modeloValido() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals("Patinete Elétrico", patinete.getModelo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um patinete elétrico com Estado Atual válido")
        void estadoAtualValido() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, patinete.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um patinete elétrico com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(3.00, patinete.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um patinete elétrico com Valor por Minuto válido")
        void valorPorMinutoValido() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(0.40, patinete.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um patinete elétrico com Bateria válida")
        void bateriaValida() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(100, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 6 - inserindo um patinete elétrico com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(2, patinete.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 7 - inserindo um patinete elétrico com Estação válida")
        void estacaoValida() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(estacao);

            assertEquals("teste", patinete.getEstacao().getNome());
            assertTrue(estacao.getVeiculos().contains(patinete));
        }
    }

    @Nested
    @DisplayName("PL42 - Validar construtor de criação de Patinete Elétrico com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um patinete elétrico com Estação inválida")
        void estacaoInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.criarPatineteEletrico(null));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um patinete elétrico em uma Estação lotada")
        void estacaoLotada() throws Exception {
            Estacao estacaoLotada = criarEstacaoLotada();

            assertThrows(EstacaoLotadaException.class,
                    () -> PatineteEletrico.criarPatineteEletrico(estacaoLotada));
        }
    }

    @Nested
    @DisplayName("PL43 - Validar construtor de carregamento de Patinete Elétrico do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, patinete.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um patinete elétrico com Modelo válido")
        void modeloValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("Patinete Elétrico", patinete.getModelo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um patinete elétrico com Estado Atual válido")
        void estadoAtualValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, patinete.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um patinete elétrico com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(3.00, patinete.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um patinete elétrico com Valor por Minuto válido")
        void valorPorMinutoValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0.40, patinete.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 6 - inserindo um patinete elétrico com Bateria válida")
        void bateriaValida() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(50, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 7 - inserindo um patinete elétrico com Bateria válida (limite mínimo)")
        void bateriaValidaLimiteMinimo() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 0, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 8 - inserindo um patinete elétrico com Bateria válida (limite máximo)")
        void bateriaValidaLimiteMaximo() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(100, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 9 - inserindo um patinete elétrico com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(2, patinete.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 10 - inserindo um patinete elétrico com Estação válida")
        void estacaoValida() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("teste", patinete.getEstacao().getNome());
        }

        @Test
        @DisplayName("Caso 11 - inserindo um patinete elétrico em viagem sem Estação")
        void patineteEmViagemSemEstacao() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, patinete.getEstadoAtual());
            assertNull(patinete.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL44 - Validar construtor de carregamento de Patinete Elétrico do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(0, 50, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(-1, 50, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPatineteCarregado() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);
            assertThrows(IllegalArgumentException.class, () -> {
                patinete.setCodigo(2);
            });
            assertEquals(1, patinete.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um patinete elétrico com Bateria inválida")
        void bateriaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(1, -1, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um patinete elétrico com Bateria inválida")
        void bateriaInvalidaAcimaDoLimite() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(1, 101, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um patinete elétrico com Estado Atual inválido")
        void estadoAtualInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(1, 50, criarEstacaoTeste(), null));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um patinete elétrico disponível sem Estação")
        void patineteDisponivelSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(1, 50, null, EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um patinete elétrico em manutenção sem Estação")
        void patineteEmManutencaoSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> PatineteEletrico.carregarPatineteEletrico(1, 50, null, EstadoAtualVeiculo.EM_MANUTENCAO));
        }
    }

    @Nested
    @DisplayName("PL45 - Validar consumo de bateria por minuto de uso com entrada válida")
    class CalcularBateriaValido {

        @Test
        @DisplayName("Caso 1 - calculando o consumo sem tempo de uso")
        void consumoSemTempoDeUso() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(0);

            assertEquals(100, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - calculando o consumo de 1 minuto de uso")
        void consumoUmMinuto() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(1);

            assertEquals(98, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 3 - calculando o consumo de 10 minutos de uso")
        void consumoDezMinutos() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(10);

            assertEquals(80, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 4 - calculando o consumo de 25 minutos de uso")
        void consumoVinteECincoMinutos() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(25);

            assertEquals(50, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 5 - calculando o consumo que descarrega a bateria exatamente")
        void consumoDescarregaBateriaExatamente() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(50);

            assertEquals(0, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 6 - calculando o consumo maior que a bateria restante")
        void consumoMaiorQueaBateriaRestante() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            patinete.calcularBateria(60);

            assertEquals(0, patinete.getBateria());
        }
    }

    @Nested
    @DisplayName("PL46 - Validar consumo de bateria por minuto de uso com entrada inválida")
    class CalcularBateriaInvalido {

        @Test
        @DisplayName("Caso 1 - calculando o consumo com tempo de uso negativo")
        void consumoTempoNegativoUm() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalArgumentException.class,
                    () -> patinete.calcularBateria(-1));

            assertEquals(100, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - calculando o consumo com tempo de uso negativo")
        void consumoTempoNegativoTrinta() throws EstacaoLotadaException {
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalArgumentException.class,
                    () -> patinete.calcularBateria(-30));

            assertEquals(100, patinete.getBateria());
        }
    }

    @Nested
    @DisplayName("PL47 - Validar cálculo por tempo de uso (minutos) com entrada válida")
    class CalcularValorPorTempoDeUsoValido {

        @Test
        @DisplayName("Caso 1 - calculando o valor por tempo de uso zerado")
        void tempoZero() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(0.00, patinete.calcularValorPorTempoDeUso(0));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor por tempo de uso de 1 minuto")
        void tempoUmMinuto() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(0.40, patinete.calcularValorPorTempoDeUso(1));
        }

        @Test
        @DisplayName("Caso 3 - calculando o valor por tempo de uso de 10 minutos")
        void tempoDezMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(4.00, patinete.calcularValorPorTempoDeUso(10));
        }

        @Test
        @DisplayName("Caso 4 - calculando o valor por tempo de uso de 60 minutos")
        void tempoSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertEquals(24.00, patinete.calcularValorPorTempoDeUso(60));
        }
    }

    @Nested
    @DisplayName("PL48 - Validar cálculo por tempo de uso (minutos) com entrada inválida")
    class CalcularValorPorTempoDeUsoInvalido {

        @Test
        @DisplayName("Caso 1 - calculando o valor com tempo de uso negativo")
        void tempoNegativoUm() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> patinete.calcularValorPorTempoDeUso(-1));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor com tempo de uso negativo")
        void tempoNegativoTrinta() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> patinete.calcularValorPorTempoDeUso(-30));
        }
    }

    @Nested
    @DisplayName("PL49 - Validar cálculo de valor total da tarifa (Plano Avulso)")
    class CalcularTarifaPlanoAvulso {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(3.00, plano.calcularTarifa(0, patinete));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(7.00, plano.calcularTarifa(10, patinete));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(27.00, plano.calcularTarifa(60, patinete));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, patinete));
        }
    }

    @Nested
    @DisplayName("PL50 - Validar cálculo de valor total da tarifa (Plano Mensal)")
    class CalcularTarifaPlanoMensal {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(0, patinete));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa dentro dos 15 minutos gratuitos")
        void tarifaDentroDosFranquia() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(10, patinete));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa no limite dos 15 minutos gratuitos")
        void tarifaNoLimiteDaFranquia() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(15, patinete));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com 1 minuto acima do limite gratuito")
        void tarifaUmMinutoAcimaDoLimite() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.40, plano.calcularTarifa(16, patinete));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa com 30 minutos de uso")
        void tarifaTrintaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(6.00, plano.calcularTarifa(30, patinete));
        }

        @Test
        @DisplayName("Caso 6 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(18.00, plano.calcularTarifa(60, patinete));
        }

        @Test
        @DisplayName("Caso 7 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, patinete));
        }
    }

    @Nested
    @DisplayName("PL51 - Validar cálculo de valor total da tarifa (Plano Universitário com cobrança de preço cheio)")
    class CalcularTarifaPlanoUniversitario {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(3.00, plano.calcularTarifa(0, patinete));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(7.00, plano.calcularTarifa(10, patinete));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(27.00, plano.calcularTarifa(60, patinete));
        }

        @Test
        @DisplayName("Caso 4 - comparando com a tarifa do Plano Avulso")
        void tarifaIgualAoPlanoAvulso() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario planoUniversitario = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);
            PlanoAvulso planoAvulso = PlanoAvulso.criarPlanoAvulso();

            assertEquals(planoAvulso.calcularTarifa(10, patinete),
                    planoUniversitario.calcularTarifa(10, patinete));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, patinete));
        }
    }
}