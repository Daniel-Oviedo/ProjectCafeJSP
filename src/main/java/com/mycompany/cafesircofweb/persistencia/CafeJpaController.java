
package com.mycompany.cafesircofweb.persistencia;

import com.mycompany.cafesircofweb.logica.Cafe;
import com.mycompany.cafesircofweb.persistencia.exceptions.NonexistentEntityException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import java.io.Serializable;
import jakarta.persistence.Query;
import jakarta.persistence.EntityNotFoundException;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import java.util.List;


public class CafeJpaController implements Serializable {

    public CafeJpaController(EntityManagerFactory emf) {
        this.emf = emf;
    }
    private EntityManagerFactory emf = null;

    public EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
    
     public CafeJpaController() {
       emf = Persistence.createEntityManagerFactory("sircofPU");
    }

    public void create(Cafe cafe) {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(cafe);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void edit(Cafe cafe) throws NonexistentEntityException, Exception {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            cafe = em.merge(cafe);
            em.getTransaction().commit();
        } catch (Exception ex) {
            String msg = ex.getLocalizedMessage();
            if (msg == null || msg.length() == 0) {
                int id = cafe.getId();
                if (findCafe(id) == null) {
                    throw new NonexistentEntityException("The cafe with id " + id + " no longer exists.");
                }
            }
            throw ex;
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public void destroy(int id) throws NonexistentEntityException {
        EntityManager em = null;
        try {
            em = getEntityManager();
            em.getTransaction().begin();
            Cafe cafe;
            try {
                cafe = em.getReference(Cafe.class, id);
                cafe.getId();
            } catch (EntityNotFoundException enfe) {
                throw new NonexistentEntityException("The cafe with id " + id + " no longer exists.", enfe);
            }
            em.remove(cafe);
            em.getTransaction().commit();
        } finally {
            if (em != null) {
                em.close();
            }
        }
    }

    public List<Cafe> findCafeEntities() {
        return findCafeEntities(true, -1, -1);
    }

    public List<Cafe> findCafeEntities(int maxResults, int firstResult) {
        return findCafeEntities(false, maxResults, firstResult);
    }

    private List<Cafe> findCafeEntities(boolean all, int maxResults, int firstResult) {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            cq.select(cq.from(Cafe.class));
            Query q = em.createQuery(cq);
            if (!all) {
                q.setMaxResults(maxResults);
                q.setFirstResult(firstResult);
            }
            return q.getResultList();
        } finally {
            em.close();
        }
    }

    public Cafe findCafe(int id) {
        EntityManager em = getEntityManager();
        try {
            return em.find(Cafe.class, id);
        } finally {
            em.close();
        }
    }

    public int getCafeCount() {
        EntityManager em = getEntityManager();
        try {
            CriteriaQuery cq = em.getCriteriaBuilder().createQuery();
            Root<Cafe> rt = cq.from(Cafe.class);
            cq.select(em.getCriteriaBuilder().count(rt));
            Query q = em.createQuery(cq);
            return ((Long) q.getSingleResult()).intValue();
        } finally {
            em.close();
        }
    }
    
}
