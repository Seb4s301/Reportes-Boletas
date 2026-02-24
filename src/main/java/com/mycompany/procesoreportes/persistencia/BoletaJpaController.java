package com.mycompany.procesoreportes.persistencia;

import com.mycompany.procesoreportes.logica.Boleta;
import com.mycompany.procesoreportes.persistencia.exceptions.NonexistentEntityException;
import java.io.Serializable;
import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import javax.persistence.EntityNotFoundException;
import javax.persistence.Persistence;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Root;

public class BoletaJpaController implements Serializable {
    
    public BoletaJpaController(EntityManagerFactory emf){
        this.emf = emf;
    }

    public BoletaJpaController() {
        emf = Persistence.createEntityManagerFactory("ProcesoReportesPU");
    }
    
    private EntityManagerFactory emf = null;
    
    public EntityManager getEntityManager(){
        return emf.createEntityManager();
    }
    
    public void create(Boleta boleta){
        EntityManager em = null;
        try{
            em = getEntityManager();
            em.getTransaction().begin();
            em.persist(boleta);
            em.getTransaction().commit();
        } finally{
            if(em != null){
                em.close();
            }
        }
    }
    
}