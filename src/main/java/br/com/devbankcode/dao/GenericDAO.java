package br.com.devbankcode.dao;

import br.com.devbankcode.util.JPAUtil;

import javax.persistence.EntityManager;
import java.util.List;

public abstract class GenericDAO<T> {
    private Class<T> classe;

    public GenericDAO(Class<T> classe) {
        this.classe = classe;
    }

    public void salvar(T entidade) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            em.persist(entidade);
            em.getTransaction().commit();
        } finally {
            em.close();
        }
    }

    public T buscarPorId(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.find(classe, id);
        } finally {
            em.close();
        }
    }

    public List<T> listarTodos() {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            return em.createQuery("FROM " + classe.getSimpleName(), classe)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    public T atualizar(T entidade) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            em.getTransaction().begin();
            T atualizado = em.merge(entidade);
            em.getTransaction().commit();
            return atualizado;
        } finally {
            em.close();
        }
    }

    public void remover(Long id) {

        EntityManager em = JPAUtil.getEntityManager();

        try {
            T entidade = em.find(classe, id);

            if (entidade != null) {
                em.getTransaction().begin();
                em.remove(entidade);
                em.getTransaction().commit();
            }
        } finally {
            em.close();
        }
    }
}
