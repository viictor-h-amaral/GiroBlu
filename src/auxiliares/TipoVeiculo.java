package auxiliares;

import model.BicicletaEletrica;
import model.BicicletaMecanica;
import model.PatineteEletrico;

public enum TipoVeiculo {
    BICICLETA_MECANICA(BicicletaMecanica.MODELO),
    BICICLETA_ELETRICA(BicicletaEletrica.MODELO),
    PATINETE_ELETRICO(PatineteEletrico.MODELO);

    private final String descricao;

    TipoVeiculo(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }

    public double getValorDesbloqueio() {
        switch (this) {
            case BICICLETA_MECANICA:
                return BicicletaMecanica.VALOR_DESBLOQUEIO;
            case BICICLETA_ELETRICA:
                return BicicletaEletrica.VALOR_DESBLOQUEIO;
            case PATINETE_ELETRICO:
                return PatineteEletrico.VALOR_DESBLOQUEIO;
            default:
                throw new IllegalStateException("Tipo de veículo inválido.");
        }
    }

    public double getValorPorMinuto() {
        switch (this) {
            case BICICLETA_MECANICA:
                return BicicletaMecanica.VALOR_POR_MINUTO;
            case BICICLETA_ELETRICA:
                return BicicletaEletrica.VALOR_POR_MINUTO;
            case PATINETE_ELETRICO:
                return PatineteEletrico.VALOR_POR_MINUTO;
            default:
                throw new IllegalStateException("Tipo de veículo inválido.");
        }
    }

    public boolean isEletrico() {
        return this != BICICLETA_MECANICA;
    }
}