package test.Planos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Planos.PlanoGratuito;
import model.Veiculo;

class PlanoGratuitoTest {

    private PlanoGratuito criarPlanoGratuito(String nome) {
        return new PlanoGratuito(nome) {
            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    private PlanoGratuito carregarPlanoGratuito(int codigo, String nome) {
        return new PlanoGratuito(codigo, nome) {
            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    @Nested
    @DisplayName("PL139 - Validar construtor de criação de Plano Gratuito com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano gratuito com Nome válido")
        void nomeValido() {
            PlanoGratuito plano = criarPlanoGratuito("Plano Gratuito");

            assertEquals("Plano Gratuito", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano gratuito novo, ainda não salvo")
        void planoNovoSemCodigo() {
            PlanoGratuito plano = criarPlanoGratuito("Plano Gratuito");

            assertNull(plano.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL140 - Validar construtor de criação de Plano Gratuito com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano gratuito com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoGratuito(" "));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano gratuito com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoGratuito(null));
        }
    }

    @Nested
    @DisplayName("PL141 - Validar construtor de carregamento de Plano Gratuito do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            PlanoGratuito plano = carregarPlanoGratuito(1, "Plano Gratuito");

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano gratuito com Nome válido")
        void nomeValido() {
            PlanoGratuito plano = carregarPlanoGratuito(1, "Plano Gratuito");

            assertEquals("Plano Gratuito", plano.getNome());
        }
    }

    @Nested
    @DisplayName("PL142 - Validar construtor de carregamento de Plano Gratuito do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoGratuito(0, "Plano Gratuito"));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoGratuito(-1, "Plano Gratuito"));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            PlanoGratuito plano = carregarPlanoGratuito(1, "Plano Gratuito");
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano gratuito com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoGratuito(1, " "));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano gratuito com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoGratuito(1, null));
        }
    }

    @Nested
    @DisplayName("PL143 - Validar método calcularMensalidade com dados válidos")
    class CalcularMensalidade {

        @Test
        @DisplayName("Caso 1 - calculando a mensalidade do plano gratuito")
        void mensalidadeGratuita() {
            PlanoGratuito plano = criarPlanoGratuito("Plano Gratuito");

            assertEquals(0.00, plano.calcularMensalidade());
        }
    }
}
