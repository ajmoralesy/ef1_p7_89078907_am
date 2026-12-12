package uce.edu.ec.com.evaluacion.infraestructure.persistence.repository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import uce.edu.ec.com.evaluacion.domain.model.Auditoria;
import uce.edu.ec.com.evaluacion.domain.repository.AuditoriaRepository;

@ApplicationScoped
@Transactional
public class AuditoriaRepositoryImpl implements AuditoriaRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Auditoria auditoria) {
        this.entityManager.persist(auditoria);
    }

}
