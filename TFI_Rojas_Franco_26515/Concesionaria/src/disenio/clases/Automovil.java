package disenio.clases;

import disenio.enums.EstadoVehiculo;
import disenio.enums.TipoCarroceria;
import disenio.enums.TipoVehiculo;

// Subclase de Vehiculo con carrocería y cantidad de puertas.
public class Automovil extends Vehiculo {
    private TipoCarroceria carroceria;
    private int cantidadPuertas;

    public Automovil() {
        super();
    }

    public Automovil(Integer id, String marca, String modelo, Integer anio, String color, Double precioBase, EstadoVehiculo estado, Integer kilometraje, TipoCarroceria carroceria, int cantidadPuertas) {
        super(id,  marca,  modelo,  anio,  color,  precioBase,  estado, kilometraje);
        this.carroceria = carroceria;
        this.cantidadPuertas = cantidadPuertas;
    }

    public void setCarroceria(TipoCarroceria carroceria) {
        this.carroceria = carroceria;
    }

    public TipoCarroceria getCarroceria() {
        return carroceria;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        this.cantidadPuertas = cantidadPuertas;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    @Override
    public TipoVehiculo getTipo() {
        return TipoVehiculo.AUTOMOVIL;
    }

    // En automóvil el precio final es el precio base con descuento por uso.
    @Override
    public Double calcularPrecioFinal() {
        return aplicarDescuentoPorUso(getPrecioBase());
    }

    public String toString() {
        return super.toString() + "| Carroceria: " + carroceria + "| Puertas: " + cantidadPuertas;
    }
}