package Services;


import DrzaveGradovi.Drzava;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;

@Dependent
public class DrzavaServices {

    @Inject
    private EntityManager em;


    @Transactional
    public Drzava createDrzava(Drzava drzava){
        return em.merge(drzava);
    }

    @Transactional
    public List<Drzava> getAllDrzave(){
        return em.createQuery("Select d from Drzava d" , Drzava.class).getResultList();
    }
}
