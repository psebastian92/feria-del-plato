package com.app.persistencia;

import java.util.List;

import com.app.logica.Cliente;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.TypedQuery;

public class ClienteJpaController {

    // "Fábrica" de conexiones (EntityManagerFactory).
    // Se usa para crear EntityManager, que son los que realmente hablan con la BD.
    private EntityManagerFactory emf = null;

    // En el constructor indicamos la unidad de persistencia definida en persistence.xml
    // Recomendación: llamarla "feriaPU"
    public ClienteJpaController() {
        emf = Persistence.createEntityManagerFactory("feriaPU");
    }

    // Devuelve un EntityManager (la conexión activa a la BD)
    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    // ===========================
    //        CREAR
    // ===========================
    public void crear(Cliente cliente) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(cliente);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            if (em != null) em.close();
        }
    }

    // ===========================
    //        BUSCAR UNO
    // ===========================
    public Cliente buscarUnoSolo(int id) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            return em.find(Cliente.class, id);
        } finally {
            if (em != null) em.close();
        }
    }

    // ===========================
    //        BUSCAR TODOS
    // ===========================
    public List<Cliente> buscarTodos() {
        EntityManager em = getEntityManager();
        try {
            // Consulta JPQL: trae todos los alumnos
            String jpql = "SELECT c FROM Cliente c";
            TypedQuery<Cliente> query = em.createQuery(jpql, Cliente.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    // ===========================
    //        ELIMINAR
    // ===========================
    public void destruir(int id) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Cliente cliente = em.find(Cliente.class, id);
            if (cliente != null) {
                em.remove(cliente);
            }
            em.getTransaction().commit();
            System.out.println("Cliente eliminado con éxito!");
        } finally {
            if (em != null) em.close();
        }
    }

    // ===========================
    //        EDITAR
    // ===========================
    public void editar(Cliente cliente) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.merge(cliente);
            em.getTransaction().commit();
        } finally {
            if (em != null) em.close();
        }
    }
}
