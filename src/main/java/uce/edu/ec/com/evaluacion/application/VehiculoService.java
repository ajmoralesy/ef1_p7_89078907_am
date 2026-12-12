package uce.edu.ec.com.evaluacion.application;

import java.util.List;
import java.util.Optional;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.com.evaluacion.domain.model.Vehiculo;
import uce.edu.ec.com.evaluacion.domain.repository.VehiculoRepository;
import uce.edu.ec.com.evaluacion.infraestructure.interceptor.MedirTiempo;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepository vehiculoRepository;

    public void guardar(Vehiculo vehiculo) {
        this.vehiculoRepository.create(vehiculo);
    }

    public Vehiculo buscarPorId(Integer id) {
        return this.vehiculoRepository.read(id);
    }

    public void actualizars(Vehiculo vehiculo) {
        this.vehiculoRepository.update(vehiculo);
    }

    public void eliminar(Integer id) {
        this.vehiculoRepository.delete(id);
    }

    @MedirTiempo
    public Optional<Vehiculo> buscarPorPlaca(String placa) {
        return this.vehiculoRepository.readByPlaca(placa);
    }

    @MedirTiempo
    public List<Vehiculo> listarVehiculoPrecio(Double precio) {
        return this.vehiculoRepository.readAllValor(precio);
    }

}
