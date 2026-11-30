package test.Veiculos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.nio.charset.MalformedInputException;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import auxiliares.TipoOperacaoManutensivel;
import exceptions.EstacaoLotadaException;
import exceptions.VeiculoEmUsoException;
import model.Administrador;
import model.Estacao;
import model.OperacaoManutensivel;
import model.Veiculo;
import service.ManutensivelService;

class VeiculoTest {

    private Estacao criarEstacaoTeste() {
        return Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
    }

    private Veiculo criarVeiculo(String modelo, double valorDesbloqueio, double valorPorMinuto, Estacao estacao)
            throws EstacaoLotadaException {
        return new Veiculo(modelo, valorDesbloqueio, valorPorMinuto, estacao) {
        };
    }

    @Nested
    @DisplayName("PL01 - Validar construtor de criação de Novo Veículo com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um veículo com Modelo válido")
        void modeloValido() throws Exception {
            Veiculo veiculo = criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste());

            assertEquals("Bicicleta Elétrica", veiculo.getModelo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo com Estado Atual válido")
        void estadoAtualValido() throws Exception {
            Veiculo veiculo = criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste());

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws Exception {
            Veiculo veiculo = criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste());

            assertEquals(1.00, veiculo.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo com Valor por Minuto válido")
        void valorPorMinutoValido() throws Exception {
            Veiculo veiculo = criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste());

            assertEquals(0.15, veiculo.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo com Estação válida")
        void estacaoValida() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, estacao);

            assertEquals("teste", veiculo.getEstacao().getNome());
            assertTrue(estacao.getVeiculos().contains(veiculo));
        }
    }

