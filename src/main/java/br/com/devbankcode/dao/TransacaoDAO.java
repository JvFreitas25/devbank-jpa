package br.com.devbankcode.dao;

import br.com.devbankcode.model.Transacao;
import br.com.devbankcode.util.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public class TransacaoDAO {

    public void salvar(Transacao transacao) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(transacao);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public Transacao buscarPorId(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(Transacao.class, id);
        } finally {
            em.close();
        }
    }

    public List<Transacao> buscarPorConta(Long contaId){
        EntityManager em = JPAUtil.getEntityManager();

        try{
            return em.createQuery("SELECT t FROM Transacao t " +
                                    "WHERE t.contaOrigem.id = :id " +
                                    "ORDER BY t.data DESC",
                                    Transacao.class)
                                    .setParameter("id", contaId)
                                    .getResultList();

        } finally {
            em.close();
        }
    }

    public List<Transacao> listarTodas() {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery("FROM Transacao", Transacao.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {
        EntityManager em = JPAUtil.getEntityManager();

        try {
            Transacao t = em.find(Transacao.class, id);

            if (t != null) {
                em.getTransaction().begin();
                em.remove(t);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }

    public Double totalMovimentado(Long contaId){
        EntityManager em = JPAUtil.getEntityManager();

        try{
            return em.createQuery("SELECT SUM(t.valor) FROM Transacao t " +
                                    "WHERE t.contaOrigem.id = :id",
                                    Double.class)
                                    .setParameter("id", contaId)
                                    .getSingleResult();
        } finally {
            em.close();
        }
    }
}
