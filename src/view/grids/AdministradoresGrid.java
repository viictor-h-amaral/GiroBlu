package view.grids;

import java.io.IOException;
import java.util.List;

import model.Administrador;
import model.Usuario;
import repository.repositories.UsuarioRepository;
import view.framework.components.grid.Grid;

public class AdministradoresGrid extends Grid<Usuario> {

    public AdministradoresGrid() throws IOException {
        super("ADMINISTRADORES", UsuarioRepository.getInstance(),
                "Código", "Nome", "Email", "Código de acesso");
        atualizar();
    }

    @Override
    protected List<Usuario> filtrarEntidades(List<Usuario> registros) {
        return registros.stream()
                .filter(Administrador.class::isInstance)
                .toList();
    }

    @Override
    protected Object[] obterValores(Usuario entidade) {
        if (!(entidade instanceof Administrador administrador)) {
            throw new IllegalArgumentException("A grid de administradores só aceita usuários do tipo Administrador.");
        }

        return new Object[] {
                administrador.getCodigo(),
                administrador.getNome(),
                administrador.getEmail(),
                administrador.getCodigoAcesso()
        };
    }
}
