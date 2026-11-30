package test.Viagem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import exceptions.BateriaInsuficienteException;
import exceptions.EstacaoLotadaException;
import exceptions.PeriodoInvalidoException;
import exceptions.SaldoInsuficienteException;
import exceptions.VeiculoIndisponivelException;
import exceptions.VeiculoNaoEmViagemException;
import exceptions.ViagemEmAndamentoException;
import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.Carteira;
import model.Cliente;
import model.Estacao;
import model.PatineteEletrico;
import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;
import model.Veiculo;
import model.Viagem;


class ViagemTest {

    private Estacao criarEstacaoSalva() {
        return Estacao.carregarEstacao(1, "teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Veiculo criarVeiculoSalvo(Estacao estacao) throws EstacaoLotadaException {
        Veiculo veiculo = BicicletaMecanica.criarBicicletaMecanica(estacao);
        veiculo.setCodigo(1);
        return veiculo;
    }

    private Cliente criarClienteSalvo(double saldo, boolean emViagem) {
        return Cliente.carregarCliente(1, "Carla", "carla@email.com", PlanoAvulso.carregarPlanoAvulso(1), emViagem,
                "123.456.789-00", Carteira.carregarCarteira(1, saldo));
    }

    @Nested
    @DisplayName("PL128 - Validar construtor de criação de Viagem com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma viagem com Veículo válido")
        void veiculoValido() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            assertSame(veiculo, viagem.getVeiculo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma viagem com Estação de Origem válida")
        void estacaoOrigemValida() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), criarVeiculoSalvo(estacao));

