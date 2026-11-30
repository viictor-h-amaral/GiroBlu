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
import model.Planos.PlanoAvulso;

class PlanoAvulsoTest {

    @Nested
    @DisplayName("PL78 - Validar construtor de criação de Plano Avulso com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano avulso com Nome válido")
        void nomeValido() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals("Plano Avulso", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano avulso novo, ainda não salvo")
        void planoNovoSemCodigo() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertNull(plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano avulso com Mensalidade válida")
        void mensalidadeValida() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(0.00, plano.calcularMensalidade());
        }
    }

    @Nested
    @DisplayName("PL79 - Validar construtor de criação de Plano Avulso com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - atribuindo um código inválido a um plano avulso recém-criado")
        void codigoInvalidoZero() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(0);
            });
            assertNull(plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - atribuindo um código inválido a um plano avulso recém-criado")
        void codigoInvalidoNegativo() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(-1);
            });
            assertNull(plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 3 - atribuindo um código inválido a um plano avulso recém-criado")
        void codigoInvalidoNull() {
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(null);
            });
            assertNull(plano.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL80 - Validar construtor de carregamento de Plano Avulso do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            PlanoAvulso plano = PlanoAvulso.carregarPlanoAvulso(1);

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano avulso com Nome válido")
        void nomeValido() {
            PlanoAvulso plano = PlanoAvulso.carregarPlanoAvulso(1);

            assertEquals("Plano Avulso", plano.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano avulso com Mensalidade válida")
        void mensalidadeValida() {
            PlanoAvulso plano = PlanoAvulso.carregarPlanoAvulso(1);

            assertEquals(0.00, plano.calcularMensalidade());
        }
    }

    @Nested
    @DisplayName("PL81 - Validar construtor de carregamento de Plano Avulso do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoAvulso.carregarPlanoAvulso(0));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> PlanoAvulso.carregarPlanoAvulso(-1));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            PlanoAvulso plano = PlanoAvulso.carregarPlanoAvulso(1);
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }
    }

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    @Nested
    @DisplayName("PL82 - Validar método calcularTarifa com dados válido")
    class CalcularTarifaValido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa de bicicleta mecânica sem tempo de uso")
        void tarifaBicicletaMecanicaSemTempoDeUso() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(1.00, plano.calcularTarifa(0, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa de bicicleta mecânica com 12 minutos")
        void tarifaBicicletaMecanicaDozeMInutos() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(2.80, plano.calcularTarifa(12, bicicleta));
        }

        @Test
        @DisplayName("Caso 3 - calculando a tarifa de bicicleta elétrica com 10 minutos")
        void tarifaBicicletaEletricaDezMinutos() throws Exception {
            BicicletaEletrica bicicleta = BicicletaEletrica.criarBicicletaEletrica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(5.00, plano.calcularTarifa(10, bicicleta));
        }

        @Test
        @DisplayName("Caso 4 - calculando a tarifa de patinete elétrico com 10 minutos")
        void tarifaPatineteEletricoDezMinutos() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertEquals(7.00, plano.calcularTarifa(10, patinete));
        }
    }

    @Nested
    @DisplayName("PL83 - Validar método calcularTarifa com dados inválidos")
    class CalcularTarifaInvalido {

        @Test
        @DisplayName("Caso 1 - calculando a tarifa com tempo de uso negativo")
        void tarifaBicicletaMecanicaTempoNegativo() throws Exception {
            BicicletaMecanica bicicleta = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-1, bicicleta));
        }

        @Test
        @DisplayName("Caso 2 - calculando a tarifa com tempo de uso negativo")
        void tarifaPatineteEletricoTempoNegativo() throws Exception {
            PatineteEletrico patinete = PatineteEletrico.criarPatineteEletrico(criarEstacaoTeste());
            PlanoAvulso plano = PlanoAvulso.criarPlanoAvulso();

            assertThrows(IllegalArgumentException.class,
                    () -> plano.calcularTarifa(-30, patinete));
        }
    }
}
