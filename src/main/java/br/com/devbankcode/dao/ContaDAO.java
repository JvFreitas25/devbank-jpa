package br.com.devbankcode.dao;

import br.com.devbankcode.model.Conta;
import br.com.devbankcode.util.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public class ContaDAO extends GenericDAO<Conta>{

    public ContaDAO() {
        super(Conta.class);
    }

    public Conta buscarPorNumero(String numero) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery(
                            "SELECT c FROM Conta c WHERE c.numero = :numero",
                            Conta.class)
                    .setParameter("numero", numero)
                    .getSingleResult();
        } finally {
            em.close();
        }
    }

    public List<Conta> buscarPorCliente(Long clienteId){
        EntityManager em = JPAUtil.getEntityManager();

        try{
            return em.createQuery(
                    "SELECT c FROM Conta WHERE c.cliente.id = :id", Conta.class)
                    .setParameter("id", clienteId)
                    .getResultList();
        } finally {
            em.close();
        }
    }

}