    @Nested
    @DisplayName("PL02 - Validar construtor de criação de Novo Veículo com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um veículo com Modelo inválido")
        void modeloInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculo(" ", 1.00, 0.15, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo com Modelo inválido")
        void modeloInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculo(null, 1.00, 0.15, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo com Valor Desbloqueio inválido")
        void valorDesbloqueioInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculo("Bicicleta Elétrica", -1, 0.15, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo com Valor por Minuto inválido")
        void valorPorMinutoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculo("Bicicleta Elétrica", 1.00, -0.1, criarEstacaoTeste()));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo com Estação inválida")
        void estacaoInvalida() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarVeiculo("Bicicleta Elétrica", 1.00, 0.15, null));
        }
    }

    private Veiculo carregarVeiculo(int codigo, String modelo, double valorDesbloqueio, double valorPorMinuto,
            Estacao estacao, EstadoAtualVeiculo estadoAtual) throws EstacaoLotadaException {
        return new Veiculo(codigo, modelo, valorDesbloqueio, valorPorMinuto, estacao, estadoAtual) {
        };
    }

    @Nested
    @DisplayName("PL03 - Validar construtor de carregamento de Veículo do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1, veiculo.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um veículo com Modelo válido")
        void modeloValido() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("Bicicleta Elétrica", veiculo.getModelo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um veículo com Estado Atual válido")
        void estadoAtualValido() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo com Valor Desbloqueio válido")
        void valorDesbloqueioValido() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(1.00, veiculo.getValorDesbloqueio());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo com Valor por Minuto válido")
        void valorPorMinutoValido() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals(0.15, veiculo.getValorPorMinuto());
        }

        @Test
        @DisplayName("Caso 6 - inserindo um veículo com Estação válida")
        void estacaoValida() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);

            assertEquals("teste", veiculo.getEstacao().getNome());
        }

        @Test
        @DisplayName("Caso 7 - inserindo um veículo em viagem sem Estação")
        void veiculoEmViagemSemEstacao() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL04 - Validar construtor de carregamento de Veículo do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(0, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(-1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 3 - tentar carregar um objeto pela segunda vez")
        void novoCodigoEmVeiculoCarregado() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.DISPONIVEL);
            assertThrows(IllegalArgumentException.class, () -> {
                veiculo.setCodigo(2);
            });
            assertEquals(1, veiculo.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um veículo com Modelo inválido")
        void modeloInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, " ", 1.00, 0.15, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um veículo com Estado Atual inválido")
        void estadoAtualInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, criarEstacaoTeste(), null));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um veículo com Valor Desbloqueio inválido")
        void valorDesbloqueioInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", -1, 0.15, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um veículo com Valor por Minuto inválido")
        void valorPorMinutoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", 1.00, -1, criarEstacaoTeste(),
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um veículo que não está em viagem com Estação inválida")
        void estacaoInvalidaForaDeViagem() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, null,
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um veículo disponível sem Estação")
        void veiculoDisponivelSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, null,
                            EstadoAtualVeiculo.DISPONIVEL));
        }

        @Test
        @DisplayName("Caso 10 - inserindo um veículo em manutenção sem Estação")
        void veiculoEmManutencaoSemEstacao() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarVeiculo(1, "Bicicleta Elétrica", 1.00, 0.15, null,
                            EstadoAtualVeiculo.EM_MANUTENCAO));
        }
    }

    @Nested
    @DisplayName("PL05 - Validar método liberarParaViagem com veículo disponível")
    class LiberarViagemVeiculoDisponivel {
        @Test
        @DisplayName("Caso 1 - veículo com Estado Atual disponível")
        void liberarVeiculoDisponivel() throws Exception {
            Veiculo veiculo = criarVeiculo("Bicicleta", 1, 1, criarEstacaoTeste());
            veiculo.liberarParaViagem();

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertEquals(null, veiculo.getEstacao());
        }
    }

    @Nested
    @DisplayName("PL06 - Validar exceção ao tentar liberar veículo indisponível")
    class LiberarVeiculoIndisponivel {

        @Test
        @DisplayName("Caso 1 - veículo em viagem")
        void veiculoEmViagem() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(exceptions.VeiculoIndisponivelException.class,
                    () -> veiculo.liberarParaViagem());
            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
            assertNull(veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - veículo em manutenção")
        void veiculoEmManutencao() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, criarEstacaoTeste(),
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertThrows(exceptions.VeiculoIndisponivelException.class,
                    () -> veiculo.liberarParaViagem());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL07 - Validar método enviarParaManutencao com veículo disponível")
    class EnviarVeiculoParaManutencao {

        @Test
        @DisplayName("Caso 1 - veículo disponível deve ficar em manutenção")
        void enviarVeiculoDisponivel() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = criarVeiculo("Bicicleta", 1.00, 0.15, estacao);

            veiculo.enviarParaManutencao();

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
            assertEquals(estacao, veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - registra operação de envio para manutenção")
        void registraOperacaoEnvioParaManutencao() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = criarVeiculo("Bicicleta", 1.00, 0.15, estacao);
            veiculo.setCodigo(1);
            Administrador administrador = Administrador.carregarAdministrador(
                    1, "Ana", "ana@email.com", 123456);

            veiculo.enviarParaManutencao();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(
                    veiculo, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, administrador);

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
            assertSame(veiculo, operacao.getVeiculo());
            assertEquals(TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, operacao.getTipoOperacao());
            assertSame(administrador, operacao.getAdministrador());
        }
    }

    @Nested
    @DisplayName("PL08 - Validar método enviarParaManutencao com veículo indisponível")
    class EnviarVeiculoParaManutencaoInvalido {

        @Test
        @DisplayName("Caso 1 - veículo em viagem")
        void veiculoEmViagem() throws Exception {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, null, EstadoAtualVeiculo.EM_VIAGEM);
            Administrador administrador = Administrador.carregarAdministrador(1, "Ana", "ana@email.com", 123456);

            assertThrows(VeiculoEmUsoException.class,
                    () -> veiculo.enviarParaManutencao());
            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - veículo em manutenção")
        void veiculoEmManutencao() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao, EstadoAtualVeiculo.EM_MANUTENCAO);
            Administrador administrador = Administrador.carregarAdministrador(1, "Ana", "ana@email.com", 123456);

            assertThrows(VeiculoEmUsoException.class,
                    () -> veiculo.enviarParaManutencao());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - Veículo ainda não salvo")
        void veiculoNaoSalvo() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = criarVeiculo("Bicicleta", 1.00, 0.15, estacao);
            var veiculoService = new ManutensivelService();
            var adm = Administrador.carregarAdministrador(1, "adm", "ADM@MAIL.COM", 123);

            assertThrows(IllegalArgumentException.class,
                    () -> veiculoService.enviarParaManutencao(veiculo, adm));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL09 - Validar método retornarManutencao com dados válidos")
    class RetornarManutencaoValido {

        @Test
        @DisplayName("Caso 1 - veículo em manutenção retorna para disponível na mesma estação")
        void retornarManutencaoDisponivel() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao,
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            veiculo.retornarManutencao();

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
            assertEquals(estacao, veiculo.getEstacao());
        }

        @Test
        @DisplayName("Caso 2 - registra operação de retorno de manutenção")
        void registraOperacaoRetornoManutencao() throws Exception {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao,
                    EstadoAtualVeiculo.EM_MANUTENCAO);
            Administrador administrador = Administrador.carregarAdministrador(
                    1, "Ana", "ana@email.com", 123456);

            veiculo.retornarManutencao();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(
                    veiculo, TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, administrador);

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
            assertSame(veiculo, operacao.getVeiculo());
            assertEquals(TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, operacao.getTipoOperacao());
            assertSame(administrador, operacao.getAdministrador());
        }
    }

    @Nested
    @DisplayName("PL10 - Validar método retornarManutencao com dados inválidos")
    class RetornarManutencaoInvalido {

        @Test
        @DisplayName("Caso 1 - Veículo tem Estado Atual EM_VIAGEM")
        void veiculoEmViagem() throws EstacaoLotadaException {
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(exceptions.VeiculoNaoEmManutencaoException.class,
                    () -> veiculo.retornarManutencao());
            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - Veículo tem Estado Atual DISPONIVEL")
        void veiculoDisponivel() throws EstacaoLotadaException {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao,
                    EstadoAtualVeiculo.DISPONIVEL);

            assertThrows(exceptions.VeiculoNaoEmManutencaoException.class,
                    () -> veiculo.retornarManutencao());
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL11 - Validar método retornarViagem com veículo que estava em viagem")
    class RetornarViagemValido {

        @Test
        @DisplayName("Caso 1 - Veículo tem Estado Atual EM_VIAGEM e retorna para uma estacao válida")
        void retornarViagemEstacaoValida() throws Exception {
            Estacao estacaoDestino = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            veiculo.retornarViagem(estacaoDestino);

            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }
    }

    @Nested
    @DisplayName("PL12 - Validar método retornarViagem com veículo que não estava em viagem")
    class RetornarViagemInvalido {

        @Test
        @DisplayName("Caso 1 - veículo com Estado Atual DISPONIVEL")
        void veiculoDisponivel() throws EstacaoLotadaException {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao,
                    EstadoAtualVeiculo.DISPONIVEL);

            assertThrows(exceptions.VeiculoNaoEmViagemException.class,
                    () -> veiculo.retornarViagem(estacao));
            assertEquals(EstadoAtualVeiculo.DISPONIVEL, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - veículo com Estado Atual EM_MANUTENCAO")
        void veiculoEmManutencao() throws EstacaoLotadaException {
            Estacao estacao = criarEstacaoTeste();
            Veiculo veiculo = carregarVeiculo(1, "Bicicleta", 1.00, 0.15, estacao,
                    EstadoAtualVeiculo.EM_MANUTENCAO);

            assertThrows(exceptions.VeiculoNaoEmViagemException.class,
                    () -> veiculo.retornarViagem(estacao));
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - Estação de destino lotada")
        void estacaoLotada() throws Exception {
            Estacao estacaoLotada = Estacao.criarEstacao("Estação Lotada", 1, "SC", "Blumenau", "Rua X", 10);
            criarVeiculo("Bicicleta 1", 1.00, 0.15, estacaoLotada);

            Veiculo veiculoEmViagem = carregarVeiculo(2, "Bicicleta 2", 1.00, 0.15, null,
                    EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(EstacaoLotadaException.class,
                    () -> veiculoEmViagem.retornarViagem(estacaoLotada));

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculoEmViagem.getEstadoAtual());
            assertNull(veiculoEmViagem.getEstacao());
        }
    }
}
