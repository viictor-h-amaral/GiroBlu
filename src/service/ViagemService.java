package service;

import java.io.IOException;

import exceptions.EstacaoLotadaException;
import exceptions.PeriodoInvalidoException;
import exceptions.ProblemaViagemException;
import exceptions.VeiculoNaoEmViagemException;
import model.Cliente;
import model.Estacao;
import model.Veiculo;
import model.Viagem;
import repository.repositories.UsuarioRepository;
import repository.repositories.VeiculoRepository;
import repository.repositories.ViagemRepository;

public class ViagemService {

    public Viagem iniciarViagem(Cliente cliente, Veiculo veiculo) throws ProblemaViagemException, IOException {
        validarObrigatorio(cliente, "O cliente");
        validarObrigatorio(veiculo, "O veículo");

        Viagem viagem = Viagem.criarViagem(cliente, veiculo);
        ViagemRepository.getInstance().insert(viagem);
        return viagem;
    }

    public Viagem finalizarViagem(Viagem viagem, Estacao estacaoDestino) throws VeiculoNaoEmViagemException, EstacaoLotadaException,
            PeriodoInvalidoException, IOException {
        validarObrigatorio(viagem, "A viagem");
        validarObrigatorio(estacaoDestino, "A estação de destino");

        viagem.finalizarViagem(estacaoDestino);

        double valor = viagem.calcularValorViagem();
        new CarteiraService().realizarPagamento(viagem.getViajante().getCarteira(), valor);

        VeiculoRepository.getInstance().update(viagem.getVeiculo());
        UsuarioRepository.getInstance().update(viagem.getViajante());
        ViagemRepository.getInstance().update(viagem);

        return viagem;
    }

    private void validarObrigatorio(Object valor, String nome) {
        if (valor == null) {
            throw new IllegalArgumentException(nome + " não pode ser nulo.");
        }
    }
}
