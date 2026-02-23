package br.com.devbankcode.app;

import br.com.devbankcode.dao.ClienteDAO;
import br.com.devbankcode.dao.ContaDAO;
import br.com.devbankcode.dao.TransacaoDAO;
import br.com.devbankcode.model.Cliente;
import br.com.devbankcode.model.Conta;
import br.com.devbankcode.model.TipoConta;
import br.com.devbankcode.model.Transacao;
import br.com.devbankcode.service.ContaService;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("===== INICIANDO DEV BANK =====");

        ClienteDAO clienteDAO = new ClienteDAO();
        ContaDAO contaDAO = new ContaDAO();
        TransacaoDAO transacaoDAO = new TransacaoDAO();
        ContaService contaService = new ContaService();

        // CRIANDO CLIENTES

        Cliente joao = new Cliente("João Victor", "12345678900", "joao@email.com");
        Cliente maria = new Cliente("Maria Silva", "98765432100", "maria@email.com");

        clienteDAO.salvar(joao);
        clienteDAO.salvar(maria);

        System.out.println("Clientes criados!");

        // CRIANDO CONTAS

        Conta contaJoao = new Conta(joao, "0001", TipoConta.CORRENTE);
        Conta contaMaria = new Conta(maria, "0002", TipoConta.POUPANCA);

        contaDAO.salvar(contaJoao);
        contaDAO.salvar(contaMaria);

        System.out.println("Contas criadas!");

        // OPERAÇÕES

        contaService.depositar(contaJoao.getId(), 1000);
        System.out.println("Depósito realizado na conta João");

        contaService.transferir(contaJoao.getId(), contaMaria.getId(), 300);
        System.out.println("Transferência realizada");

        contaService.sacar(contaMaria.getId(), 100);
        System.out.println("Saque realizado");

        // MOSTRANDO SALDOS

        Conta contaJoaoAtualizada = contaDAO.buscarPorId(contaJoao.getId());
        Conta contaMariaAtualizada = contaDAO.buscarPorId(contaMaria.getId());

        System.out.println("Saldo João: " + contaJoaoAtualizada.getSaldo());
        System.out.println("Saldo Maria: " + contaMariaAtualizada.getSaldo());

        // EXTRATO

        System.out.println("\n===== EXTRATO JOÃO =====");

        List<Transacao> extratoJoao = transacaoDAO.buscarPorConta(contaJoao.getId());

        for (Transacao t : extratoJoao) {
            System.out.println(
                    t.getClass().getSimpleName() +
                            " | Valor: " + t.getValor() +
                            " | Data: " + t.getData()
            );
        }

        System.out.println("\n===== SISTEMA FINALIZADO =====");
    }
}