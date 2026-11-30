package test.Veiculos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDateTime;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import auxiliares.EstadoAtualVeiculo;
import auxiliares.TipoOperacaoManutensivel;
import exceptions.EstacaoLotadaException;
import model.Administrador;
import model.BicicletaMecanica;
import model.Estacao;
import model.OperacaoManutensivel;
import model.Veiculo;


class OperacaoManutensivelTest {

    private Veiculo criarVeiculoSalvo() throws EstacaoLotadaException {
        Estacao estacao = Estacao.carregarEstacao(1, "teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
        return BicicletaMecanica.carregarBicicletaMecanica(1, estacao, EstadoAtualVeiculo.DISPONIVEL);
    }

    private Administrador criarAdministradorSalvo() {
        return Administrador.carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);
    }

    @Nested
    @DisplayName("PL135 - Validar construtor de criação de Operação de Manutenção com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo uma operação com Veículo válido")
        void veiculoValido() throws EstacaoLotadaException {
            Veiculo veiculo = criarVeiculoSalvo();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(veiculo,
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo());

            assertSame(veiculo, operacao.getVeiculo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoEnviarManutencao() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo());

            assertEquals(TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoRetornarManutencao() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, criarAdministradorSalvo());

            assertEquals(TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoCarregarBateria() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.CARREGAR_BATERIA, criarAdministradorSalvo());

            assertEquals(TipoOperacaoManutensivel.CARREGAR_BATERIA, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Administrador válido")
        void administradorValido() throws EstacaoLotadaException {
            Administrador administrador = criarAdministradorSalvo();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, administrador);

            assertSame(administrador, operacao.getAdministrador());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação com Data e Hora válidas")
        void dataHoraValidas() throws EstacaoLotadaException {
            LocalDateTime antes = LocalDateTime.now();
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo());
            LocalDateTime depois = LocalDateTime.now();

            assertFalse(operacao.getDataoperacao().isBefore(antes));
            assertFalse(operacao.getDataoperacao().isAfter(depois));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma operação nova, ainda não salva")
        void operacaoNovaSemCodigo() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo());

            assertNull(operacao.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL136 - Validar construtor de criação de Operação de Manutenção com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo uma operação com Veículo inválido")
        void veiculoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(null,
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo()));
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Veículo ainda não salvo")
        void veiculoNaoSalvo() throws Exception {
            Estacao estacao = Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculoNaoSalvo = BicicletaMecanica.criarBicicletaMecanica(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(veiculoNaoSalvo,
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo()));
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação inválido")
        void tipoOperacaoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(), null,
                            criarAdministradorSalvo()));
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Administrador inválido")
        void administradorInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, null));
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Administrador ainda não salvo")
        void administradorNaoSalvo() {
            assertThrows(IllegalArgumentException.class,
                    () -> OperacaoManutensivel.criarOperacaoManutensivel(criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO,
                            Administrador.criarAdministrador("Bruno", "bruno@giroblu.com", 1234)));
        }
    }

    private OperacaoManutensivel carregarOperacaoManutensivel(int codigo, Veiculo veiculo,
            TipoOperacaoManutensivel tipoOperacao, Administrador administrador, LocalDateTime dataOperacao) {
        return OperacaoManutensivel.carregarOperacaoManutensivel(codigo, veiculo, tipoOperacao, administrador,
                dataOperacao);
    }

    @Nested
    @DisplayName("PL137 - Validar construtor de carregamento de Operação de Manutenção do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(1, operacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo uma operação com Veículo válido")
        void veiculoValido() throws EstacaoLotadaException {
            Veiculo veiculo = criarVeiculoSalvo();
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, veiculo,
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertSame(veiculo, operacao.getVeiculo());
        }

        @Test
        @DisplayName("Caso 3 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoEnviarManutencao() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 4 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoRetornarManutencao() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(TipoOperacaoManutensivel.RETORNAR_MANUTENCAO, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Tipo de Operação válido")
        void tipoOperacaoValidoCarregarBateria() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.CARREGAR_BATERIA, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(TipoOperacaoManutensivel.CARREGAR_BATERIA, operacao.getTipoOperacao());
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação com Administrador válido")
        void administradorValido() throws EstacaoLotadaException {
            Administrador administrador = criarAdministradorSalvo();
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, administrador,
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertSame(administrador, operacao.getAdministrador());
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma operação com Data e Hora válidas")
        void dataHoraValidas() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));

            assertEquals(LocalDateTime.of(2026, 11, 20, 14, 30), operacao.getDataoperacao());
        }
    }

    @Nested
    @DisplayName("PL138 - Validar construtor de carregamento de Operação de Manutenção do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(0, criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(-1, criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        // Caso 3 do plano ("Encerrando a viagem do cliente") não se aplica ao construtor de
        // OperacaoManutensivel (parece ter sido copiado de outra classe), por isso foi omitido.

        @Test
        @DisplayName("Caso 4 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmOperacaoCarregada() throws EstacaoLotadaException {
            OperacaoManutensivel operacao = carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                    TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                    LocalDateTime.of(2026, 11, 20, 14, 30));
            assertThrows(IllegalArgumentException.class, () -> {
                operacao.setCodigo(2);
            });
            assertEquals(1, operacao.getCodigo());
        }

        @Test
        @DisplayName("Caso 5 - inserindo uma operação com Veículo inválido")
        void veiculoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, null, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO,
                            criarAdministradorSalvo(), LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 6 - inserindo uma operação com Veículo ainda não salvo")
        void veiculoNaoSalvo() throws Exception {
            Estacao estacao = Estacao.criarEstacao("teste", 10, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            Veiculo veiculoNaoSalvo = BicicletaMecanica.criarBicicletaMecanica(estacao);

            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, veiculoNaoSalvo,
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(),
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 7 - inserindo uma operação com Tipo de Operação inválido")
        void tipoOperacaoInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, criarVeiculoSalvo(), null, criarAdministradorSalvo(),
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 8 - inserindo uma operação com Administrador inválido")
        void administradorInvalido() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, null,
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 9 - inserindo uma operação com Administrador ainda não salvo")
        void administradorNaoSalvo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO,
                            Administrador.criarAdministrador("Bruno", "bruno@giroblu.com", 1234),
                            LocalDateTime.of(2026, 11, 20, 14, 30)));
        }

        @Test
        @DisplayName("Caso 10 - inserindo uma operação com Data e Hora inválidas")
        void dataHoraInvalidas() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarOperacaoManutensivel(1, criarVeiculoSalvo(),
                            TipoOperacaoManutensivel.ENVIAR_MANUTENCAO, criarAdministradorSalvo(), null));
        }
    }
}