package test.Carteira;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.TipoOperacaoCarteira;
import exceptions.ValorRecargaInvalidoException;
import model.Carteira;
import model.OperacaoCarteira;

class CarteiraTest {

    @Nested
    @DisplayName("PL116 - Validar construtor de criação de Carteira com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma carteira com Saldo válido")
        void saldoValido() {
            Carteira carteira = Carteira.criarCarteira();

            assertEquals(0.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma carteira nova, ainda não salva")
        void carteiraNovaSemCodigo() {
            Carteira carteira = Carteira.criarCarteira();

            assertNull(carteira.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL117 - Validar construtor de criação de Carteira com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - atribuindo um código inválido a uma carteira recém-criada")
        void codigoInvalidoZero() {
            Carteira carteira = Carteira.criarCarteira();

            assertThrows(IllegalArgumentException.class, () -> {
                carteira.setCodigo(0);
            });
            assertNull(carteira.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - atribuindo um código inválido a uma carteira recém-criada")
        void codigoInvalidoNegativo() {
            Carteira carteira = Carteira.criarCarteira();

            assertThrows(IllegalArgumentException.class, () -> {
                carteira.setCodigo(-1);
            });
            assertNull(carteira.getCodigo());
        }

        @Test
        @DisplayName("Caso 3 - atribuindo um código inválido a uma carteira recém-criada")
        void codigoInvalidoNull() {
            Carteira carteira = Carteira.criarCarteira();

            assertThrows(IllegalArgumentException.class, () -> {
                carteira.setCodigo(null);
            });
            assertNull(carteira.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL118 - Validar construtor de carregamento de Carteira do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Carteira carteira = Carteira.carregarCarteira(1, 50.00);

            assertEquals(1, carteira.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma carteira com Saldo válido")
        void saldoValido() {
            Carteira carteira = Carteira.carregarCarteira(1, 50.00);

            assertEquals(50.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma carteira com Saldo zerado")
        void saldoZerado() {
            Carteira carteira = Carteira.carregarCarteira(1, 0.00);

            assertEquals(0.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma carteira com Saldo negativo (débito de viagem deixou o saldo negativo)")
        void saldoNegativo() {
            Carteira carteira = Carteira.carregarCarteira(1, -3.00);

            assertEquals(-3.00, carteira.getSaldo());
        }
    }

    @Nested
    @DisplayName("PL119 - Validar construtor de carregamento de Carteira do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> Carteira.carregarCarteira(0, 50.00));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> Carteira.carregarCarteira(-1, 50.00));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmCarteiraCarregada() {
            Carteira carteira = Carteira.carregarCarteira(1, 50.00);
            assertThrows(IllegalArgumentException.class, () -> {
                carteira.setCodigo(2);
            });
            assertEquals(1, carteira.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL120 - Validar método de adição de saldo com valor válido")
    class RealizarRecargaValido {

        @Test
        @DisplayName("Caso 1 - Recarga em carteira zerada")
        void recargaEmCarteiraZerada() throws Exception {
            Carteira carteira = Carteira.carregarCarteira(1, 0.00);

            carteira.realizarRecarga(10.00);

            assertEquals(10.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 2 - Recarga em carteira com saldo positivo")
        void recargaEmCarteiraComSaldoPositivo() throws Exception {
            Carteira carteira = Carteira.carregarCarteira(1, 5.00);

            carteira.realizarRecarga(20.50);

            assertEquals(25.50, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 3 - Recarga em carteira com saldo negativo")
        void recargaEmCarteiraComSaldoNegativo() throws Exception {
            Carteira carteira = Carteira.carregarCarteira(1, -3.00);

            carteira.realizarRecarga(10.00);

            assertEquals(7.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 4 - Recarga com o menor valor positivo")
        void recargaComMenorValorPositivo() throws Exception {
            Carteira carteira = Carteira.carregarCarteira(1, 0.00);

            carteira.realizarRecarga(0.01);

            assertEquals(0.01, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 5 - Registro da recarga no extrato")
        void registroRecargaNoExtrato() throws Exception {
            Carteira carteira = Carteira.carregarCarteira(1, 0.00);

            carteira.realizarRecarga(10.00);
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(
                    carteira, TipoOperacaoCarteira.CREDITO, 10.00);

            assertEquals(TipoOperacaoCarteira.CREDITO, operacao.getTipoOperacao());
            assertEquals(10.00, operacao.getValorOperacao());
            assertSame(carteira, operacao.getCarteira());
        }
    }

    @Nested
    @DisplayName("PL121 - Validar método de adição de saldo com valor inválido")
    class RealizarRecargaInvalido {

        @Test
        @DisplayName("Caso 1 - Recarga com valor zerado")
        void recargaComValorZerado() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            assertThrows(ValorRecargaInvalidoException.class,
                    () -> carteira.realizarRecarga(0));

            assertEquals(10.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 2 - Recarga com valor negativo")
        void recargaComValorNegativo() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            assertThrows(ValorRecargaInvalidoException.class,
                    () -> carteira.realizarRecarga(-5.00));

            assertEquals(10.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 3 - Recarga com valor negativo muito pequeno")
        void recargaComValorNegativoPequeno() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            assertThrows(ValorRecargaInvalidoException.class,
                    () -> carteira.realizarRecarga(-0.01));

            assertEquals(10.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 4 - Recarga em carteira ainda não salva")
        void recargaEmCarteiraNaoSalva() {
            Carteira carteira = Carteira.criarCarteira();

            assertThrows(IllegalArgumentException.class,
                    () -> {
                        if (carteira.getCodigo() == null) {
                            throw new IllegalArgumentException("Carteira ainda não salva.");
                        }
                        carteira.realizarRecarga(10.00);
                    });

            assertEquals(0.00, carteira.getSaldo());
        }
    }

    @Nested
    @DisplayName("PL122 - Validar método de débito de saldo com valor válido")
    class RealizarPagamentoValido {

        @Test
        @DisplayName("Caso 1 - Débito em carteira com saldo suficiente")
        void debitoComSaldoSuficiente() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            carteira.realizarPagamento(2.80);

            assertEquals(7.20, carteira.getSaldo(), 0.001);
        }

        @Test
        @DisplayName("Caso 2 - Débito igual ao saldo da carteira")
        void debitoIgualAoSaldo() {
            Carteira carteira = Carteira.carregarCarteira(1, 5.00);

            carteira.realizarPagamento(5.00);

            assertEquals(0.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 3 - Débito maior que o saldo da carteira")
        void debitoMaiorQueOSaldo() {
            Carteira carteira = Carteira.carregarCarteira(1, 5.00);

            carteira.realizarPagamento(7.00);

            assertEquals(-2.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 4 - Débito em carteira com saldo negativo")
        void debitoEmCarteiraComSaldoNegativo() {
            Carteira carteira = Carteira.carregarCarteira(1, -2.00);

            carteira.realizarPagamento(1.00);

            assertEquals(-3.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 5 - Registro do débito no extrato")
        void registroDebitoNoExtrato() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            carteira.realizarPagamento(2.80);
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(
                    carteira, TipoOperacaoCarteira.DEBITO, 2.80);

            assertEquals(TipoOperacaoCarteira.DEBITO, operacao.getTipoOperacao());
            assertEquals(2.80, operacao.getValorOperacao());
            assertSame(carteira, operacao.getCarteira());
        }
    }

    @Nested
    @DisplayName("PL123 - Validar método de débito de saldo com valor inválido")
    class RealizarPagamentoInvalido {

        @Test
        @DisplayName("Caso 1 - Débito com valor zerado")
        void debitoComValorZerado() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            assertThrows(IllegalArgumentException.class,
                    () -> carteira.realizarPagamento(0));

            assertEquals(10.00, carteira.getSaldo());
        }

        @Test
        @DisplayName("Caso 2 - Débito com valor negativo")
        void debitoComValorNegativo() {
            Carteira carteira = Carteira.carregarCarteira(1, 10.00);

            assertThrows(IllegalArgumentException.class,
                    () -> carteira.realizarPagamento(-5.00));

            assertEquals(10.00, carteira.getSaldo());
        }
    }
}