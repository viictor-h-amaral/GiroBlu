package service;

import java.io.IOException;

import auxiliares.TipoOperacaoCarteira;
import exceptions.ValorRecargaInvalidoException;
import model.Carteira;
import model.OperacaoCarteira;
import repository.repositories.CarteiraRepository;
import repository.repositories.OperacaoCarteiraRepository;

public class CarteiraService {

    public void realizarRecarga(Carteira carteira, double valor)
            throws ValorRecargaInvalidoException, IOException {
        validarCarteira(carteira);
        carteira.realizarRecarga(valor);
        registrarOperacao(carteira, TipoOperacaoCarteira.CREDITO, valor);
    }

    public void realizarPagamento(Carteira carteira, double valor) throws IOException {
        validarCarteira(carteira);
        carteira.realizarPagamento(valor);
        registrarOperacao(carteira, TipoOperacaoCarteira.DEBITO, valor);
    }

    private void registrarOperacao(Carteira carteira, TipoOperacaoCarteira tipoOperacao, double valor)
            throws IOException {
        OperacaoCarteira operacao = OperacaoCarteira.criarOperacaoCarteira(carteira, tipoOperacao, valor);
        CarteiraRepository.getInstance().update(carteira);
        OperacaoCarteiraRepository.getInstance().insert(operacao);
    }

    private void validarCarteira(Carteira carteira) {
        if (carteira == null || carteira.getCodigo() == null) {
            throw new IllegalArgumentException("A carteira deve existir e estar salva antes da operação.");
        }
    }
}
