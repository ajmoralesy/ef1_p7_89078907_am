package uce.edu.ec.com.evaluacion.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehiculos")
public class Vehiculo {

    @Id
    @SequenceGenerator(name = "vh_seq", sequenceName = "vh_seq_db", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "vh_seq")
    @Column(name = "vh_id")
    private Integer id;

    @Column(name = "vh_placa")
    private String placa;
    @Column(name = "vh_marca")
    private String marca;
    @Column(name = "vh_precio")
    private Double precio;
    @Column(name = "vh_anioFabricacion")
    private Integer anioFabricacion;
    @Column(name = "vh_fechaRegistro")
    private String fechaRegistro;

    public Vehiculo() {
    }

    public Vehiculo(Integer id, String placa, String marca, Double precio, Integer anioFabricacion,
            String fechaRegistro) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.precio = precio;
        this.anioFabricacion = anioFabricacion;
        this.fechaRegistro = fechaRegistro;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(Integer anioFabricacion) {
        this.anioFabricacion = anioFabricacion;
    }

    public String getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(String fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", precio=" + precio
                + ", anioFabricacion=" + anioFabricacion + ", fechaRegistro=" + fechaRegistro + "]";
    }

}
