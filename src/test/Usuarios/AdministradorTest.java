package test.Usuarios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import model.Administrador;


class AdministradorTest {

    private Administrador criarAdministrador(String nome, String email, int codigoAcesso) {
        return Administrador.criarAdministrador(nome, email, codigoAcesso);
    }

    @Nested
    @DisplayName("PL70 - Validar construtor de criação de Administrador com dados válidos")
    class ConstrutorCriacaoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um administrador com Nome válido")
        void nomeValido() {
            Administrador administrador = criarAdministrador("Bruno", "bruno@giroblu.com", 1234);

            assertEquals("Bruno", administrador.getNome());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um administrador com Email válido")
        void emailValido() {
            Administrador administrador = criarAdministrador("Bruno", "bruno@giroblu.com", 1234);

            assertEquals("bruno@giroblu.com", administrador.getEmail());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um administrador com Código de Acesso válido")
        void codigoAcessoValido() {
            Administrador administrador = criarAdministrador("Bruno", "bruno@giroblu.com", 1234);

            assertEquals(1234, administrador.getCodigoAcesso());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um administrador com Código de Acesso válido (limite mínimo)")
        void codigoAcessoValidoLimiteMinimo() {
            Administrador administrador = criarAdministrador("Bruno", "bruno@giroblu.com", 1);

            assertEquals(1, administrador.getCodigoAcesso());
        }
    }

    @Nested
    @DisplayName("PL71 - Validar construtor de criação de Administrador com dados inválidos")
    class ConstrutorCriacaoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um administrador com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador(" ", "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um administrador com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador(null, "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 3 - inserindo um administrador com Email inválido")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador("Bruno", " ", 1234));
        }

        @Test
        @DisplayName("Caso 4 - inserindo um administrador com Email inválido")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador("Bruno", null, 1234));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um administrador com Email sem arroba")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador("Bruno", "brunogiroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um administrador com Código de Acesso inválido")
        void codigoAcessoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador("Bruno", "bruno@giroblu.com", 0));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um administrador com Código de Acesso inválido")
        void codigoAcessoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> criarAdministrador("Bruno", "bruno@giroblu.com", -1));
        }
    }

    private Administrador carregarAdministrador(int codigo, String nome, String email, int codigoAcesso) {
        return Administrador.carregarAdministrador(codigo, nome, email, codigoAcesso);
    }

    @Nested
    @DisplayName("PL72 - Validar construtor de carregamento de Administrador do Banco de Dados com dados válidos")
    class ConstrutorCarregarDoBancoValido {

        @Test
        @DisplayName("Caso 1 - inserindo um código válido")
        void codigoValido() {
            Administrador administrador = carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);

            assertEquals(1, administrador.getCodigo());
        }

        @Test
        @DisplayName("Caso 2 - inserindo um administrador com Nome válido")
        void nomeValido() {
            Administrador administrador = carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);

            assertEquals("Bruno", administrador.getNome());
        }

        @Test
        @DisplayName("Caso 3 - inserindo um administrador com Email válido")
        void emailValido() {
            Administrador administrador = carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);

            assertEquals("bruno@giroblu.com", administrador.getEmail());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um administrador com Código de Acesso válido")
        void codigoAcessoValido() {
            Administrador administrador = carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);

            assertEquals(1234, administrador.getCodigoAcesso());
        }
    }

    @Nested
    @DisplayName("PL73 - Validar construtor de carregamento de Administrador do Banco de Dados com dados inválidos")
    class ConstrutorCarregarDoBancoInvalido {

        @Test
        @DisplayName("Caso 1 - inserindo um código inválido")
        void codigoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(0, "Bruno", "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 2 - inserindo um código inválido")
        void codigoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(-1, "Bruno", "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 3 - tentar atribuir um novo código a um objeto já carregado")
        void novoCodigoEmAdministradorCarregado() {
            Administrador administrador = carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 1234);
            assertThrows(IllegalArgumentException.class, () -> {
                administrador.setCodigo(2);
            });
            assertEquals(1, administrador.getCodigo());
        }

        @Test
        @DisplayName("Caso 4 - inserindo um administrador com Nome inválido")
        void nomeInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, " ", "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 5 - inserindo um administrador com Nome inválido")
        void nomeInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, null, "bruno@giroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 6 - inserindo um administrador com Email inválido")
        void emailInvalidoBranco() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, "Bruno", " ", 1234));
        }

        @Test
        @DisplayName("Caso 7 - inserindo um administrador com Email inválido")
        void emailInvalidoNull() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, "Bruno", null, 1234));
        }

        @Test
        @DisplayName("Caso 8 - inserindo um administrador com Email sem arroba")
        void emailInvalidoSemArroba() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, "Bruno", "brunogiroblu.com", 1234));
        }

        @Test
        @DisplayName("Caso 9 - inserindo um administrador com Código de Acesso inválido")
        void codigoAcessoInvalidoZero() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, "Bruno", "bruno@giroblu.com", 0));
        }

        @Test
        @DisplayName("Caso 10 - inserindo um administrador com Código de Acesso inválido")
        void codigoAcessoInvalidoNegativo() {
            assertThrows(IllegalArgumentException.class,
                    () -> carregarAdministrador(1, "Bruno", "bruno@giroblu.com", -1));
        }
    }
}