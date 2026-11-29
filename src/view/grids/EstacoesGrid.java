package view.grids;

import java.io.IOException;

import model.Estacao;
import repository.repositories.EstacaoRepository;
import view.framework.components.grid.Grid;

public class EstacoesGrid extends Grid<Estacao> {

    public EstacoesGrid() throws IOException {
        super("ESTAÇÕES", EstacaoRepository.getInstance(),
                "Código", "Nome", "Limite vagas", "Veículos estacionados",
                "Estado", "Cidade", "Logradouro", "Número");
        atualizar();
    }

    @Override
    protected Object[] obterValores(Estacao entidade) {
        return new Object[] {
                entidade.getCodigo(),
                entidade.getNome(),
                entidade.getLimiteVagas(),
                entidade.quantidadeVeiculosEstacionados(),
                entidade.getEstado(),
                entidade.getCidade(),
                entidade.getLogradouro(),
                entidade.getNumero()
        };
    }
}
