package test.Usuarios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Administrador;
import model.Cliente;
import model.Plano;
import model.Usuario;
import model.Planos.PlanoAvulso;

class UsuarioTest {

    private Usuario criarUsuario(String nome, String email) {
        return new Usuario(nome, email) {
        };
    }

    @Nested
    @DisplayName("PL52 - Validar construtor de criação de Novo Usuário com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um usuário com Nome válido")
        void nomeValido() {
            Usuario usuario = criarUsuario("Carla", "carla@email.com");

            assertEquals("Carla", usuario.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um usuário com Email válido")
        void emailValido() {
            Usuario usuario = criarUsuario("Carla", "carla@email.com");

            assertEquals("carla@email.com", usuario.getEmail());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um usuário novo, ainda não salvo")
        void usuarioNovoSemCodigo() {
            Usuario usuario = criarUsuario("Carla", "carla@email.com");

            assertNull(usuario.getCodigo());
        }
    }

    @Nested
    @DisplayName("PL53 - Validar construtor de criação de Novo Usuário com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um usuário com Nome inválido em branco")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario(" ", "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um usuário com Nome inválido null")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario(null, "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um usuário com email inválido em branco")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", " "));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um usuário com email inválido null")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", null));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um usuário com email inválido sem @")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", "carlaemail.com"));
        }
    }

    private Usuario carregarUsuario(Integer codigo, String nome, String email) {
        return new Usuario(codigo, nome, email) {
        };
    }

    @Nested
    @DisplayName("PL54 - Validar construtor de carregamento de Usuário do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {
        @Test
        @DisplayName("Caso 1 - inserindo um usuário com Nome inválido em branco")
        void codigoValido() {
            Usuario usuario = carregarUsuario(1, "Carla", "carla@email.com");

            assertEquals(1, usuario.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um usuário com Nome válido")
        void nomeValido() {
            Usuario usuario = carregarUsuario(2, "Carla", "carla@email.com");

            assertEquals("Carla", usuario.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um usuário com Email válido")
        void emailValido() {
            Usuario usuario = carregarUsuario(3, "Carla", "carla@email.com");

            assertEquals("carla@email.com", usuario.getEmail());
        }

    }

    @Nested
    @DisplayName("PL55 - Validar construtor de carregamento de Usuário do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido zero")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarUsuario(0, "Carla", "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido negativo")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarUsuario(-1, "Carla", "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 3 - tentando atribuir um novo código a um objeto já carregado")
        void novoCodigoEmUsuarioCarregado() {
            Usuario usuario = carregarUsuario(1, "Carla", "carla@email.com");
            assertThrows(IllegalArgumentException.class, () -> {
                usuario.setCodigo(2);
            });
            assertEquals(1, usuario.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um usuário com Nome inválido em branco")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario(" ", "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um usuário com Nome inválido null")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario(null, "carla@email.com"));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um usuário com email inválido em branco")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", " "));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um usuário com email inválido null")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", null));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um usuário com email inválido sem @")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarUsuario("Carla", "carlaemail.com"));
        }
    }

    private Cliente criarCliente(String nome, String email, String cpf) {
        Plano plano = PlanoAvulso.carregarPlanoAvulso(1);
        return Cliente.criarCliente(nome, email, plano, cpf);
    }

    private Administrador criarAdministrador(String nome, String email) {
        return Administrador.criarAdministrador(nome, email, 123456);
    }

    @Nested
    @DisplayName("PL56 - Validar método obterTipo com dados válidos")
    class MetodoObterTipoValido {

        @Test
        @DisplayName("Caso 1 - Usuario do tipo Cliente")
        void obterTipoCliente() {
            Usuario cliente = criarCliente("Carla", "carla@email.com", "123.456.789-01");
            assertEquals(Cliente.TIPO, Usuario.obterTipo(cliente));
        }

        @Test
        @DisplayName("Caso 2 - Usuario do tipo Administrador")
        void obterTipoAdministrador() {
            Usuario administrador = criarAdministrador("Ana", "ana@email.com");

            assertEquals(Administrador.TIPO, Usuario.obterTipo(administrador));
        }
    }

    @Nested
    @DisplayName("PL57 - Validar método obterTipo com dados inválidos")
    class obterTipoInvalido {

        @Test
        @DisplayName("Caso 1 - Usuário inexistente")
        void obterTipoUsuarioInexistente() {
            assertThrows(IllegalArgumentException.class,
                    () -> Usuario.obterTipo(null));
        }

        @Test
        @DisplayName("Caso 2 - Usuário sem tipo cadastrado (genérico)")
        void emailInvalidoSemArroba() {
            Usuario usuario = criarUsuario("Carla", "carla@email.com");
            assertThrows(IllegalArgumentException.class,
                    () -> Usuario.obterTipo(usuario));
        }
    }

}