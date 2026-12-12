package uce.edu.ec.com.evaluacion.infraestructure.persistence.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;
import uce.edu.ec.com.evaluacion.domain.model.Vehiculo;
import uce.edu.ec.com.evaluacion.domain.repository.VehiculoRepository;

@ApplicationScoped
@Transactional
public class VehiculoRepositoryImpl implements VehiculoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void create(Vehiculo vehiculo) {
        this.entityManager.persist(vehiculo);
    }

    @Override
    public Vehiculo read(Integer id) {
        return this.entityManager.find(Vehiculo.class, id);
    }

    @Override
    public void update(Vehiculo vehiculo) {
        this.entityManager.merge(vehiculo);
    }

    @Override
    public void delete(Integer id) {
        Vehiculo vehiculo = this.read(id);
        this.entityManager.remove(vehiculo);
    }

    @Override
    public Optional<Vehiculo> readByPlaca(String placa) {
        TypedQuery<Vehiculo> miQuery = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        miQuery.setParameter("placa", placa);
        Vehiculo vehiculo = null;
        if (!miQuery.getResultList().isEmpty()) {
            vehiculo = miQuery.getResultList().get(0);
        }
        return Optional.ofNullable(vehiculo);
    }

    @Override
    public List<Vehiculo> readAllValor(Double precio) {
        Query miQuery = this.entityManager.createNativeQuery("SELECT * FROM vehiculos WHERE vh_precio > :precio",
                Vehiculo.class);
        miQuery.setParameter("precio", precio);
        return miQuery.getResultList();
    }

    @Override
    public List<Vehiculo> readFiltro(String marca, String modelo, Integer anioFabricacion, Double precio) {
        CriteriaBuilder builder = this.entityManager.getCriteriaBuilder();
        CriteriaQuery<Vehiculo> query = builder.createQuery(Vehiculo.class);
        Root<Vehiculo> entidad = query.from(Vehiculo.class);

        List<Predicate> condiciones = new ArrayList<>();

        if (marca != null) {
            // Predicate condicion = query.equal(entidad.get("marca"),marca);
        }
        if (modelo != null) {
            // Predicate condicion = query.equal(entidad.get("modelo"),modelo);
        }
        if (anioFabricacion != null) {
            // Predicate condicion =
        }

        TypedQuery<Vehiculo> miQuery = this.entityManager.createQuery("SELECT v FROM Vehiculo v WHERE v.placa = :placa",
                Vehiculo.class);
        return miQuery.getResultList();
    }
}
