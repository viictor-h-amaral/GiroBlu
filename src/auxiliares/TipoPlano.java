package auxiliares;

import model.Planos.PlanoAvulso;
import model.Planos.PlanoMensal;
import model.Planos.PlanoUniversitario;

public enum TipoPlano {

    PLANO_AVULSO(PlanoAvulso.NOME),
    PLANO_UNIVERSITARIO(PlanoUniversitario.NOME),
    PLANO_MENSAL(PlanoMensal.NOME);

    private final String descricao;

    TipoPlano(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }

    public double getValorMensal() {
        switch (this) {
            case PLANO_AVULSO:
                return 0;
            case PLANO_UNIVERSITARIO:
                return 0;
            case PLANO_MENSAL:
                return PlanoMensal.MENSALIDADE;
            default:
                throw new IllegalStateException("Tipo de veículo inválido.");
        }
    }
}