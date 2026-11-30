package disenio.clases;

import disenio.enums.EstadoVehiculo;
import disenio.enums.EstiloMoto;
import disenio.enums.TipoVehiculo;

// Subclase de Vehiculo con estilo y cilindrada.
public class Motocicleta extends Vehiculo {

    private EstiloMoto estilo;
    private Integer cilindrada;

    public Motocicleta() {
        super();
    }

    public Motocicleta(Integer id, String marca, String modelo, Integer anio, String color,
                       Double precioBase, EstadoVehiculo estado, Integer kilometraje,
                       EstiloMoto estilo, Integer cilindrada) {
        super(id, marca, modelo, anio, color, precioBase, estado, kilometraje);
        this.estilo = estilo;
        this.cilindrada = cilindrada;
    }

    @Override
    public TipoVehiculo getTipo() {
        return TipoVehiculo.MOTOCICLETA;
    }

    // Aplica descuento por uso y luego un 5% promocional sobre el resultado.
    @Override
    public Double calcularPrecioFinal() {
        return aplicarDescuentoPorUso(getPrecioBase()) * 0.95;
    }

    public EstiloMoto getEstilo() {
        return estilo;
    }

    public void setEstilo(EstiloMoto estilo) {
        this.estilo = estilo;
    }

    public Integer getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(Integer cilindrada) {
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return super.toString() + "| Estilo: " + estilo + "| Cilindrada: " + cilindrada + " cc";
    }
}