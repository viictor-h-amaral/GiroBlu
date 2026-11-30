package test.Endereco;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Endereco;


class EnderecoTest {

    private Endereco criarEndereco(String estado, String cidade, String logradouro, int numero) {
        return Endereco.criarEndereco(estado, cidade, logradouro, numero);
    }

    @Nested
    @DisplayName("PL100 - Validar construtor de criação de Endereço com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um endereço com Estado válido")
        void estadoValido() {
            Endereco endereco = criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("SC", endereco.getEstado());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um endereço com Cidade válida")
        void cidadeValida() {
            Endereco endereco = criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Blumenau", endereco.getCidade());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um endereço com Logradouro válido")
        void logradouroValido() {
            Endereco endereco = criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Rua Paulo Zimmermann", endereco.getLogradouro());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um endereço com Número válido")
        void numeroValido() {
            Endereco endereco = criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(100, endereco.getNumero());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um endereço novo, ainda não salvo")
        void enderecoNovoSemCodigo() {
            Endereco endereco = criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertNull(endereco.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL101 - Validar construtor de criação de Endereço com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um endereço com Estado inválido")
        void estadoInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco(" ", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um endereço com Estado inválido")
        void estadoInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco(null, "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um endereço com Cidade inválida")
        void cidadeInvalidaBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", " ", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um endereço com Cidade inválida")
        void cidadeInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", null, "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um endereço com Logradouro inválido")
        void logradouroInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", "Blumenau", " ", 100));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um endereço com Logradouro inválido")
        void logradouroInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", "Blumenau", null, 100));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um endereço com Número inválido")
        void numeroInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", 0));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um endereço com Número inválido")
        void numeroInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarEndereco("SC", "Blumenau", "Rua Paulo Zimmermann", -1));
        }
    }

    private Endereco carregarEndereco(int codigo, String estado, String cidade, String logradouro, int numero) {
        return Endereco.carregarEndereco(codigo, estado, cidade, logradouro, numero);
    }

    @Nested
    @DisplayName("PL102 - Validar construtor de carregamento de Endereço do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(1, endereco.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um endereço com Estado válido")
        void estadoValido() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("SC", endereco.getEstado());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um endereço com Cidade válida")
        void cidadeValida() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Blumenau", endereco.getCidade());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um endereço com Logradouro válido")
        void logradouroValido() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals("Rua Paulo Zimmermann", endereco.getLogradouro());
        }

        @Test
        @DisplayName("Caso 5 - inserindo um endereço com Número válido")
        void numeroValido() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);

            assertEquals(100, endereco.getNumero());
        }
    }

    @Nested
    @DisplayName("PL103 - Validar construtor de carregamento de Endereço do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(0, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(-1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmEnderecoCarregado() {
            Endereco endereco = carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 100);
            assertThrows(IllegalArgumentException.class, () -> {
                endereco.setCodigo(2);
            });
            assertEquals(1, endereco.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um endereço com Estado inválido")
        void estadoInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, " ", "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um endereço com Estado inválido")
        void estadoInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, null, "Blumenau", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um endereço com Cidade inválida")
        void cidadeInvalidaBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", " ", "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um endereço com Cidade inválida")
        void cidadeInvalidaNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", null, "Rua Paulo Zimmermann", 100));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um endereço com Logradouro inválido")
        void logradouroInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", "Blumenau", " ", 100));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um endereço com Logradouro inválido")
        void logradouroInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", "Blumenau", null, 100));
        }

        @Test
        @DisplayName("Caso 10 - inserindo um endereço com Número inválido")
        void numeroInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", 0));
        }

        @Test
        @DisplayName("Caso 11 - inserindo um endereço com Número inválido")
        void numeroInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarEndereco(1, "SC", "Blumenau", "Rua Paulo Zimmermann", -1));
        }
    }
}