package service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import auxiliares.TipoOperacaoManutensivel;
import exceptions.VeiculoEmUsoException;
import exceptions.VeiculoNaoEmManutencaoException;
import model.Administrador;
import model.OperacaoManutensivel;
import model.Veiculo;
import model.VeiculoEletrico;
import repository.repositories.OperacaoManutensivelRepository;
import repository.repositories.VeiculoRepository;

public class ManutensivelService {

    public void enviarParaManutencao(Veiculo veiculo, Administrador administrador) throws VeiculoEmUsoException {
        validarVeiculo(veiculo);
        veiculo.enviarParaManutencao();
        registrarOperacao(veiculo, administrador, TipoOperacaoManutensivel.ENVIAR_MANUTENCAO);
    }

    public void retornarManutencao(Veiculo veiculo, Administrador administrador)
            throws VeiculoNaoEmManutencaoException {
        veiculo.retornarManutencao();
        registrarOperacao(veiculo, administrador, TipoOperacaoManutensivel.RETORNAR_MANUTENCAO);
    }

    public void recarregarBateria(VeiculoEletrico veiculo, Administrador administrador) throws VeiculoEmUsoException {
        veiculo.enviarParaManutencao();
        veiculo.recarregarBateria();
        registrarOperacao(veiculo, administrador, TipoOperacaoManutensivel.CARREGAR_BATERIA);
    }

    public void enviarTodosParaManutencao(List<Veiculo> veiculos, Administrador administrador)
            throws VeiculoEmUsoException {
        List<String> erros = new ArrayList<>();
        for (Veiculo veiculo : veiculos) {
            try {
                enviarParaManutencao(veiculo, administrador);
            } catch (VeiculoEmUsoException e) {
                erros.add("modelo: " + veiculo.getModelo() + ", código: " + veiculo.getCodigo());
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        }
        if (!erros.isEmpty()) {
            throw new VeiculoEmUsoException("Os seguintes veículos não puderam ser enviados para manutenção: " + erros);
        }
    }

    private void registrarOperacao(Veiculo veiculo, Administrador administrador,
            TipoOperacaoManutensivel tipoOperacao) {
        try {
            var operacao = OperacaoManutensivel.criarOperacaoManutensivel(veiculo, tipoOperacao, administrador);
            VeiculoRepository.getInstance().update(veiculo);
            OperacaoManutensivelRepository.getInstance().insert(operacao);
        } catch (IOException e) {
            throw new IllegalStateException("Não foi possível registrar a operação de manutenção.", e);
        } catch (Exception e) {
            throw new IllegalStateException("Não foi possível registrar a operação de manutenção.", e);
        }
    }

    private void validarVeiculo(Veiculo veiculo){
        if (veiculo == null || veiculo.getCodigo() == null) {
            throw new IllegalArgumentException("O veículo deve existir e estar salvo antes da operação.");
        }
    }
}
