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
import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.Estacao;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;

class BicicletaEletricaTest {

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Estacao criarEstacaoLotada() throws EstacaoLotadaException {
        Estacao estacao = Estacao.criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
        BicicletaMecanica.criarBicicletaMecanica(estacao);
        return estacao;
    }

    @Nested
    @DisplayName("PL30 - Validar construtor de criação de Bicicleta Elétrica com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma bicicleta elétrica com Modelo válido")
        void modeloValido() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals("Bicicleta Elétrica", bicicleta.getModelo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta elétrica com Estado Atual válido")
        void estadoAtualValido() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, bicicleta.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma bicicleta elétrica com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(2.00, bicicleta.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta elétrica com Valor por Minuto válido")
        void valorPorMinutoValido() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(0.30, bicicleta.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta elétrica com Bateria válida")
        void bateriaValida() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(100, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma bicicleta elétrica com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(1, bicicleta.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma bicicleta elétrica com Estação válida")
        void estacaoValida() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(estacao);

            assertEquals("teste", bicicleta.getEstacao().getNome());
            assertTrue(estacao.getVeiculos().contains(bicicleta));
        }
    }

    @Nested
    @DisplayName("PL31 - Validar construtor de criação de Bicicleta Elétrica com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma bicicleta elétrica com Estação inválida")
        void estacaoInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.criarBicicletaEletrica(null));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta elétrica em uma Estação lotada")
        void estacaoLotada() throws Exception {
            Estacao estacaoLotada = criarEstacaoLotada();

            assertThrows(EstacaoLotadaException.class,
                    () -> BicicletaEletrica.criarBicicletaEletrica(estacaoLotada));
        }
    }

    @Nested
    @DisplayName("PL32 - Validar construtor de carregamento de Bicicleta Elétrica do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, bicicleta.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta elétrica com Modelo válido")
        void modeloValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("Bicicleta Elétrica", bicicleta.getModelo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma bicicleta elétrica com Estado Atual válido")
        void estadoAtualValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, bicicleta.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta elétrica com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(2.00, bicicleta.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta elétrica com Valor por Minuto válido")
        void valorPorMinutoValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0.30, bicicleta.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma bicicleta elétrica com Bateria válida")
        void bateriaValida() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(50, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma bicicleta elétrica com Bateria válida (limite mínimo)")
        void bateriaValidaLimiteMinimo() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 0, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma bicicleta elétrica com Bateria válida (limite máximo)")
        void bateriaValidaLimiteMaximo() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(100, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma bicicleta elétrica com Consumo por Minuto válido")
        void consumoPorMinutoValido() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, bicicleta.getConsumoPorMinuto());
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma bicicleta elétrica com Estação válida")
        void estacaoValida() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("teste", bicicleta.getEstacao().getNome());
        }

        @Test
        @DisplayName("Caso 11 - inserindo uma bicicleta elétrica em viagem sem Estação")
        void bicicletaEmViagemSemEstacao() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, bicicleta.getEstadoAtual());
            assertNull(bicicleta.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL33 - Validar construtor de carregamento de Bicicleta Elétrica do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(0, 50, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(-1, 50, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmBicicletaCarregada() throws EstacaoLotadaException {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);
            assertThrows(IllegalArgumentException.class, () -> {
                bicicleta.setCodigo(2);
            });
            assertEquals(1, bicicleta.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta elétrica com Bateria inválida")
        void bateriaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(1, -1, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta elétrica com Bateria inválida")
        void bateriaInvalidaAcimaDoLimite() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(1, 101, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma bicicleta elétrica com Estado Atual inválido")
        void estadoAtualInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(1, 50, criarEstacaoTeste(), null));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma bicicleta elétrica disponível sem Estação")
        void bicicletaDisponivelSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(1, 50, null, EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma bicicleta elétrica em manutenção sem Estação")
        void bicicletaEmManutencaoSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaEletrica.carregarBicicletaEletrica(1, 50, null, EstadoAtualVeiculo.EM_MANUTENCAO));
        }
    }

    @Nested
    @DisplayName("PL34 - Validar consumo de bateria por minuto de uso com entrada válida")
    class CalcularBateriaValido {

        @Test
        @DisplayName("Caso 1 - calculando o consumo sem tempo de uso")
        void consumoSemTempoDeUso() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(0);

            assertEquals(100, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - calculando o consumo de 1 minuto de uso")
        void consumoUmMinuto() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(1);

            assertEquals(99, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 3 - calculando o consumo de 10 minutos de uso")
        void consumoDezMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(10);

            assertEquals(90, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 4 - calculando o consumo a partir de uma bateria parcial")
        void consumoBateriaParcial() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 50, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(20);

            assertEquals(30, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 5 - calculando o consumo que descarrega a bateria exatamente")
        void consumoDescarregaBateriaExatamente() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(100);

            assertEquals(0, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 6 - calculando o consumo maior que a bateria restante")
        void consumoMaiorQueaBateriaRestante() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            bicicleta.calcularBateria(150);

            assertEquals(0, bicicleta.getBateria());
        }
    }

    @Nested
    @DisplayName("PL35 - Validar consumo de bateria por minuto de uso com entrada inválida")
    class CalcularBateriaInvalido {

        @Test
        @DisplayName("Caso 1 - calculando o consumo com tempo de uso negativo")
        void consumoTempoNegativoUm() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularBateria(-1));

            assertEquals(100, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 2 - calculando o consumo com tempo de uso negativo")
        void consumoTempoNegativoTrinta() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularBateria(-30));

            assertEquals(100, bicicleta.getBateria());
        }
    }

    @Nested
    @DisplayName("PL36 - Validar cálculo por tempo de uso (minutos) com entrada válida")
    class CalcularValorPorTempoDeUsoValido {

        @Test
        @DisplayName("Caso 1 - calculando o valor por tempo de uso zerado")
        void tempoZero() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(0.00, bicicleta.calcularValorPorTempoDeUso(0));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor por tempo de uso de 1 minuto")
        void tempoUmMinuto() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(0.30, bicicleta.calcularValorPorTempoDeUso(1));
        }

        @Test
        @DisplayName("Caso 3 - calculando o valor por tempo de uso de 10 minutos")
        void tempoDezMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(3.00, bicicleta.calcularValorPorTempoDeUso(10));
        }

        @Test
        @DisplayName("Caso 4 - calculando o valor por tempo de uso de 60 minutos")
        void tempoSessentaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertEquals(18.00, bicicleta.calcularValorPorTempoDeUso(60));
        }
    }

    @Nested
    @DisplayName("PL37 - Validar cálculo por tempo de uso (minutos) com entrada inválida")
    class CalcularValorPorTempoDeUsoInvalido {

        @Test
        @DisplayName("Caso 1 - calculando o valor com tempo de uso negativo")
        void tempoNegativoUm() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularValorPorTempoDeUso(-1));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor com tempo de uso negativo")
        void tempoNegativoTrinta() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularValorPorTempoDeUso(-30));
        }
    }

    @Nested
    @DisplayName("PL38 - Validar cálculo de valor total da tarifa (Plano Avulso)")
    class CalcularTarifaPlanoAvulso {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(2.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(5.00, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(20.00, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }

    @Nested
    @DisplayName("PL39 - Validar cálculo de valor total da tarifa (Plano Mensal)")
    class CalcularTarifaPlanoMensal {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa dentro dos 15 minutos gratuitos")
        void tarifaDentroDosFranquia() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa no limite dos 15 minutos gratuitos")
        void tarifaNoLimiteDaFranquia() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(15, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com 1 minuto acima do limite gratuito")
        void tarifaUmMinutoAcimaDoLimite() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.30, plano.calcularTarifa(16, bicicleta));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa com 30 minutos de uso")
        void tarifaTrintaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(4.50, plano.calcularTarifa(30, bicicleta));
        }

        @Test
        @DisplayName("Caso 6 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(13.50, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 7 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }

    @Nested
    @DisplayName("PL40 - Validar cálculo de valor total da tarifa (Plano Universitário)")
    class CalcularTarifaPlanoUniversitario {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(1.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(2.50, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(10.00, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }
}