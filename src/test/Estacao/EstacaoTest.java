package test.Estacao;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import auxiliares.TipoOperacaoManutensivel;
import exceptions.EstacaoLotadaException;
import exceptions.VeiculoEmUsoException;
import model.Administrador;
import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.Estacao;
import model.OperacaoManutensivel;
import model.PatineteEletrico;
import model.Veiculo;


class EstacaoTest {

    private Estacao criarEstacao(String nome, int limiteVagas, String estado, String cidade, String logradouro,
            int numero) {
        return Estacao.criarEstacao(nome, limiteVagas, estado, cidade, logradouro, numero);
    }

    @Nested
    @DisplayName("PL104 - Validar construtor de criação de Estação com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma estação com Nome válido")
        void nomeValido() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Prainha", estacao.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma estação com Limite de Vagas válido")
        void limiteVagasValido() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(10, estacao.getLimiteVagas());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma estação com Limite de Vagas válido (limite mínimo)")
        void limiteVagasValidoLimiteMinimo() {
            Estacao estacao = criarEstacao("Prainha", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(1, estacao.getLimiteVagas());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma estação com Estado válido")
        void estadoValido() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("SC", estacao.getEstado());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma estação com Cidade válida")
        void cidadeValida() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Blumenau", estacao.getCidade());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma estação com Logradouro válido")
        void logradouroValido() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Rua Paulo Zimmermann", estacao.getLogradouro());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma estação com Número válido")
        void numeroValido() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(100, estacao.getNumero());
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma estação nova")
        void estacaoNovaSemVeiculos() {
            Estacao estacao = criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertTrue(estacao.getVeiculos().isEmpty());
            assertFalse(estacao.isLotada());
        }
    }

    @Nested
    @DisplayName("PL105 - Validar construtor de criação de Estação com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma estação com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao(" ", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma estação com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao(null, 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma estação com Limite de Vagas inválido")
        void limiteVagasInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 0, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma estação com Limite de Vagas inválido")
        void limiteVagasInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", -1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma estação com Estado inválido")
        void estadoInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, " ", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma estação com Estado inválido")
        void estadoInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, null, "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma estação com Cidade inválida")
        void cidadeInvalidaBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", " ", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma estação com Cidade inválida")
        void cidadeInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", null, "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma estação com Logradouro inválido")
        void logradouroInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", "Blumenau", " ", 100));
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma estação com Logradouro inválido")
        void logradouroInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", "Blumenau", null, 100));
        }

        @Test
        @DisplayName("Caso 11 - inserindo uma estação com Número inválido")
        void numeroInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 0));
        }

        @Test
        @DisplayName("Caso 12 - inserindo uma estação com Número inválido")
        void numeroInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEstacao("Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", -1));
        }
    }

    private Estacao carregarEstacao(int codigo, String nome, int limiteVagas, String estado, String cidade,
            String logradouro, int numero) {
        return Estacao.carregarEstacao(codigo, nome, limiteVagas, estado, cidade, logradouro, numero);
    }

    @Nested
    @DisplayName("PL106 - Validar construtor de carregamento de Estação do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(1, estacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma estação com Nome válido")
        void nomeValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Prainha", estacao.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma estação com Limite de Vagas válido")
        void limiteVagasValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(10, estacao.getLimiteVagas());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma estação com Estado válido")
        void estadoValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("SC", estacao.getEstado());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma estação com Cidade válida")
        void cidadeValida() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Blumenau", estacao.getCidade());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma estação com Logradouro válido")
        void logradouroValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Rua Paulo Zimmermann", estacao.getLogradouro());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma estação com Número válido")
        void numeroValido() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(100, estacao.getNumero());
        }
    }

    @Nested
    @DisplayName("PL107 - Validar construtor de carregamento de Estação do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(0, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(-1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmEstacaoCarregada() {
            Estacao estacao = carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            assertThrows(IllegalArgumentException.class, () -> {
                estacao.setCodigo(2);
            });
            assertEquals(1, estacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma estação com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, " ", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma estação com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, null, 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma estação com Limite de Vagas inválido")
        void limiteVagasInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", 0, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma estação com Limite de Vagas inválido")
        void limiteVagasInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", -1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma estação com Estado inválido")
        void estadoInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", 10, " ", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma estação com Cidade inválida")
        void cidadeInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", 10, "SC", null, "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma estação com Logradouro inválido")
        void logradouroInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", " ", 100));
        }

        @Test
        @DisplayName("Caso 11 - inserindo uma estação com Número inválido")
        void numeroInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEstacao(1, "Prainha", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 0));
        }
    }

    private Veiculo criarVeiculoSalvo(Estacao estacao) throws EstacaoLotadaException {
        Veiculo v = BicicletaMecanica.criarBicicletaMecanica(estacao);
        v.setCodigo(1);
        return v;
    }

    private Administrador criarAdminSalvo() {
        return Administrador.carregarAdministrador(1, "Ana", "ana@email.com", 123456);
    }

    @Nested
    @DisplayName("PL108 - Validar método adicionarVeiculo com dados válidos")
    class AdicionarVeiculoValido {

        @Test
        @DisplayName("Caso 1 - Estação vazia recebendo um veículo")
        void estacaoVaziaRecebeVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            assertEquals(1, estacao.getVeiculos().size());
            assertTrue(estacao.getVeiculos().contains(veiculo));
        }

        @Test
        @DisplayName("Caso 2 - Estação com uma única vaga livre recebendo um veículo")
        void estacaoComUmaVagaLivreRecebeVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 2, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            criarVeiculoSalvo(estacao);
            Veiculo veiculo2 = BicicletaMecanica.criarBicicletaMecanica(estacao);
            veiculo2.setCodigo(2);

            assertEquals(2, estacao.getVeiculos().size());
            assertTrue(estacao.isLotada());
        }

        @Test
        @DisplayName("Caso 3 - Estação recebendo um veículo em manutenção")
        void estacaoRecebeVeiculoEmManutencao() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, estacao,
                    EstadoAtualVeiculo.EM_MANUTENCAO);
            estacao.adicionarVeiculo(veiculo);

            assertTrue(estacao.getVeiculos().contains(veiculo));
        }
    }

    @Nested
    @DisplayName("PL109 - Validar método adicionarVeiculo com dados inválidos")
    class AdicionarVeiculoInvalido {

        @Test
        @DisplayName("Caso 1 - Estação lotada com 1 vaga recebendo um veículo")
        void estacaoLotadaComUmaVagaRecebeVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            criarVeiculoSalvo(estacao);
            Veiculo veiculo2 = BicicletaMecanica.carregarBicicletaMecanica(2, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(EstacaoLotadaException.class,
                    () -> estacao.adicionarVeiculo(veiculo2));

            assertEquals(1, estacao.getVeiculos().size());
            assertFalse(estacao.getVeiculos().contains(veiculo2));
        }

        @Test
        @DisplayName("Caso 2 - Estação lotada com 2 vagas recebendo um veículo")
        void estacaoLotadaComDuasVagasRecebeVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 2, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            criarVeiculoSalvo(estacao);
            Veiculo v2 = BicicletaMecanica.criarBicicletaMecanica(estacao);
            v2.setCodigo(2);
            Veiculo v3 = BicicletaMecanica.carregarBicicletaMecanica(3, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(EstacaoLotadaException.class,
                    () -> estacao.adicionarVeiculo(v3));

            assertEquals(2, estacao.getVeiculos().size());
            assertFalse(estacao.getVeiculos().contains(v3));
        }
    }

    @Nested
    @DisplayName("PL110 - Validar método retirarVeiculo com dados válidos")
    class RetirarVeiculoValido {

        @Test
        @DisplayName("Caso 1 - Estação com um veículo removendo esse veículo")
        void estacaoComUmVeiculoRemoveEsseVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            estacao.retirarVeiculo(veiculo);

            assertTrue(estacao.getVeiculos().isEmpty());
        }

        @Test
        @DisplayName("Caso 2 - Estação com dois veículos removendo um deles")
        void estacaoComDoisVeiculosRemoveUm() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo v1 = criarVeiculoSalvo(estacao);
            Veiculo v2 = BicicletaMecanica.criarBicicletaMecanica(estacao);
            v2.setCodigo(2);

            estacao.retirarVeiculo(v1);

            assertEquals(1, estacao.getVeiculos().size());
            assertFalse(estacao.getVeiculos().contains(v1));
            assertTrue(estacao.getVeiculos().contains(v2));
        }

        @Test
        @DisplayName("Caso 3 - Estação lotada removendo um veículo")
        void estacaoLotadaRemoveVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            estacao.retirarVeiculo(veiculo);

            assertFalse(estacao.isLotada());
        }
    }

    @Nested
    @DisplayName("PL111 - Validar método retirarVeiculo com dados inválidos")
    class RetirarVeiculoInvalido {

        @Test
        @DisplayName("Caso 1 - Estação removendo um veículo que não está nela")
        void removerVeiculoDeOutraEstacao() throws Exception {
            Estacao estacao1 = criarEstacao("estacao1", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Estacao estacao2 = criarEstacao("estacao2", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            criarVeiculoSalvo(estacao1);
            Veiculo v2 = BicicletaMecanica.criarBicicletaMecanica(estacao2);
            v2.setCodigo(2);

            assertThrows(IllegalStateException.class,
                    () -> estacao1.retirarVeiculo(v2));

            assertEquals(1, estacao1.getVeiculos().size());
        }

        @Test
        @DisplayName("Caso 2 - Estação vazia removendo um veículo")
        void estacaoVaziaRemoveVeiculo() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(IllegalStateException.class,
                    () -> estacao.retirarVeiculo(veiculo));

            assertTrue(estacao.getVeiculos().isEmpty());
        }

        @Test
        @DisplayName("Caso 3 - Estação removendo o mesmo veículo duas vezes")
        void removerMesmoVeiculoDuasVezes() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            estacao.retirarVeiculo(veiculo);

            assertThrows(IllegalStateException.class,
                    () -> estacao.retirarVeiculo(veiculo));

            assertTrue(estacao.getVeiculos().isEmpty());
        }

        @Test
        @DisplayName("Caso 4 - Estação removendo um veículo inexistente (null)")
        void removerVeiculoNull() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            criarVeiculoSalvo(estacao);

            assertThrows(IllegalStateException.class,
                    () -> estacao.retirarVeiculo(null));

            assertEquals(1, estacao.getVeiculos().size());
        }
    }

    @Nested
    @DisplayName("PL112 - Validar método listarVeiculosDisponiveis com dados válidos")
    class ListarVeiculosDisponiveisValido {

        @Test
        @DisplayName("Caso 1 - Estação com dois veículos DISPONIVEL")
        void doisVeiculosDisponiveis() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            BicicletaMecanica.criarBicicletaMecanica(estacao);
            BicicletaMecanica.criarBicicletaMecanica(estacao);

            List<Veiculo> disponiveis = estacao.listarVeiculosDisponiveis();

            assertEquals(2, disponiveis.size());
        }

        @Test
        @DisplayName("Caso 2 - Estação com um veículo DISPONIVEL e um EM_MANUTENCAO")
        void umDisponivelUmEmManutencao() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo disponivel = BicicletaMecanica.criarBicicletaMecanica(estacao);
            Veiculo emManutencao = BicicletaMecanica.carregarBicicletaMecanica(
                    2, estacao, EstadoAtualVeiculo.EM_MANUTENCAO);
            estacao.adicionarVeiculo(emManutencao);

            List<Veiculo> disponiveis = estacao.listarVeiculosDisponiveis();

            assertEquals(1, disponiveis.size());
            assertTrue(disponiveis.contains(disponivel));
        }

        @Test
        @DisplayName("Caso 3 - Estação com veículos de todos os tipos")
        void todosOsTiposDisponiveis() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            BicicletaMecanica.criarBicicletaMecanica(estacao);
            BicicletaEletrica.criarBicicletaEletrica(estacao);
            PatineteEletrico.criarPatineteEletrico(estacao);

            List<Veiculo> disponiveis = estacao.listarVeiculosDisponiveis();

            assertEquals(3, disponiveis.size());
        }
    }

    @Nested
    @DisplayName("PL113 - Validar método listarVeiculosDisponiveis com dados inválidos")
    class ListarVeiculosDisponiveisInvalido {

        @Test
        @DisplayName("Caso 1 - Estação sem veículos")
        void estacaoSemVeiculos() {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            List<Veiculo> disponiveis = estacao.listarVeiculosDisponiveis();

            assertTrue(disponiveis.isEmpty());
        }

        @Test
        @DisplayName("Caso 2 - Estação somente com veículos em manutenção")
        void estacaoSomenteComVeiculosEmManutencao() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo v1 = BicicletaMecanica.carregarBicicletaMecanica(1, estacao, EstadoAtualVeiculo.EM_MANUTENCAO);
            estacao.adicionarVeiculo(v1);
            Veiculo v2 = BicicletaMecanica.carregarBicicletaMecanica(2, estacao, EstadoAtualVeiculo.EM_MANUTENCAO);
            estacao.adicionarVeiculo(v2);

            List<Veiculo> disponiveis = estacao.listarVeiculosDisponiveis();

            assertTrue(disponiveis.isEmpty());
        }
    }

    @Nested
    @DisplayName("PL114 - Validar método enviarVeiculosParaManutencao com dados válidos")
    class EnviarVeiculosParaManutencaoValido {

        @Test
        @DisplayName("Caso 1 - Enviando um veículo disponível")
        void enviandoUmVeiculoDisponivel() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            veiculo.enviarParaManutencao();

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - Enviando veículos disponíveis de todos os tipos")
        void enviandoTodosOsTipos() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo bicicletaMecanica = BicicletaMecanica.criarBicicletaMecanica(estacao);
            bicicletaMecanica.setCodigo(1);
            Veiculo bicicletaEletrica = BicicletaEletrica.criarBicicletaEletrica(estacao);
            bicicletaEletrica.setCodigo(2);
            Veiculo patinete = PatineteEletrico.criarPatineteEletrico(estacao);
            patinete.setCodigo(3);

            bicicletaMecanica.enviarParaManutencao();
            bicicletaEletrica.enviarParaManutencao();
            patinete.enviarParaManutencao();

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, bicicletaMecanica.getEstadoAtual());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, bicicletaEletrica.getEstadoAtual());
            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, patinete.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - Enviando uma lista vazia")
        void enviandoListaVazia() {
            List<Veiculo> listaVazia = Collections.emptyList();

            for (Veiculo v : listaVazia) {
                try { v.enviarParaManutencao(); } catch (Exception ignored) {}
            }

            assertTrue(listaVazia.isEmpty());
        }

        @Test
        @DisplayName("Caso 4 - Registro das operações de manutenção")
        void registroOperacoesManutencao() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo v1 = criarVeiculoSalvo(estacao);
            Veiculo v2 = BicicletaMecanica.criarBicicletaMecanica(estacao);
            v2.setCodigo(2);
            Administrador admin = criarAdminSalvo();

            v1.enviarParaManutencao();
            v2.enviarParaManutencao();
            OperacaoManutensivel op1 = OperacaoManutensivel.criarOperacaoManutensivel(
                    v1, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, admin);
            OperacaoManutensivel op2 = OperacaoManutensivel.criarOperacaoManutensivel(
                    v2, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, admin);

            assertEquals(TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, op1.getTipoOperacao());
            assertEquals(TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, op2.getTipoOperacao());
            assertEquals(admin, op1.getAdministrador());
            assertEquals(admin, op2.getAdministrador());
        }
    }

    @Nested
    @DisplayName("PL115 - Validar método enviarVeiculosParaManutencao com dados inválidos")
    class EnviarVeiculosParaManutencaoInvalido {

        @Test
        @DisplayName("Caso 1 - Enviando um veículo em uso")
        void enviandoVeiculoEmUso() throws EstacaoLotadaException {
            Veiculo veiculo = BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_VIAGEM);

            assertThrows(VeiculoEmUsoException.class,
                    () -> veiculo.enviarParaManutencao());

            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 2 - Enviando um veículo disponível junto com um em uso")
        void enviandoDisponivelJuntoComEmUso() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo disponivel = criarVeiculoSalvo(estacao);
            Veiculo emViagem = BicicletaMecanica.carregarBicicletaMecanica(2, null, EstadoAtualVeiculo.EM_VIAGEM);

            disponivel.enviarParaManutencao();
            assertThrows(VeiculoEmUsoException.class,
                    () -> emViagem.enviarParaManutencao());

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, disponivel.getEstadoAtual());
            assertEquals(EstadoAtualVeiculo.EM_VIAGEM, emViagem.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 3 - Enviando veículos em uso")
        void enviandoVariosVeiculosEmUso() throws EstacaoLotadaException {
            Veiculo v1 = BicicletaMecanica.carregarBicicletaMecanica(1, null, EstadoAtualVeiculo.EM_VIAGEM);
            Veiculo v2 = BicicletaMecanica.carregarBicicletaMecanica(2, null, EstadoAtualVeiculo.EM_VIAGEM);

            List<Veiculo> veiculos = Arrays.asList(v1, v2);

            for (Veiculo v : veiculos) {
                assertThrows(VeiculoEmUsoException.class,
                        () -> v.enviarParaManutencao());
            }
        }

        @Test
        @DisplayName("Caso 4 - Administrador inválido (null)")
        void administradorNull() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);

            veiculo.enviarParaManutencao();

            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(
                            veiculo, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, null));

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }

        @Test
        @DisplayName("Caso 5 - Administrador ainda não salvo (sem código)")
        void administradorNaoSalvo() throws Exception {
            Estacao estacao = criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculo = criarVeiculoSalvo(estacao);
            Administrador adminSemCodigo = Administrador.criarAdministrador("Ana", "ana@email.com", 123456);

            veiculo.enviarParaManutencao();

            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(
                            veiculo, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, adminSemCodigo));

            assertEquals(EstadoAtualVeiculo.EM_MANUTENCAO, veiculo.getEstadoAtual());
        }
    }
}