package br.com.devbankcode.service;

import br.com.devbankcode.dao.ContaDAO;
import br.com.devbankcode.dao.TransacaoDAO;
import br.com.devbankcode.model.*;

import java.time.LocalDateTime;
import java.util.List;

public class ContaService {
    private ContaDAO contaDAO = new ContaDAO();
    private TransacaoDAO transacaoDAO = new TransacaoDAO();

    public void depositar(Long contaId, double valor){
        if(valor <= 0){
            throw new RuntimeException("Valor deve ser maior que zero");
        }

        Conta conta = contaDAO.buscarPorId(contaId);

        if(conta == null || !conta.isAtiva()){
            throw new RuntimeException("Conta inválida ou inativa");
        }

        conta.setSaldo(conta.getSaldo() + valor);

        Deposito deposito = new Deposito();
        deposito.setValor(valor);
        deposito.setData(LocalDateTime.now());
        deposito.setContaOrigem(conta);

        transacaoDAO.salvar(deposito);
        contaDAO.atualizar(conta);
    }

    public void sacar(Long contaId, double valor){
        if(valor <= 0){
            throw new RuntimeException("Valor deve ser maior que zero");
        }

        Conta conta = contaDAO.buscarPorId(contaId);

        if(conta == null || !conta.isAtiva()){
            throw new RuntimeException("Conta inválida ou inativa");
        }

        if(conta.getSaldo() < valor){
            throw new RuntimeException("Saldo insuficiente");
        }

        conta.setSaldo(conta.getSaldo() - valor);

        Saque saque = new Saque();
        saque.setValor(valor);
        saque.setData(LocalDateTime.now());
        saque.setContaOrigem(conta);

        transacaoDAO.salvar(saque);
        contaDAO.atualizar(conta);
    }

    public void transferir(Long origemId, Long destinoId, double valor) {

        if (origemId.equals(destinoId)) {
            throw new RuntimeException("Não pode transferir para a mesma conta");
        }

        if (valor <= 0) {
            throw new RuntimeException("Valor inválido");
        }

        Conta origem = contaDAO.buscarPorId(origemId);
        Conta destino = contaDAO.buscarPorId(destinoId);

        if (origem == null || destino == null) {
            throw new RuntimeException("Conta não encontrada");
        }

        if (!origem.isAtiva() || !destino.isAtiva()) {
            throw new RuntimeException("Conta inativa");
        }

        if (valor > origem.getSaldo()) {
            throw new RuntimeException("Saldo insuficiente");
        }

        origem.setSaldo(origem.getSaldo() - valor);
        destino.setSaldo(destino.getSaldo() + valor);

        Transferencia t = new Transferencia();
        t.setValor(valor);
        t.setData(LocalDateTime.now());
        t.setContaOrigem(origem);
        t.setContaDestino(destino);

        transacaoDAO.salvar(t);
        contaDAO.atualizar(origem);
        contaDAO.atualizar(destino);
    }

    public List<Transacao> extrato(Long contaId) {
        return transacaoDAO.buscarPorConta(contaId);
    }
}
