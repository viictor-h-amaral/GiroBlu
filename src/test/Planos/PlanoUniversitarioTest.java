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
import model.Planos.PlanoUniversitario;

class PlanoUniversitarioTest {

    @Nested
    @DisplayName("PL94 - Validar construtor de criação de Plano Universitário com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano universitário com Nome válido")
        void nomeValido() {
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals("Plano Universitário", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano universitário com Instituição válida")
        void instituicaoValida() {
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals("FURB", plano.getInstituicao());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano universitário com Matrícula válida")
        void matriculaValida() {
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(123456, plano.getMatricula());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano universitário com Mensalidade válida")
        void mensalidadeValida() {
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(0.00, plano.calcularMensalidade());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano universitário novo, ainda não salvo")
        void planoNovoSemCodigo() {
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertNull(plano.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL95 - Validar construtor de criação de Plano Universitário com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano universitário com Instituição inválida")
        void instituicaoInvalidaBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.criarPlanoUniversitario(" ", 123456));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano universitário com Instituição inválida")
        void instituicaoInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.criarPlanoUniversitario(null, 123456));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano universitário com Matrícula inválida")
        void matriculaInvalidaZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.criarPlanoUniversitario("FURB", 0));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano universitário com Matrícula inválida")
        void matriculaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.criarPlanoUniversitario("FURB", -1));
        }
    }

    @Nested
    @DisplayName("PL96 - Validar construtor de carregamento de Plano Universitário do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano universitário com Nome válido")
        void nomeValido() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);

            assertEquals("Plano Universitário", plano.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano universitário com Instituição válida")
        void instituicaoValida() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);

            assertEquals("FURB", plano.getInstituicao());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano universitário com Matrícula válida")
        void matriculaValida() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);

            assertEquals(123456, plano.getMatricula());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano universitário com Mensalidade válida")
        void mensalidadeValida() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);

            assertEquals(0.00, plano.calcularMensalidade());
        }
    }

    @Nested
    @DisplayName("PL97 - Validar construtor de carregamento de Plano Universitário do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(0, "FURB", 123456));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(-1, "FURB", 123456));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            PlanoUniversitario plano = PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 123456);
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano universitário com Instituição inválida")
        void instituicaoInvalidaBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(1, " ", 123456));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano universitário com Instituição inválida")
        void instituicaoInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(1, null, 123456));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um plano universitário com Matrícula inválida")
        void matriculaInvalidaZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", 0));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um plano universitário com Matrícula inválida")
        void matriculaInvalidaNegativa() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoUniversitario.carregarPlanoUniversitario(1, "FURB", -1));
        }
    }

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    @Nested
    @DisplayName("PL98 - Validar método calcularTarifa com dados válidos (50% de desconto exceto em patinetes)")
    class CalcularTarifaValido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa de bicicleta mecânica sem tempo de uso")
        void tarifaBicicletaMecanicaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(0.50, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa de bicicleta mecânica com 10 minutos")
        void tarifaBicicletaMecanicaDezMinutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(1.25, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa de bicicleta elétrica com 25 minutos")
        void tarifaBicicletaEletricaVinteECincoMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(4.75, plano.calcularTarifa(25, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa de patinete elétrico sem tempo de uso")
        void tarifaPatineteEletricoSemTempoDeUso() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(3.00, plano.calcularTarifa(0, patinete));
        }

        @Test
        @DisplayName("Caso 5 - calculando a tarifa de patinete elétrico com 10 minutos")
        void tarifaPatineteEletricoDezMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(7.00, plano.calcularTarifa(10, patinete));
        }

        @Test
        @DisplayName("Caso 6 - calculando a tarifa de patinete elétrico com 60 minutos")
        void tarifaPatineteEletricoSessentaMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertEquals(27.00, plano.calcularTarifa(60, patinete));
        }
    }

    @Nested
    @DisplayName("PL99 - Validar método calcularTarifa com dados inválidos")
    class CalcularTarifaInvalido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa com tempo de uso negativo")
        void tarifaBicicletaMecanicaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com tempo de uso negativo")
        void tarifaPatineteEletricoTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoUniversitario plano = PlanoUniversitario.criarPlanoUniversitario("FURB", 123456);

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-30, patinete));
        }
    }
}