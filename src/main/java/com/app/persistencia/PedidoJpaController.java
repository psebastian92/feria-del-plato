package com.app.persistencia;

import java.util.List;
import com.app.logica.Pedido;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class PedidoJpaController {

    // Fábrica de conexiones
    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("feriaPU");

    // Devuelve un EntityManager para operar con la base
    private EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // ===========================
    //          CREAR
    // ===========================
    public void crear(Pedido pedido) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(pedido);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          EDITAR
    // ===========================
    public void editar(Pedido pedido) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(pedido);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          ELIMINAR
    // ===========================
    public void destruir(int id) {
        EntityManager em = getEntityManager();
        try {
            em.getTransaction().begin();
            Pedido pedido = em.find(Pedido.class, id);
            if (pedido != null) {
                em.remove(pedido);
            }
            em.getTransaction().commit();
            System.out.println("Pedido eliminado con éxito!");
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // ===========================
    //          BUSCAR UNO
    // ===========================
    public Pedido buscarUnoSolo(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Pedido.class, id);
        } finally {
            em.close();
        }
    }

    // ===========================
    //          BUSCAR TODOS
    // ===========================
    public List<Pedido> buscarTodos() {
        EntityManager em = getEntityManager();
        try {
            String jpql = "SELECT p FROM Pedido p";
            TypedQuery<Pedido> query = em.createQuery(jpql, Pedido.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
}
