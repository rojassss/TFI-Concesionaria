package disenio.clases;

import disenio.enums.EstadoVehiculo;
import disenio.enums.EstiloMoto;
import disenio.enums.TipoCarroceria;
import disenio.enums.TipoVehiculo;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

// Lee y escribe la lista de vehículos en un archivo CSV separado por ';'.
public class ArchivoCSV {

    private static final String SEPARADOR = ";";

    // Sobrescribe el archivo con todos los vehículos actuales.
    public void guardar(List<Vehiculo> vehiculos, String ruta) throws IOException {
        try (PrintWriter escritor = new PrintWriter(new FileWriter(ruta))) {
            for (Vehiculo v : vehiculos) {
                escritor.println(convertirALinea(v));
            }
        }
    }

    // Lee el CSV; si no existe devuelve lista vacía e ignora líneas inválidas.
    public List<Vehiculo> cargar(String ruta) throws IOException {
        List<Vehiculo> vehiculos = new ArrayList<>();
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            return vehiculos;
        }
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (linea.isBlank()) {
                    continue;
                }
                try {
                    vehiculos.add(convertirAVehiculo(linea));
                } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                    // Ignora filas corruptas para no frenar la carga del resto.
                }
            }
        }
        return vehiculos;
    }

    // Arma una línea con los datos base y agrega los campos propios de cada subclase.
    private String convertirALinea(Vehiculo v) {
        String linea = v.getTipo() + SEPARADOR + v.getId() + SEPARADOR + v.getMarca()
                + SEPARADOR + v.getModelo() + SEPARADOR + v.getAnio() + SEPARADOR + v.getColor()
                + SEPARADOR + v.getPrecioBase() + SEPARADOR + v.getEstado()
                + SEPARADOR + v.getKilometraje();

        if (v instanceof Automovil) {
            Automovil a = (Automovil) v;
            linea += SEPARADOR + a.getCarroceria() + SEPARADOR + a.getCantidadPuertas();
        } else if (v instanceof Camioneta) {
            Camioneta c = (Camioneta) v;
            linea += SEPARADOR + c.getCarroceria() + SEPARADOR + c.getTraccion4x4();
        } else if (v instanceof Motocicleta) {
            Motocicleta m = (Motocicleta) v;
            linea += SEPARADOR + m.getEstilo() + SEPARADOR + m.getCilindrada();
        }
        return linea;
    }

    // Reconstruye el objeto concreto según el tipo guardado en la primera columna.
    private Vehiculo convertirAVehiculo(String linea) {
        String[] campos = linea.split(SEPARADOR);

        TipoVehiculo tipo = TipoVehiculo.valueOf(campos[0]);
        Integer id = Integer.parseInt(campos[1]);
        String marca = campos[2];
        String modelo = campos[3];
        Integer anio = Integer.parseInt(campos[4]);
        String color = campos[5];
        Double precioBase = Double.parseDouble(campos[6]);
        EstadoVehiculo estado = EstadoVehiculo.valueOf(campos[7]);
        Integer kilometraje = Integer.parseInt(campos[8]);

        if (tipo == TipoVehiculo.AUTOMOVIL) {
            return new Automovil(id, marca, modelo, anio, color, precioBase, estado, kilometraje,
                    TipoCarroceria.valueOf(campos[9]), Integer.parseInt(campos[10]));
        } else if (tipo == TipoVehiculo.CAMIONETA) {
            return new Camioneta(id, marca, modelo, anio, color, precioBase, estado, kilometraje,
                    TipoCarroceria.valueOf(campos[9]), Boolean.parseBoolean(campos[10]));
        } else {
            return new Motocicleta(id, marca, modelo, anio, color, precioBase, estado, kilometraje,
                    EstiloMoto.valueOf(campos[9]), Integer.parseInt(campos[10]));
        }
    }
}