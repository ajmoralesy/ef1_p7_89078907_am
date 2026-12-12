package uce.edu.ec.com;

import java.util.List;
import java.util.Optional;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import uce.edu.ec.com.evaluacion.application.VehiculoService;
import uce.edu.ec.com.evaluacion.domain.model.Auditoria;
import uce.edu.ec.com.evaluacion.domain.model.Vehiculo;

@QuarkusMain
public class Main implements QuarkusApplication{

    @Inject
    private VehiculoService vehiculoService;

    public static void main(String[] args) {
        Quarkus.run(Main.class);
    }

    @Override
    public int run(String... args) throws Exception {
        /* 
        Vehiculo vehiculo3 = new Vehiculo();
        vehiculo3.setPlaca("PRJ-2489");
        vehiculo3.setMarca("kia");
        vehiculo3.setPrecio(6000.00);
        vehiculo3.setAnioFabricacion(2020);
        vehiculo3.setFechaRegistro("11-12-2026");
        this.vehiculoService.guardar(vehiculo3);
        */
       System.out.println("Vehiculo por su placa");
       Optional<Vehiculo> buscarPorPlaca = this.vehiculoService.buscarPorPlaca("PCJ-6898");
       buscarPorPlaca.ifPresentOrElse(System.out::println, ()-> System.out.println("Vehiculo no encontrado"));
        Optional<Vehiculo> buscarPorPlaca2 = this.vehiculoService.buscarPorPlaca("PCJ-6867");
       buscarPorPlaca2.ifPresentOrElse(System.out::println, ()-> System.out.println("Vehiculo no encontrado"));
       System.out.println("Listar por su precio > 3000.00");
       List<Vehiculo> listarVehiculosPrecio = this.vehiculoService.listarVehiculoPrecio(3000.00);
       listarVehiculosPrecio.forEach(System.out::println);

       Auditoria 

       return 0;
    }

}
