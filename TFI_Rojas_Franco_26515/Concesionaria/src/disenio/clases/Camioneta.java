package disenio.clases;

import disenio.enums.EstadoVehiculo;
import disenio.enums.TipoCarroceria;
import disenio.enums.TipoVehiculo;

// Subclase de Vehiculo con carrocería y tracción 4x4.
public class Camioneta extends Vehiculo {

    private TipoCarroceria carroceria;
    private Boolean traccion4x4;

    public Camioneta() {
        super();
    }

    public Camioneta(Integer id, String marca, String modelo, Integer anio, String color,
                     Double precioBase, EstadoVehiculo estado, Integer kilometraje,
                     TipoCarroceria carroceria, Boolean traccion4x4) {
        super(id, marca, modelo, anio, color, precioBase, estado, kilometraje);
        this.carroceria = carroceria;
        this.traccion4x4 = traccion4x4;
    }

    @Override
    public TipoVehiculo getTipo() {
        return TipoVehiculo.CAMIONETA;
    }

    // Aplica descuento por uso y suma un recargo del 5%.
    @Override
    public Double calcularPrecioFinal() {
        return aplicarDescuentoPorUso(getPrecioBase()) * 1.05;
    }

    public TipoCarroceria getCarroceria() {
        return carroceria;
    }

    public void setCarroceria(TipoCarroceria carroceria) {
        this.carroceria = carroceria;
    }

    public Boolean getTraccion4x4() {
        return traccion4x4;
    }

    public void setTraccion4x4(Boolean traccion4x4) {
        this.traccion4x4 = traccion4x4;
    }

    @Override
    public String toString() {
        return super.toString() + "| Carrocería: " + carroceria
                + "| 4x4: " + (Boolean.TRUE.equals(traccion4x4) ? "Sí" : "No");
    }
}