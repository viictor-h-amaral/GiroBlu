package test.Planos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Plano;
import model.Veiculo;

class PlanoTest {

    private Plano criarPlano(String nome) {
        return new Plano(nome) {
            @Override
            public double calcularMensalidade() {
                return 0;
            }

            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    @Nested
    @DisplayName("PL74 - Validar construtor de criação de Plano com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano com Nome válido")
        void nomeValido() {
            Plano plano = criarPlano("Plano Teste");

            assertEquals("Plano Teste", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano novo, ainda não salvo")
        void planoNovoSemCodigo() {
            Plano plano = criarPlano("Plano Teste");

            assertNull(plano.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL75 - Validar construtor de criação de Plano com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlano(" "));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlano(null));
        }
    }

    private Plano carregarPlano(int codigo, String nome) {
        return new Plano(codigo, nome) {
            @Override
            public double calcularMensalidade() {
                return 0;
            }

            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    @Nested
    @DisplayName("PL76 - Validar construtor de carregamento de Plano do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Plano plano = carregarPlano(1, "Plano Teste");

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano com Nome válido")
        void nomeValido() {
            Plano plano = carregarPlano(1, "Plano Teste");

            assertEquals("Plano Teste", plano.getNome());
        }
    }

    @Nested
    @DisplayName("PL77 - Validar construtor de carregamento de Plano do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlano(0, "Plano Teste"));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlano(-1, "Plano Teste"));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            Plano plano = carregarPlano(1, "Plano Teste");
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlano(1, " "));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlano(1, null));
        }
    }
}