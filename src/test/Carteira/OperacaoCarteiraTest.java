package test.Carteira;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.TipoOperacaoCarteira;
import model.Carteira;
import model.OperacaoCarteira;

class OperacaoCarteiraTest {

    private Carteira criarCarteiraSalva() {
        return Carteira.carregarCarteira(1, 0.00);
    }

    @Nested
    @DisplayName("PL124 - Validar construtor de criação de Operação de Carteira com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma operação com Carteira válida")
        void carteiraValida() {
            Carteira carteira = criarCarteiraSalva();
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(carteira,
                    TipoOperacaoCarteira.CREDITO, 10.00);

            assertSame(carteira, operacao.getCarteira());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoCredito() {
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00);

            assertEquals(TipoOperacaoCarteira.CREDITO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoDebito() {
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                    TipoOperacaoCarteira.DEBITO, 10.00);

            assertEquals(TipoOperacaoCarteira.DEBITO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Valor válido")
        void valorValido() {
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00);

            assertEquals(10.00, operacao.getValorOperacao());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Data e Hora válidas")
        void dataHoraValidas() {
            LocalDateTime antes = LocalDateTime.now();
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00);
            LocalDateTime depois = LocalDateTime.now();

            assertFalse(operacao.getDataOperacao().isBefore(antes));
            assertFalse(operacao.getDataOperacao().isAfter(depois));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação nova, ainda não salva")
        void operacaoNovaSemCodigo() {
            OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00);

            assertNull(operacao.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL125 - Validar construtor de criação de Operação de Carteira com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma operação com Carteira inválida")
        void carteiraInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoCarteira.criarOperacaoCarteira(null, TipoOperacaoCarteira.CREDITO, 10.00));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Carteira ainda não salva")
        void carteiraNaoSalva() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoCarteira.criarOperacaoCarteira(Carteira.criarCarteira(),
                            TipoOperacaoCarteira.CREDITO, 10.00));
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação inválido")
        void tipoOperacaoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(), null, 10.00));
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Valor inválido")
        void valorInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                            TipoOperacaoCarteira.CREDITO, -1.00));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Valor inválido")
        void valorInvalidoNegativoPequeno() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoCarteira.criarOperacaoCarteira(criarCarteiraSalva(),
                            TipoOperacaoCarteira.CREDITO, -0.01));
        }
    }

    private OperacaoCarteira carregarOperacaoCarteira(int codigo, Carteira carteira, TipoOperacaoCarteira tipoOperacao,
            double valorOperacao, LocalDateTime dataOperacao) {
        return OperacaoCarteira.carregarOperacaoCarteira(codigo, carteira, tipoOperacao, valorOperacao,
                dataOperacao);
    }

    @Nested
    @DisplayName("PL126 - Validar construtor de carregamento de Operação de Carteira do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(1, operacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Carteira válida")
        void carteiraValida() {
            Carteira carteira = criarCarteiraSalva();
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, carteira, TipoOperacaoCarteira.CREDITO, 10.00,
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertSame(carteira, operacao.getCarteira());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoCredito() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(TipoOperacaoCarteira.CREDITO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoDebito() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.DEBITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(TipoOperacaoCarteira.DEBITO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Valor válido")
        void valorValido() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(10.00, operacao.getValorOperacao());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação com Data e Hora válidas")
        void dataHoraValidas() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(LocalDateTime.of(2026, 11, 20, 14, 30), operacao.getDataOperacao());
        }
    }

    @Nested
    @DisplayName("PL127 - Validar construtor de carregamento de Operação de Carteira do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(0, criarCarteiraSalva(), TipoOperacaoCarteira.CREDITO, 10.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(-1, criarCarteiraSalva(), TipoOperacaoCarteira.CREDITO, 10.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmOperacaoCarregada() {
            OperacaoCarteira operacao = carregarOperacaoCarteira(1, criarCarteiraSalva(),
                    TipoOperacaoCarteira.CREDITO, 10.00, LocalDateTime.of(2026, 11, 20, 14, 30));
            assertThrows(IllegalArgumentException.class, () -> {
                operacao.setCodigo(2);
            });
            assertEquals(1, operacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Carteira inválida")
        void carteiraInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(1, null, TipoOperacaoCarteira.CREDITO, 10.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Carteira ainda não salva")
        void carteiraNaoSalva() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(1, Carteira.criarCarteira(), TipoOperacaoCarteira.CREDITO, 10.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação com Tipo de Operação inválido")
        void tipoOperacaoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(1, criarCarteiraSalva(), null, 10.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma operação com Valor inválido")
        void valorInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(1, criarCarteiraSalva(), TipoOperacaoCarteira.CREDITO, -1.00,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma operação com Data e Hora inválidas")
        void dataHoraInvalidas() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoCarteira(1, criarCarteiraSalva(), TipoOperacaoCarteira.CREDITO, 10.00,
                            null));
        }
    }
}
