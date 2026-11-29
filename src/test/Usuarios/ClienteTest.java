package test.Usuarios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Carteira;
import model.Cliente;
import model.Plano;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;

import exceptions.SaldoInsuficienteException;
import exceptions.ViagemEmAndamentoException;


class ClienteTest {

    private Cliente criarCliente(String nome, String email, Plano plano, String cpf) {
        return Cliente.criarCliente(nome, email, plano, cpf);
    }

    @Nested
    @DisplayName("PL58 - Validar construtor de criação de Novo Cliente com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um cliente com Nome válido")
        void nomeValido() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertEquals("Carla", cliente.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um cliente com Email válido")
        void emailValido() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertEquals("carla@email.com", cliente.getEmail());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um cliente com Plano válido")
        void planoValido() {
            PlanoAvulso plano = PlanoAvulso.carregarPlanoAvulso(1);
            Cliente cliente = criarCliente("Carla", "carla@email.com", plano, "123.456.789-00");

            assertSame(plano, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um cliente com CPF válido")
        void cpfValido() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertEquals("123.456.789-00", cliente.getCpf());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um cliente com Estado de Viagem válido")
        void estadoDeViagemValido() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertFalse(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL59 - Validar construtor de criação de Novo Cliente com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um cliente com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente(" ", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                            "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um cliente com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente(null, "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                            "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um cliente com Email inválido")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", " ", PlanoAvulso.carregarPlanoAvulso(1), "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um cliente com Email inválido")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", null, PlanoAvulso.carregarPlanoAvulso(1), "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um cliente com Email sem arroba")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", "carlaemail.com", PlanoAvulso.carregarPlanoAvulso(1),
                            "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um cliente com Plano inválido")
        void planoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", "carla@email.com", null, "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um cliente com Plano ainda não salvo")
        void planoNaoSalvo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", "carla@email.com", PlanoAvulso.criarPlanoAvulso(),
                            "123.456.789-00"));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um cliente com CPF inválido")
        void cpfInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), " "));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um cliente com CPF inválido")
        void cpfInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), null));
        }
    }

    private Cliente carregarCliente(int codigo, String nome, String email, Plano plano, boolean emViagem,
            String cpf, Carteira carteira) {
        return Cliente.carregarCliente(codigo, nome, email, plano, emViagem, cpf, carteira);
    }

    @Nested
    @DisplayName("PL60 - Validar construtor de carregamento de Cliente do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertEquals(1, cliente.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um cliente com Nome válido")
        void nomeValido() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertEquals("Carla", cliente.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um cliente com Email válido")
        void emailValido() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertEquals("carla@email.com", cliente.getEmail());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um cliente com Plano válido")
        void planoValido() {
            PlanoMensal plano = PlanoMensal.carregarPlanoMensal(2, 29.90);
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", plano, false, "123.456.789-00",
                    Carteira.carregarCarteira(1, 50.00));

            assertSame(plano, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um cliente com CPF válido")
        void cpfValido() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertEquals("123.456.789-00", cliente.getCpf());
        }

        @Test
        @DisplayName("Caso 6 - inserindo um cliente sem viagem em andamento")
        void clienteSemViagemEmAndamento() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 7 - inserindo um cliente com viagem em andamento")
        void clienteComViagemEmAndamento() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    true, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertTrue(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL61 - Validar construtor de carregamento de Cliente do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(0, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(-1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmClienteCarregado() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));
            assertThrows(IllegalArgumentException.class, () -> {
                cliente.setCodigo(2);
            });
            assertEquals(1, cliente.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um cliente com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, " ", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um cliente com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, null, "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um cliente com Email inválido")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", " ", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um cliente com Email inválido")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", null, PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um cliente com Email sem arroba")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carlaemail.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um cliente com Plano inválido")
        void planoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", null, false, "123.456.789-00",
                            Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 10 - inserindo um cliente com Plano ainda não salvo")
        void planoNaoSalvo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.criarPlanoAvulso(), false,
                            "123.456.789-00", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 11 - inserindo um cliente com CPF inválido")
        void cpfInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            " ", Carteira.carregarCarteira(1, 50.00)));
        }

        @Test
        @DisplayName("Caso 12 - inserindo um cliente com CPF inválido")
        void cpfInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            null, Carteira.carregarCarteira(1, 50.00)));
        }
    }

    @Nested
    @DisplayName("PL62 - Validar associação correta e integridade da carteira ao instanciar o cliente com dados válidos")
    class AssociacaoCarteiraValida {

        @Test
        @DisplayName("Caso 1 - criando um novo cliente")
        void novoClienteComCarteira() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertNotNull(cliente.getCarteira());
        }

        @Test
        @DisplayName("Caso 2 - criando um novo cliente com carteira zerada")
        void novoClienteComCarteiraZerada() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertEquals(0.00, cliente.getCarteira().getSaldo());
        }

        @Test
        @DisplayName("Caso 3 - criando um novo cliente com carteira ainda não salva")
        void novoClienteComCarteiraNaoSalva() {
            Cliente cliente = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");

            assertNull(cliente.getCarteira().getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - criando dois clientes novos")
        void doisClientesNovosComCarteirasDiferentes() {
            Cliente cliente1 = criarCliente("Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "123.456.789-00");
            Cliente cliente2 = criarCliente("Ana", "ana@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    "987.654.321-00");

            assertNotSame(cliente1.getCarteira(), cliente2.getCarteira());
        }

        @Test
        @DisplayName("Caso 5 - carregando um cliente com Carteira válida")
        void carregarClienteComCarteiraValida() {
            Carteira carteira = Carteira.carregarCarteira(1, 50.00);
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", carteira);

            assertSame(carteira, cliente.getCarteira());
            assertEquals(1, cliente.getCarteira().getCodigo());
        }

        @Test
        @DisplayName("Caso 6 - carregando um cliente com Carteira de saldo positivo")
        void carregarClienteComCarteiraSaldoPositivo() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 50.00));

            assertEquals(50.00, cliente.getCarteira().getSaldo());
        }

        @Test
        @DisplayName("Caso 7 - carregando um cliente com Carteira de saldo negativo")
        void carregarClienteComCarteiraSaldoNegativo() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, -3.00));

            assertEquals(-3.00, cliente.getCarteira().getSaldo());
        }
    }

    @Nested
    @DisplayName("PL63 - Validar associação correta e integridade da carteira ao instanciar o cliente com dados inválidos")
    class AssociacaoCarteiraInvalida {

        @Test
        @DisplayName("Caso 1 - carregando um cliente com Carteira inválida")
        void carteiraInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", null));
        }

        @Test
        @DisplayName("Caso 2 - carregando um cliente com Carteira ainda não salva")
        void carteiraNaoSalva() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), false,
                            "123.456.789-00", Carteira.criarCarteira()));
        }
    }

    @Nested
    @DisplayName("PL64 - Validar método liberarParaViagem com dados válidos")
    class LiberarParaViagemValido {

        @Test
        @DisplayName("Caso 1 - Cliente sem viagem em andamento e com saldo acima do mínimo")
        void clienteSemViagemComSaldoAcimaDoMinimo() throws Exception {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            cliente.liberarParaViagem();

            assertTrue(cliente.isEmViagem());
            assertEquals(10.00, cliente.getCarteira().getSaldo());
        }

        @Test
        @DisplayName("Caso 2 - Cliente sem viagem em andamento e com saldo exatamente no mínimo")
        void clienteSemViagemComSaldoExatamenteNoMinimo() throws Exception {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 5.00));

            cliente.liberarParaViagem();

            assertTrue(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL65 - Validar método liberarParaViagem com dados inválidos")
    class LiberarParaViagemInvalido {

        @Test
        @DisplayName("Caso 1 - Cliente com viagem em andamento")
        void clienteComViagemEmAndamento() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    true, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            assertThrows(ViagemEmAndamentoException.class,
                    () -> cliente.liberarParaViagem());

            assertTrue(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 2 - Cliente com saldo logo abaixo do mínimo")
        void clienteComSaldoLogoAbaixoDoMinimo() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 4.99));

            assertThrows(SaldoInsuficienteException.class,
                    () -> cliente.liberarParaViagem());

            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 3 - Cliente com saldo zerado")
        void clienteComSaldoZerado() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 0.00));

            assertThrows(SaldoInsuficienteException.class,
                    () -> cliente.liberarParaViagem());

            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 4 - Cliente com saldo negativo")
        void clienteComSaldoNegativo() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, -2.50));

            assertThrows(SaldoInsuficienteException.class,
                    () -> cliente.liberarParaViagem());

            assertFalse(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL66 - Validar método finalizarViagem com dados válidos")
    class FinalizarViagemValido {

        @Test
        @DisplayName("Caso 1 - Cliente carregado com viagem em andamento")
        void clienteComViagemEmAndamento() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    true, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            cliente.finalizarViagem();

            assertFalse(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL67 - Validar método finalizarViagem com dados inválidos")
    class FinalizarViagemInvalido {

        @Test
        @DisplayName("Caso 1 - Cliente sem viagem em andamento")
        void clienteSemViagemEmAndamento() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            assertThrows(IllegalStateException.class,
                    () -> cliente.finalizarViagem());

            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 2 - Cliente que já finalizou a viagem")
        void clienteQueJaFinalizouAViagem() throws Exception {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    true, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            cliente.finalizarViagem();

            assertThrows(IllegalStateException.class,
                    () -> cliente.finalizarViagem());

            assertFalse(cliente.isEmViagem());
        }
    }

    @Nested
    @DisplayName("PL68 - Validar método atualizarPlano com dados válidos")
    class AtualizarPlanoValido {

        @Test
        @DisplayName("Caso 1 - Cliente com PlanoAvulso trocando para PlanoMensal")
        void trocarAvulsoParaMensal() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));
            PlanoMensal planoMensal = PlanoMensal.carregarPlanoMensal(2, 29.90);

            cliente.atualizarPlano(planoMensal);

            assertSame(planoMensal, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 2 - Cliente com PlanoAvulso trocando para PlanoUniversitario")
        void trocarAvulsoParaUniversitario() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));
            PlanoUniversitario planoUniversitario = PlanoUniversitario.carregarPlanoUniversitario(3, "FURB", 123456);

            cliente.atualizarPlano(planoUniversitario);

            assertSame(planoUniversitario, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 3 - Cliente com PlanoMensal voltando para PlanoAvulso")
        void trocarMensalParaAvulso() {
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", PlanoMensal.carregarPlanoMensal(2, 29.90),
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));
            PlanoAvulso planoAvulso = PlanoAvulso.carregarPlanoAvulso(1);

            cliente.atualizarPlano(planoAvulso);

            assertSame(planoAvulso, cliente.getPlano());
        }
    }

    @Nested
    @DisplayName("PL69 - Validar método atualizarPlano com dados inválidos")
    class AtualizarPlanoInvalido {

        @Test
        @DisplayName("Caso 1 - Cliente atualizando para um Plano inválido")
        void planoNull() {
            PlanoAvulso planoAtual = PlanoAvulso.carregarPlanoAvulso(1);
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", planoAtual,
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            assertThrows(IllegalArgumentException.class,
                    () -> cliente.atualizarPlano(null));

            assertSame(planoAtual, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 2 - Cliente atualizando para um Plano ainda não salvo")
        void planoNaoSalvo() {
            PlanoAvulso planoAtual = PlanoAvulso.carregarPlanoAvulso(1);
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", planoAtual,
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            assertThrows(IllegalArgumentException.class,
                    () -> cliente.atualizarPlano(PlanoAvulso.criarPlanoAvulso()));

            assertSame(planoAtual, cliente.getPlano());
        }

        @Test
        @DisplayName("Caso 3 - Cliente atualizando para o próprio Plano atual")
        void planoIgualAoAtual() {
            PlanoAvulso planoAtual = PlanoAvulso.carregarPlanoAvulso(1);
            Cliente cliente = carregarCliente(1, "Carla", "carla@email.com", planoAtual,
                    false, "123.456.789-00", Carteira.carregarCarteira(1, 10.00));

            assertThrows(IllegalArgumentException.class,
                    () -> cliente.atualizarPlano(planoAtual));

            assertSame(planoAtual, cliente.getPlano());
        }
    }
}