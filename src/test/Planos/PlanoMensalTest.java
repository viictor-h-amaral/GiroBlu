package test.Planos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.Estacao;
import model.PatineteEletrico;
import model.Planos.PlanoMensal;


class PlanoMensalTest {

    @Nested
    @DisplayName("PL88 - Validar construtor de criação de Plano Mensal com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano mensal com Nome válido")
        void nomeValido() {
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals("Plano Mensal", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano mensal com Preço Mensal válido")
        void precoMensalValido() {
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(29.90, plano.getPrecoMensal());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano mensal com Mensalidade válida")
        void mensalidadeValida() {
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(29.90, plano.calcularMensalidade());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano mensal novo, ainda não salvo")
        void planoNovoSemCodigo() {
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertNull(plano.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL89 - Validar construtor de criação de Plano Mensal com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano mensal com Preço Mensal inválido")
        void precoMensalInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.criarPlanoMensal(0));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano mensal com Preço Mensal inválido")
        void precoMensalInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.criarPlanoMensal(-1));
        }
    }

    @Nested
    @DisplayName("PL90 - Validar construtor de carregamento de Plano Mensal do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(1, 29.90);

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano mensal com Nome válido")
        void nomeValido() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(1, 29.90);

            assertEquals("Plano Mensal", plano.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano mensal com Preço Mensal válido")
        void precoMensalValido() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(1, 29.90);

            assertEquals(29.90, plano.getPrecoMensal());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano mensal com Mensalidade válida")
        void mensalidadeValida() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(1, 29.90);

            assertEquals(29.90, plano.calcularMensalidade());
        }
    }

    @Nested
    @DisplayName("PL91 - Validar construtor de carregamento de Plano Mensal do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.carregarPlanoMensal(0, 29.90));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.carregarPlanoMensal(-1, 29.90));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(1, 29.90);
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano mensal com Preço Mensal inválido")
        void precoMensalInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.carregarPlanoMensal(1, 0));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano mensal com Preço Mensal inválido")
        void precoMensalInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoMensal.carregarPlanoMensal(1, -1));
        }
    }

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    @Nested
    @DisplayName("PL92 - Validar método calcularTarifa com dados válidos")
    class CalcularTarifaValido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa sem tempo de uso")
        void tarifaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(0.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa dentro dos 15 minutos gratuitos")
        void tarifaDentroDosFranquia() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(0.00, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa no limite dos 15 minutos gratuitos")
        void tarifaNoLimiteDaFranquia() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(0.00, plano.calcularTarifa(15, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa com 1 minuto acima do limite gratuito")
        void tarifaUmMinutoAcimaDoLimite() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(0.15, plano.calcularTarifa(16, bicicleta));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa de bicicleta elétrica com 30 minutos")
        void tarifaBicicletaEletricaTrintaMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(4.50, plano.calcularTarifa(30, bicicleta));
        }

        @Test
        @DisplayName("Caso 6 - calculando a tarifa de patinete elétrico com 20 minutos")
        void tarifaPatineteEletricoVinteMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(2.00, plano.calcularTarifa(20, patinete));
        }

        @Test
        @DisplayName("Caso 7 - calculando a tarifa de patinete elétrico com 60 minutos")
        void tarifaPatineteEletricoSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertEquals(18.00, plano.calcularTarifa(60, patinete));
        }
    }

    @Nested
    @DisplayName("PL93 - Validar método calcularTarifa com dados inválidos")
    class CalcularTarifaInvalido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa com tempo de uso negativo")
        void tarifaBicicletaMecanicaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com tempo de uso negativo")
        void tarifaPatineteEletricoTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoMensal plano = PlanoMensal.criarPlanoMensal(29.90);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-30, patinete));
        }
    }
}