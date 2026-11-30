package disenio.clases;

import disenio.interfaces.Cotizable;
import disenio.enums.EstadoVehiculo;
import disenio.interfaces.Identificable;
import disenio.enums.TipoVehiculo;

import java.util.Objects;

// Clase base abstracta con los datos y descuentos comunes a todos los vehículos.
public abstract class Vehiculo implements Identificable, Cotizable {
    private Integer id;
    private String marca;
    private String modelo;
    private Integer anio;
    private String color;
    private Double precioBase;
    private EstadoVehiculo estado;
    private Integer kilometraje;

    public Vehiculo(){}

    public Vehiculo(Integer id, String marca, String modelo, Integer anio, String color, Double precioBase, EstadoVehiculo estado, Integer kilometraje) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.color = color;
        this.precioBase = precioBase;
        this.estado = estado;
        // Si es nuevo, fuerza el kilometraje en 0.
        this.kilometraje = (estado == EstadoVehiculo.NUEVO) ? 0 : kilometraje;
    }

    // Cada subclase indica qué tipo de vehículo representa.
    public abstract TipoVehiculo getTipo();

    // Calcula el descuento según kilometraje si el vehículo es usado.
    protected Double aplicarDescuentoPorUso(Double precio) {
        if (precio < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }
        if (estado == EstadoVehiculo.NUEVO) {
            return precio;
        }

        // Escala de descuentos progresivos con un tope máximo del 30%.
        Double porcentajeDescuento;
        if (kilometraje <= 10000) {
            porcentajeDescuento = 0.02;
        } else if (kilometraje <= 30000) {
            porcentajeDescuento = 0.05;
        } else if (kilometraje <= 60000) {
            porcentajeDescuento = 0.10;
        } else if (kilometraje <= 100000) {
            porcentajeDescuento = 0.15;
        } else if (kilometraje <= 150000) {
            porcentajeDescuento = 0.22;
        } else {
            porcentajeDescuento = 0.30;
        }

        return precio * (1 - porcentajeDescuento);
    }

    @Override
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public Double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(Double precioBase) {
        this.precioBase = precioBase;
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    // Al pasar a NUEVO, limpia el kilometraje a 0.
    public void setEstado(EstadoVehiculo estado) {
        this.estado = estado;
        if (estado == EstadoVehiculo.NUEVO) {
            this.kilometraje = 0;
        }
    }

    public Integer getKilometraje() {
        return kilometraje;
    }

    // Mantiene el kilometraje en 0 si el estado actual es NUEVO.
    public void setKilometraje(Integer kilometraje) {
        this.kilometraje = (estado == EstadoVehiculo.NUEVO) ? 0 : kilometraje;
    }

    // Dos vehículos se consideran iguales si comparten el mismo id.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehiculo)) return false;
        Vehiculo otro = (Vehiculo) o;
        return Objects.equals(id, otro.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Vehiculo" +
                "| Id=" + id +
                "| Marca='" + marca + '\'' +
                "| Modelo='" + modelo + '\'' +
                "| Anio=" + anio +
                "| Color='" + color + '\'' +
                "| PrecioBase= $" + String.format("%.2f", precioBase) +
                "| Estado=" + estado +
                "| Kilometraje=" + kilometraje ;
    }
}