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
import model.BicicletaMecanica;
import model.Estacao;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;

class BicicletaMecanicaTest {

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Estacao criarEstacaoLotada() throws EstacaoLotadaException {
        Estacao estacao = Estacao.criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
        BicicletaMecanica.criarBicicletaMecanica(estacao);
        return estacao;
    }

    @Nested
    @DisplayName("PL21 - Validar construtor de criação de Bicicleta Mecânica com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma bicicleta mecânica com Modelo válido")
        void modeloValido() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals("Bicicleta Mecânica", bicicleta.getModelo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta mecânica com Estado Atual válido")
        void estadoAtualValido() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, bicicleta.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma bicicleta mecânica com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(1.00, bicicleta.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta mecânica com Valor por Minuto válido")
        void valorPorMinutoValido() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(0.15, bicicleta.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta mecânica com Estação válida")
        void estacaoValida() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(estacao);

            assertEquals("teste", bicicleta.getEstacao().getNome());
            assertTrue(estacao.getVeiculos().contains(bicicleta));
        }
    }

    @Nested
    @DisplayName("PL22 - Validar construtor de criação de Bicicleta Mecânica com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma bicicleta mecânica com Estação inválida")
        void estacaoInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.criarBicicletaMecanica(null));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta mecânica em uma Estação lotada")
        void estacaoLotada() throws Exception {
            Estacao estacaoLotada = criarEstacaoLotada();

            assertThrows(EstacaoLotadaException.class,
                    () -> BicicletaMecanica.criarBicicletaMecanica(estacaoLotada));
        }
    }

    @Nested
    @DisplayName("PL23 - Validar construtor de carregamento de Bicicleta Mecânica do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, bicicleta.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma bicicleta mecânica com Modelo válido")
        void modeloValido() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("Bicicleta Mecânica", bicicleta.getModelo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma bicicleta mecânica com Estado Atual válido")
        void estadoAtualValido() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, bicicleta.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta mecânica com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1.00, bicicleta.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta mecânica com Valor por Minuto válido")
        void valorPorMinutoValido() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0.15, bicicleta.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma bicicleta mecânica com Estação válida")
        void estacaoValida() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("teste", bicicleta.getEstacao().getNome());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma bicicleta mecânica em viagem sem Estação")
        void bicicletaEmViagemSemEstacao() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, bicicleta.getEstadoAtual());
            assertNull(bicicleta.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL24 - Validar construtor de carregamento de Bicicleta Mecânica do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.carregarBicicletaMecanica(0, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.carregarBicicletaMecanica(-1, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmBicicletaCarregada() throws EstacaoLotadaException {
            BicicletaMecanica bicicleta = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);
            assertThrows(IllegalArgumentException.class, () -> {
                bicicleta.setCodigo(2);
            });
            assertEquals(1, bicicleta.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma bicicleta mecânica com Estado Atual inválido")
        void estadoAtualInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoTeste(), null));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma bicicleta mecânica disponível sem Estação")
        void bicicletaDisponivelSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma bicicleta mecânica em manutenção sem Estação")
        void bicicletaEmManutencaoSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_MANUTENCAO));
        }
    }

    @Nested
    @DisplayName("PL25 - Validar cálculo por tempo de uso (minutos) com entrada válida")
    class CalcularValorPorTempoDeUsoValido {

        @Test
        @DisplayName("Caso 1 - calculando o valor por tempo de uso zerado")
        void tempoZero() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(0.00, bicicleta.calcularValorPorTempoDeUso(0));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor por tempo de uso de 1 minuto")
        void tempoUmMinuto() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(0.15, bicicleta.calcularValorPorTempoDeUso(1));
        }

        @Test
        @DisplayName("Caso 3 - calculando o valor por tempo de uso de 10 minutos")
        void tempoDezMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(1.50, bicicleta.calcularValorPorTempoDeUso(10));
        }

        @Test
        @DisplayName("Caso 4 - calculando o valor por tempo de uso de 60 minutos")
        void tempoSessentaMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertEquals(9.00, bicicleta.calcularValorPorTempoDeUso(60));
        }
    }

    @Nested
    @DisplayName("PL26 - Validar cálculo por tempo de uso (minutos) com entrada inválida")
    class CalcularValorPorTempoDeUsoInvalido {

        @Test
        @DisplayName("Caso 1 - calculando o valor com tempo de uso negativo")
        void tempoNegativoUm() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularValorPorTempoDeUso(-1));
        }

        @Test
        @DisplayName("Caso 2 - calculando o valor com tempo de uso negativo")
        void tempoNegativoTrinta() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());

            assertThrows(IllegalArgumentException.class,
                    () -> bicicleta.calcularValorPorTempoDeUso(-30));
        }
    }

    @Nested
    @DisplayName("PL27 - Validar cálculo de valor total da tarifa (Plano Avulso)")
    class CalcularTarifaPlanoAvulso {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(1.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(2.50, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(10.00, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }

    @Nested
    @DisplayName("PL28 - Validar cálculo de valor total da tarifa (Plano Mensal)")
    class CalcularTarifaPlanoMensal {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa dentro dos 15 minutos gratuitos")
        void tarifaDentroDosFranquia() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa no limite dos 15 minutos gratuitos")
        void tarifaNoLimiteDaFranquia() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.00, plano.calcularTarifa(15, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com 1 minuto acima do limite gratuito")
        void tarifaUmMinutoAcimaDoLimite() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(0.15, plano.calcularTarifa(16, bicicleta));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa com 30 minutos de uso")
        void tarifaTrintaMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(2.25, plano.calcularTarifa(30, bicicleta));
        }

        @Test
        @DisplayName("Caso 6 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertEquals(6.75, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 7 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }

    @Nested
    @DisplayName("PL29 - Validar cálculo de valor total da tarifa (Plano Universitário)")
    class CalcularTarifaPlanoUniversitario {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(0.50, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com 10 minutos de uso")
        void tarifaDezMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(1.25, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa com 60 minutos de uso")
        void tarifaSessentaMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(5.00, plano.calcularTarifa(60, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com tempo de uso negativo")
        void tarifaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }
    }
}
