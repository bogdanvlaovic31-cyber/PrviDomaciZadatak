package Services;

import DrzaveGradovi.Gradovi;
import jakarta.enterprise.context.Dependent;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

import java.util.List;

@Dependent
public class GradoviServices {


    @Inject
    private EntityManager em;

    @Transactional
    public Gradovi createGrad(Gradovi gradovi){
        return em.merge(gradovi);
    }

    @Transactional
    public List<Gradovi> getAllGradovi(){
        return em.createNamedQuery(Gradovi.GET_ALL_GRADOVI, Gradovi.class).getResultList();
    }

}
