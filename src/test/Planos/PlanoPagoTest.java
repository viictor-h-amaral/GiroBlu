package test.Planos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Veiculo;
import model.Planos.PlanoPago;


class PlanoPagoTest {

    private PlanoPago criarPlanoPago(String nome, double precoMensal) {
        return new PlanoPago(nome, precoMensal) {
            @Override
            public double calcularMensalidade() {
                return getPrecoMensal();
            }

            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    @Nested
    @DisplayName("PL84 - Validar construtor de criação de Plano Pago com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano pago com Nome válido")
        void nomeValido() {
            PlanoPago plano = criarPlanoPago("Plano Teste", 29.90);

            assertEquals("Plano Teste", plano.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano pago com Preço Mensal válido")
        void precoMensalValido() {
            PlanoPago plano = criarPlanoPago("Plano Teste", 29.90);

            assertEquals(29.90, plano.getPrecoMensal());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano pago com Preço Mensal válido (limite mínimo)")
        void precoMensalValidoLimiteMinimo() {
            PlanoPago plano = criarPlanoPago("Plano Teste", 0.01);

            assertEquals(0.01, plano.getPrecoMensal());
        }
    }

    @Nested
    @DisplayName("PL85 - Validar construtor de criação de Plano Pago com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um plano pago com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoPago(" ", 29.90));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano pago com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoPago(null, 29.90));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano pago com Preço Mensal inválido")
        void precoMensalInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoPago("Plano Teste", 0));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano pago com Preço Mensal inválido")
        void precoMensalInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarPlanoPago("Plano Teste", -29.90));
        }
    }

    private PlanoPago carregarPlanoPago(int codigo, String nome, double precoMensal) {
        return new PlanoPago(codigo, nome, precoMensal) {
            @Override
            public double calcularMensalidade() {
                return getPrecoMensal();
            }

            @Override
            public double calcularTarifa(int minutos, Veiculo veiculo) {
                return 0;
            }
        };
    }

    @Nested
    @DisplayName("PL86 - Validar construtor de carregamento de Plano Pago do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            PlanoPago plano = carregarPlanoPago(1, "Plano Teste", 29.90);

            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um plano pago com Nome válido")
        void nomeValido() {
            PlanoPago plano = carregarPlanoPago(1, "Plano Teste", 29.90);

            assertEquals("Plano Teste", plano.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um plano pago com Preço Mensal válido")
        void precoMensalValido() {
            PlanoPago plano = carregarPlanoPago(1, "Plano Teste", 29.90);

            assertEquals(29.90, plano.getPrecoMensal());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano pago com Preço Mensal válido (limite mínimo)")
        void precoMensalValidoLimiteMinimo() {
            PlanoPago plano = carregarPlanoPago(1, "Plano Teste", 0.01);

            assertEquals(0.01, plano.getPrecoMensal());
        }
    }

    @Nested
    @DisplayName("PL87 - Validar construtor de carregamento de Plano Pago do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(0, "Plano Teste", 29.90));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(-1, "Plano Teste", 29.90));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmPlanoCarregado() {
            PlanoPago plano = carregarPlanoPago(1, "Plano Teste", 29.90);
            assertThrows(IllegalArgumentException.class, () -> {
                plano.setCodigo(2);
            });
            assertEquals(1, plano.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um plano pago com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(1, " ", 29.90));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um plano pago com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(1, null, 29.90));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um plano pago com Preço Mensal inválido")
        void precoMensalInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(1, "Plano Teste", 0));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um plano pago com Preço Mensal inválido")
        void precoMensalInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarPlanoPago(1, "Plano Teste", -29.90));
        }
    }
}