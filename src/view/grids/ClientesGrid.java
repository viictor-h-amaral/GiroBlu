package view.grids;

import java.io.IOException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

import model.Cliente;
import model.Usuario;
import repository.repositories.UsuarioRepository;
import view.framework.components.grid.Grid;

public class ClientesGrid extends Grid<Usuario> {

    public ClientesGrid() throws IOException {
        super("CLIENTES", UsuarioRepository.getInstance(),
                "Código", "Nome", "Email", "CPF", "Plano", "Saldo carteira", "Situação da viagem");
        atualizar();
    }

    @Override
    protected List<Usuario> filtrarEntidades(List<Usuario> registros) {
        return registros.stream()
                .filter(Cliente.class::isInstance)
                .toList();
    }

    @Override
    protected Object[] obterValores(Usuario entidade) {
        if (!(entidade instanceof Cliente cliente)) {
            throw new IllegalArgumentException("A grid de clientes só aceita usuários do tipo Cliente.");
        }

        NumberFormat formatoMoeda = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("pt-BR"));
        return new Object[] {
                cliente.getCodigo(),
                cliente.getNome(),
                cliente.getEmail(),
                cliente.getCpf(),
                cliente.getPlano().getNome(),
                formatoMoeda.format(cliente.getCarteira().getSaldo()),
                cliente.isEmViagem() ? "Em viagem" : "Disponível"
        };
    }
}
