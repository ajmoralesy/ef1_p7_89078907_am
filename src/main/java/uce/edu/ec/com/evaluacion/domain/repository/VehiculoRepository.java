package uce.edu.ec.com.evaluacion.domain.repository;

import java.util.List;
import java.util.Optional;

import uce.edu.ec.com.evaluacion.domain.model.Vehiculo;

public interface VehiculoRepository {

    public void create(Vehiculo vehiculo);

    public Vehiculo read(Integer id);

    public void update(Vehiculo vehiculo);

    public void delete(Integer id);

    //Jpql
    public Optional<Vehiculo> readByPlaca(String placa);
    
    //native query
    public List<Vehiculo> readAllValor (Double precio);
    
    //criteria query

    public List<Vehiculo> readFiltro(String marca, String modelo, Integer anioFabricacion,Double precio);
}