            assertSame(estacao, viagem.getEstacaoOrigem());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma viagem com Data e Hora de Início válidas")
        void dataHoraInicioValidas() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            LocalDateTime antes = LocalDateTime.now();
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);
            LocalDateTime depois = LocalDateTime.now();

            assertFalse(viagem.getDataHoraInicio().isBefore(antes));
            assertFalse(viagem.getDataHoraInicio().isAfter(depois));
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma viagem nova, em andamento")
        void viagemNovaEmAndamento() throws Exception {
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false),
                    criarVeiculoSalvo(criarEstacaoSalva()));

            assertNull(viagem.getDataHoraFinal());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma viagem com Viajante com saldo exatamente no mínimo")
        void viajanteComSaldoExatamenteNoMinimo() throws Exception {
            Cliente cliente = criarClienteSalvo(5.00, false);
            Viagem viagem = Viagem.criarViagem(cliente, criarVeiculoSalvo(criarEstacaoSalva()));

            assertSame(cliente, viagem.getViajante());
        }

        @Test
        @DisplayName("Caso 6 - veículo liberado ao criar a viagem")
        void veiculoLiberadoAoCriarViagem() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
            assertFalse(estacao.getVeiculos().contains(veiculo));
        }

        @Test
        @DisplayName("Caso 7 - cliente liberado ao criar a viagem")
        void clienteLiberadoAoCriarViagem() throws Exception {
            Cliente cliente = criarClienteSalvo(10.00, false);
            Viagem.criarViagem(cliente, criarVeiculoSalvo(criarEstacaoSalva()));

            assertTrue(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma viagem nova, ainda não salva")
        void viagemNovaSemCodigo() throws Exception {
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false),
                    criarVeiculoSalvo(criarEstacaoSalva()));

            assertNull(viagem.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL129 - Validar construtor de criação de Viagem com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma viagem com Viajante inválido")
        void viajanteInvalido() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());

            assertThrows(IllegalArgumentException.class,
                    () -> Viagem.criarViagem(null, veiculo));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma viagem com Viajante ainda não salvo")
        void viajanteNaoSalvo() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Cliente viajanteNaoSalvo = Cliente.criarCliente("Carla", "carla@email.com",
                    PlanoAvulso.carregarPlanoAvulso(1), "123.456.789-00");

            assertThrows(IllegalArgumentException.class,
                    () -> Viagem.criarViagem(viajanteNaoSalvo, veiculo));
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma viagem com Veículo inválido")
        void veiculoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> Viagem.criarViagem(criarClienteSalvo(10.00, false), null));
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma viagem com Veículo ainda não salvo")
        void veiculoNaoSalvo() throws Exception {
            Veiculo veiculoNaoSalvo = BicicletaMecanica.criarBicicletaMecanica(criarEstacaoSalva());

            assertThrows(IllegalArgumentException.class,
                    () -> Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculoNaoSalvo));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma viagem com Viajante que já tem viagem em andamento")
        void viajanteComViagemEmAndamento() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Cliente cliente = criarClienteSalvo(10.00, true);

            assertThrows(ViagemEmAndamentoException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma viagem com Viajante com saldo logo abaixo do mínimo")
        void viajanteComSaldoLogoAbaixoDoMinimo() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Cliente cliente = criarClienteSalvo(4.99, false);

            assertThrows(SaldoInsuficienteException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma viagem com Viajante sem saldo")
        void viajanteSemSaldo() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Cliente cliente = criarClienteSalvo(0.00, false);

            assertThrows(SaldoInsuficienteException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma viagem com Viajante com saldo negativo")
        void viajanteComSaldoNegativo() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Cliente cliente = criarClienteSalvo(-2.00, false);

            assertThrows(SaldoInsuficienteException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma viagem com Veículo em manutenção")
        void veiculoEmManutencao() throws EstacaoLotadaException {
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, criarEstacaoSalva(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);
            Cliente cliente = criarClienteSalvo(10.00, false);

            assertThrows(VeiculoIndisponivelException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma viagem com Veículo em uso")
        void veiculoEmUso() throws EstacaoLotadaException {
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_VIAGEM);
            Cliente cliente = criarClienteSalvo(10.00, false);

            assertThrows(VeiculoIndisponivelException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 11 - inserindo uma viagem com Veículo elétrico sem carga suficiente")
        void veiculoEletricoSemCargaSuficiente() throws EstacaoLotadaException {
            Veiculo veiculo = BicicletaEletrica.carregarBicicletaEletrica(1, 19, criarEstacaoSalva(),
                    EstadoAtualVeiculo.DISPONIVEL);
            Cliente cliente = criarClienteSalvo(10.00, false);

            assertThrows(BateriaInsuficienteException.class,
                    () -> Viagem.criarViagem(cliente, veiculo));
            assertFalse(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 12 - inserindo uma viagem com Veículo em Estação ainda não salva")
        void veiculoEmEstacaoNaoSalva() throws Exception {
            Estacao estacaoNaoSalva = Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann",
                    100);
            Veiculo veiculo = criarVeiculoSalvo(estacaoNaoSalva);

            assertThrows(IllegalArgumentException.class,
                    () -> Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }
    }

    private Viagem carregarViagem(int codigo, Cliente viajante, Veiculo veiculo, Estacao estacaoOrigem,
            LocalDateTime dataHoraInicio, LocalDateTime dataHoraFinal) throws PeriodoInvalidoException {
        return Viagem.carregarViagem(codigo, viajante, veiculo, estacaoOrigem, dataHoraInicio, dataHoraFinal);
    }

    @Nested
    @DisplayName("PL130 - Validar construtor de carregamento de Viagem do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertEquals(1, viagem.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma viagem com Viajante válido")
        void viajanteValido() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Cliente cliente = criarClienteSalvo(10.00, true);
            Viagem viagem = carregarViagem(1, cliente, criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertSame(cliente, viagem.getViajante());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma viagem com Veículo válido")
        void veiculoValido() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertSame(veiculo, viagem.getVeiculo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma viagem com Estação de Origem válida")
        void estacaoOrigemValida() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertSame(estacao, viagem.getEstacaoOrigem());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma viagem com Data e Hora de Início válidas")
        void dataHoraInicioValidas() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertEquals(LocalDateTime.of(2026, 11, 20, 10, 0), viagem.getDataHoraInicio());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma viagem com Data e Hora Final válidas")
        void dataHoraFinalValidas() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));

            assertEquals(LocalDateTime.of(2026, 11, 20, 10, 30), viagem.getDataHoraFinal());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma viagem em andamento")
        void viagemEmAndamento() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), null);

            assertNull(viagem.getDataHoraFinal());
        }
    }

    @Nested
    @DisplayName("PL131 - Validar construtor de carregamento de Viagem do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(0, criarClienteSalvo(10.00, true), veiculo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(-1, criarClienteSalvo(10.00, true), veiculo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        // Caso 3 do plano (codigo = null) não é aplicável: carregarViagem recebe o código como int primitivo,
        // então não é possível passar null.

        @Test
        @DisplayName("Caso 4 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmViagemCarregada() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Viagem viagem = carregarViagem(1, criarClienteSalvo(10.00, true), criarVeiculoSalvo(estacao), estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30));
            assertThrows(IllegalArgumentException.class, () -> {
                viagem.setCodigo(2);
            });
            assertEquals(1, viagem.getCodigo());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma viagem com Viajante inválido")
        void viajanteInvalido() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, null, veiculo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma viagem com Viajante ainda não salvo")
        void viajanteNaoSalvo() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Cliente viajanteNaoSalvo = Cliente.criarCliente("Carla", "carla@email.com",
                    PlanoAvulso.carregarPlanoAvulso(1), "123.456.789-00");

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, viajanteNaoSalvo, veiculo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma viagem com Veículo inválido")
        void veiculoInvalido() {
            Estacao estacao = criarEstacaoSalva();

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), null, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma viagem com Veículo ainda não salvo")
        void veiculoNaoSalvo() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculoNaoSalvo = BicicletaMecanica.criarBicicletaMecanica(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), veiculoNaoSalvo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma viagem com Estação de Origem inválida")
        void estacaoOrigemInvalida() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, null,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma viagem com Estação de Origem ainda não salva")
        void estacaoOrigemNaoSalva() throws Exception {
            Veiculo veiculo = criarVeiculoSalvo(criarEstacaoSalva());
            Estacao estacaoNaoSalva = Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann",
                    100);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacaoNaoSalva,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 11 - inserindo uma viagem com Data e Hora de Início inválidas")
        void dataHoraInicioInvalidas() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao, null,
                            LocalDateTime.of(2026, 11, 20, 10, 30)));
        }

        @Test
        @DisplayName("Caso 12 - inserindo uma viagem com Data e Hora Final anterior ao início")
        void dataHoraFinalAnteriorAoInicio() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertThrows(PeriodoInvalidoException.class,
                    () -> carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                            LocalDateTime.of(2026, 11, 20, 10, 0), LocalDateTime.of(2026, 11, 20, 9, 59)));
        }


    }

    private Cliente criarClienteSalvoComPlano(double saldo, boolean emViagem, model.Plano plano) {
        return Cliente.carregarCliente(1, "Carla", "carla@email.com", plano, emViagem,
                "123.456.789-00", Carteira.carregarCarteira(1, saldo));
    }

    @Nested
    @DisplayName("PL132 - Validar método de encerramento de viagem com dados válidos")
    class EncerrarViagemValido {

        @Test
        @DisplayName("Caso 1 - Encerrando a viagem de uma bicicleta mecânica em estação com vaga livre")
        void veiculoRetornaDisponivelNaEstacaoDestino() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            viagem.finalizarViagem(estacaoDestino);

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
            assertEquals(estacaoDestino, veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - Encerrando a viagem em estação com vaga livre")
        void veiculoAdicionadoNaEstacaoDestino() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            viagem.finalizarViagem(estacaoDestino);

            assertTrue(estacaoDestino.getVeiculos().contains(veiculo));
        }

        @Test
        @DisplayName("Caso 3 - Encerrando a viagem em andamento")
        void dataHoraFinalPreenchida() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);
            LocalDateTime antes = LocalDateTime.now();

            viagem.finalizarViagem(estacaoDestino);

            assertTrue(!viagem.getDataHoraFinal().isBefore(antes));
        }

        @Test
        @DisplayName("Caso 4 - Encerrando a viagem em estação diferente da origem")
        void veiculoNaEstacaoDestinoDiferenteDaOrigem() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            viagem.finalizarViagem(estacaoDestino);

            assertEquals(estacaoDestino, veiculo.getEstacao());
            assertTrue(estacaoDestino.getVeiculos().contains(veiculo));
        }

        @Test
        @DisplayName("Caso 5 - Encerrando a viagem em estação com apenas uma vaga livre")
        void estacaoDestinoFicaLotadaAposEncerramento() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 2, "SC", "Blumenau", "Rua X", 1);
            BicicletaMecanica.criarBicicletaMecanica(estacaoDestino).setCodigo(10);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);

            viagem.finalizarViagem(estacaoDestino);

            assertTrue(estacaoDestino.getVeiculos().contains(veiculo));
            assertTrue(estacaoDestino.isLotada());
        }

        @Test
        @DisplayName("Caso 6 - Encerrando a viagem de bicicleta elétrica")
        void bicicletaEletricaCalculaBateria() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 80, estacaoOrigem,
                    EstadoAtualVeiculo.EM_VIAGEM);
            Viagem viagemCarregada = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), bicicleta,
                    estacaoOrigem,
                    LocalDateTime.now().minusMinutes(25), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(55, bicicleta.getBateria());
        }

        @Test
        @DisplayName("Caso 7 - Encerrando a viagem de patinete elétrico")
        void patineteEletricoCalculaBateria() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 60, estacaoOrigem,
                    EstadoAtualVeiculo.EM_VIAGEM);
            Viagem viagemCarregada = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), patinete,
                    estacaoOrigem,
                    LocalDateTime.now().minusMinutes(20), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(20, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 8 - Encerrando a viagem de patinete elétrico com bateria cheia")
        void patineteEletricoComBateriaCheia() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, estacaoOrigem,
                    EstadoAtualVeiculo.EM_VIAGEM);
            Viagem viagemCarregada = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), patinete,
                    estacaoOrigem,
                    LocalDateTime.now().minusMinutes(10), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(80, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 9 - Encerrando a viagem com consumo maior que a bateria")
        void consumoMaiorQueABateria() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 30, estacaoOrigem,
                    EstadoAtualVeiculo.EM_VIAGEM);
            Viagem viagemCarregada = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), patinete,
                    estacaoOrigem,
                    LocalDateTime.now().minusMinutes(20), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(0, patinete.getBateria());
        }

        @Test
        @DisplayName("Caso 10 - Encerrando a viagem de cliente do Plano Avulso")
        void debitaSaldoPlanoAvulso() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(
                    1, estacaoOrigem, EstadoAtualVeiculo.EM_VIAGEM);
            Viagem viagemCarregada = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true, PlanoAvulso.carregarPlanoAvulso(1)),
                    veiculo, estacaoOrigem,
                    LocalDateTime.now().minusMinutes(12), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(2.80, viagemCarregada.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 11 - Encerrando a viagem com saldo que fica negativo")
        void saldoFicaNegativo() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, estacaoOrigem,
                    EstadoAtualVeiculo.EM_VIAGEM);
            Cliente cliente = criarClienteSalvoComPlano(5.00, true,
                    PlanoUniversitario.carregarPlanoUniversitario(3, "FURB", 123456));
            Viagem viagemCarregada = Viagem.carregarViagem(1, cliente, patinete, estacaoOrigem,
                    LocalDateTime.now().minusMinutes(10), null);

            viagemCarregada.finalizarViagem(estacaoDestino);
            cliente.getCarteira().realizarPagamento(viagemCarregada.calcularValorViagem());

            assertEquals(-2.00, cliente.getCarteira().getSaldo(), 0.001);
        }

        @Test
        @DisplayName("Caso 12 - Encerrando a viagem sem cobrança (Plano Mensal dentro da franquia)")
        void semCobrancaPlanoMensal() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(
                    1, estacaoOrigem, EstadoAtualVeiculo.EM_VIAGEM);
            Cliente cliente = criarClienteSalvoComPlano(10.00, true,
                    PlanoMensal.carregarPlanoMensal(2, 29.90));
            Viagem viagemCarregada = Viagem.carregarViagem(1, cliente, veiculo, estacaoOrigem,
                    LocalDateTime.now().minusMinutes(10), null);

            viagemCarregada.finalizarViagem(estacaoDestino);

            assertEquals(0.00, viagemCarregada.calcularValorViagem());
            assertEquals(10.00, cliente.getCarteira().getSaldo());
        }
    }

    @Nested
    @DisplayName("PL133 - Validar método de encerramento de viagem com dados inválidos")
    class EncerrarViagemInvalido {

        @Test
        @DisplayName("Caso 1 - Encerrando a viagem em estação lotada")
        void estacaoDestinoLotada() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 1, "SC", "Blumenau", "Rua X", 1);
            BicicletaMecanica.criarBicicletaMecanica(estacaoDestino).setCodigo(10);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Cliente cliente = criarClienteSalvo(10.00, false);
            Viagem viagem = Viagem.criarViagem(cliente, veiculo);

            assertThrows(EstacaoLotadaException.class,
                    () -> viagem.finalizarViagem(estacaoDestino));

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertTrue(cliente.isEmViagem());
        }

        @Test
        @DisplayName("Caso 2 - Encerrando a viagem de um veículo que não está em viagem")
        void veiculoNaoEstaEmViagem() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), null);

            assertThrows(VeiculoNaoEmViagemException.class,
                    () -> viagem.finalizarViagem(estacao));

            assertNull(viagem.getDataHoraFinal());
        }

        @Test
        @DisplayName("Caso 3 - Encerrando uma viagem que já foi encerrada")
        void viagemJaEncerrada() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Viagem viagem = Viagem.criarViagem(criarClienteSalvo(10.00, false), veiculo);
            viagem.finalizarViagem(estacaoDestino);
            LocalDateTime primeiroEncerramento = viagem.getDataHoraFinal();

            assertThrows(VeiculoNaoEmViagemException.class,
                    () -> viagem.finalizarViagem(estacaoDestino));

            assertEquals(primeiroEncerramento, viagem.getDataHoraFinal());
        }

        @Test
        @DisplayName("Caso 4 - Encerrando a viagem de um cliente que não está em viagem")
        void clienteNaoEstaEmViagem() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 10, "SC", "Blumenau", "Rua X", 1);
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_VIAGEM);
            Cliente cliente = criarClienteSalvo(10.00, false);
            Viagem viagem = Viagem.carregarViagem(1, cliente, veiculo, estacaoOrigem,
                    LocalDateTime.of(2026, 11, 20, 10, 0), null);

            assertThrows(IllegalStateException.class,
                    () -> viagem.finalizarViagem(estacaoDestino));

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 5 - Encerrando a viagem com saldo não alterado em caso de erro")
        void saldoNaoAlteradoEmCasoDeErro() throws Exception {
            Estacao estacaoOrigem = criarEstacaoSalva();
            Estacao estacaoDestino = Estacao.carregarEstacao(2, "destino", 1, "SC", "Blumenau", "Rua X", 1);
            BicicletaMecanica.criarBicicletaMecanica(estacaoDestino).setCodigo(10);
            Veiculo veiculo = criarVeiculoSalvo(estacaoOrigem);
            Cliente cliente = criarClienteSalvo(10.00, false);
            Viagem viagem = Viagem.criarViagem(cliente, veiculo);

            assertThrows(EstacaoLotadaException.class,
                    () -> viagem.finalizarViagem(estacaoDestino));

            assertEquals(10.00, cliente.getCarteira().getSaldo());
        }
    }

    @Nested
    @DisplayName("PL134 - Validar cálculo automático de duração (tempo) e custo total da viagem")
    class CalcularDuracaoECustoViagem {

        @Test
        @DisplayName("Caso 1 - calculando a duração de uma viagem encerrada")
        void duracaoViagemEncerrada() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 12));

            assertEquals(12, viagem.calcularMinutosViagem());
        }

        @Test
        @DisplayName("Caso 2 - calculando a duração com segundos (arredonda para baixo)")
        void duracaoComSegundos() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 12, 59));

            assertEquals(12, viagem.calcularMinutosViagem());
        }

        @Test
        @DisplayName("Caso 3 - calculando a duração de uma viagem que atravessa a meia-noite")
        void duracaoAtravessaMeiaNoite() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 23, 50),
                    LocalDateTime.of(2026, 11, 21, 0, 20));

            assertEquals(30, viagem.calcularMinutosViagem());
        }

        @Test
        @DisplayName("Caso 4 - calculando a duração de uma viagem em andamento")
        void duracaoViagemEmAndamento() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), null);

            assertThrows(IllegalStateException.class,
                    () -> viagem.calcularMinutosViagem());
        }

        @Test
        @DisplayName("Caso 5 - calculando o valor de uma viagem em andamento")
        void valorViagemEmAndamento() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1, criarClienteSalvo(10.00, true), veiculo, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0), null);

            assertThrows(IllegalStateException.class,
                    () -> viagem.calcularValorViagem());
        }

        @Test
        @DisplayName("Caso 6 - calculando o valor da viagem de Carla (Plano Avulso, Bicicleta Mecânica, 12 min)")
        void valorViagemCarla() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo bicicleta = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true, PlanoAvulso.carregarPlanoAvulso(1)),
                    bicicleta, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 12));

            assertEquals(2.80, viagem.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 7 - calculando o valor da viagem de Ana (Plano Universitário, Bicicleta Elétrica, 25 min)")
        void valorViagemAna() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            BicicletaEletrica bicicleta = BicicletaEletrica.carregarBicicletaEletrica(1, 100, estacao,
                    EstadoAtualVeiculo.DISPONIVEL);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true,
                            PlanoUniversitario.carregarPlanoUniversitario(3, "FURB", 123456)),
                    bicicleta, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 25));

            assertEquals(4.75, viagem.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 8 - calculando o valor da viagem de Bruno (Plano Mensal, Patinete Elétrico, 20 min)")
        void valorViagemBruno() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, estacao,
                    EstadoAtualVeiculo.DISPONIVEL);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true, PlanoMensal.carregarPlanoMensal(2, 29.90)),
                    patinete, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 20));

            assertEquals(2.00, viagem.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 9 - calculando o valor da viagem de Diego (Plano Universitário, Patinete Elétrico, 10 min)")
        void valorViagemDiego() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            PatineteEletrico patinete = PatineteEletrico.carregarPatineteEletrico(1, 100, estacao,
                    EstadoAtualVeiculo.DISPONIVEL);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true,
                            PlanoUniversitario.carregarPlanoUniversitario(3, "FURB", 123456)),
                    patinete, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 10));

            assertEquals(7.00, viagem.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 10 - calculando o valor da viagem de Eva (Plano Mensal, Bicicleta Mecânica, 10 min)")
        void valorViagemEva() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo bicicleta = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true, PlanoMensal.carregarPlanoMensal(2, 29.90)),
                    bicicleta, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 10));

            assertEquals(0.00, viagem.calcularValorViagem(), 0.001);
        }

        @Test
        @DisplayName("Caso 11 - calculando o valor com arredondamento para duas casas decimais")
        void valorComArredondamento() throws Exception {
            Estacao estacao = criarEstacaoSalva();
            Veiculo bicicleta = criarVeiculoSalvo(estacao);
            Viagem viagem = Viagem.carregarViagem(1,
                    criarClienteSalvoComPlano(10.00, true,
                            PlanoUniversitario.carregarPlanoUniversitario(3, "FURB", 123456)),
                    bicicleta, estacao,
                    LocalDateTime.of(2026, 11, 20, 10, 0),
                    LocalDateTime.of(2026, 11, 20, 10, 1));

            assertEquals(0.575, viagem.calcularValorViagem(), 0.001);
        }
    }
}