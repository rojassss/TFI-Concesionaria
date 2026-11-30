package negocio;

import disenio.clases.Automovil;
import disenio.clases.Camioneta;
import disenio.clases.ConcesionariaService;
import disenio.clases.Motocicleta;
import disenio.clases.Vehiculo;
import disenio.enums.EstadoVehiculo;
import disenio.enums.EstiloMoto;
import disenio.enums.TipoCarroceria;
import disenio.enums.TipoVehiculo;
import disenio.excepciones.DatosInvalidosException;
import disenio.excepciones.VehiculoDuplicadoException;
import disenio.excepciones.VehiculoNoEncontradoException;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Capa de consola: muestra el menú, pide los datos al usuario y muestra los resultados.
 * No contiene lógica de negocio: todo se delega en ConcesionariaService.
 */
public class Menu {

    private ConcesionariaService servicio = new ConcesionariaService();
    private Scanner teclado = new Scanner(System.in);

    /** Carga el stock guardado y ejecuta el menú hasta que el usuario elige salir. */
    public void iniciar() {
        try {
            servicio.cargarStock();
            System.out.println("Stock cargado: " + servicio.listarTodos().size() + " vehículos.");
        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de stock: " + e.getMessage());
        }

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEnteroEnRango("Elija una opción", 0, 5);
            try {
                switch (opcion) {
                    case 1:
                        agregarVehiculo();
                        break;
                    case 2:
                        listarStock();
                        break;
                    case 3:
                        buscarVehiculo();
                        break;
                    case 4:
                        eliminarVehiculo();
                        break;
                    case 5:
                        listarPorTipo();
                        break;
                    case 0:
                        System.out.println("Hasta luego.");
                        break;
                }
            } catch (DatosInvalidosException | VehiculoDuplicadoException
                     | VehiculoNoEncontradoException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IOException e) {
                System.out.println("Error al guardar el archivo: " + e.getMessage());
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== CONCESIONARIA MULTIMARCAS =====");
        System.out.println("1. Agregar vehículo");
        System.out.println("2. Listar stock completo");
        System.out.println("3. Buscar vehículo por id");
        System.out.println("4. Eliminar vehículo");
        System.out.println("5. Listar por tipo");
        System.out.println("0. Salir");
    }

    // ---------- Opciones del menú ----------

    private void agregarVehiculo()
            throws DatosInvalidosException, VehiculoDuplicadoException, IOException {
        System.out.println("--- Nuevo vehículo ---");
        TipoVehiculo[] tipos = TipoVehiculo.values();
        mostrarOpciones(tipos);
        TipoVehiculo tipo = tipos[leerEnteroEnRango("Tipo de vehículo", 1, tipos.length) - 1];

        String marca = leerTexto("Marca");
        String modelo = leerTexto("Modelo");
        Integer anio = leerEntero("Año");
        String color = leerTexto("Color");
        Double precio = leerDecimal("Precio base");

        EstadoVehiculo[] estados = EstadoVehiculo.values();
        mostrarOpciones(estados);
        EstadoVehiculo estado = estados[leerEnteroEnRango("Estado", 1, estados.length) - 1];

        Integer kilometraje = 0;
        if (estado == EstadoVehiculo.USADO) {
            kilometraje = leerEntero("Kilometraje");
        }

        Integer id = servicio.obtenerProximoId();
        Vehiculo vehiculo;

        if (tipo == TipoVehiculo.AUTOMOVIL) {
            TipoCarroceria carroceria = leerCarroceria();
            Integer puertas = leerEnteroEnRango("Cantidad de puertas", 2, 5);
            vehiculo = new Automovil(id, marca, modelo, anio, color, precio,
                    estado, kilometraje, carroceria, puertas);
        } else if (tipo == TipoVehiculo.CAMIONETA) {
            TipoCarroceria carroceria = leerCarroceria();
            Boolean traccion = leerSiNo("¿Tiene tracción 4x4?");
            vehiculo = new Camioneta(id, marca, modelo, anio, color, precio,
                    estado, kilometraje, carroceria, traccion);
        } else {
            EstiloMoto[] estilos = EstiloMoto.values();
            mostrarOpciones(estilos);
            EstiloMoto estilo = estilos[leerEnteroEnRango("Estilo", 1, estilos.length) - 1];
            Integer cilindrada = leerEntero("Cilindrada (cc)");
            vehiculo = new Motocicleta(id, marca, modelo, anio, color, precio,
                    estado, kilometraje, estilo, cilindrada);
        }

        servicio.agregarVehiculo(vehiculo);
        servicio.guardarStock();
        System.out.println("Vehículo agregado con el id " + id + ".");
    }

    private void listarStock() {
        mostrarLista(servicio.listarTodos());
    }

    private void buscarVehiculo() throws VehiculoNoEncontradoException {
        Integer id = leerEntero("Id del vehículo");
        mostrarVehiculo(servicio.buscarPorId(id));
    }

    private void eliminarVehiculo() throws VehiculoNoEncontradoException, IOException {
        Integer id = leerEntero("Id del vehículo a eliminar");
        servicio.eliminarVehiculo(id);
        servicio.guardarStock();
        System.out.println("Vehículo eliminado.");
    }

    private void listarPorTipo() {
        TipoVehiculo[] tipos = TipoVehiculo.values();
        mostrarOpciones(tipos);
        TipoVehiculo tipo = tipos[leerEnteroEnRango("Tipo de vehículo", 1, tipos.length) - 1];
        mostrarLista(servicio.listarPorTipo(tipo));
    }

    // ---------- Mostrar información ----------

    private void mostrarLista(List<Vehiculo> vehiculos) {
        if (vehiculos.isEmpty()) {
            System.out.println("No hay vehículos para mostrar.");
            return;
        }
        for (Vehiculo v : vehiculos) {
            mostrarVehiculo(v);
        }
    }

    private void mostrarVehiculo(Vehiculo v) {
        System.out.println(v);
        System.out.println("   Precio final: $" + String.format("%.2f", v.calcularPrecioFinal()));
    }

    private void mostrarOpciones(Object[] opciones) {
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    private TipoCarroceria leerCarroceria() {
        TipoCarroceria[] carrocerias = TipoCarroceria.values();
        mostrarOpciones(carrocerias);
        return carrocerias[leerEnteroEnRango("Carrocería", 1, carrocerias.length) - 1];
    }

    // ---------- Lectura de datos con validación de formato ----------

    /** Pide un texto que no esté vacío y no contenga ";" (separador del archivo). */
    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            String texto = teclado.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("El dato no puede estar vacío.");
            } else if (texto.contains(";")) {
                System.out.println("El dato no puede contener el carácter ';'.");
            } else {
                return texto;
            }
        }
    }

    /** Pide un número entero y repite la pregunta hasta que sea válido. */
    private Integer leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            try {
                return Integer.parseInt(teclado.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    /** Pide un número decimal. Acepta coma o punto como separador. */
    private Double leerDecimal(String mensaje) {
        while (true) {
            System.out.print(mensaje + ": ");
            try {
                return Double.parseDouble(teclado.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Ingrese un número válido.");
            }
        }
    }

    /** Pide un entero dentro de un rango. */
    private Integer leerEnteroEnRango(String mensaje, int minimo, int maximo) {
        while (true) {
            Integer numero = leerEntero(mensaje + " (" + minimo + "-" + maximo + ")");
            if (numero >= minimo && numero <= maximo) {
                return numero;
            }
            System.out.println("El valor debe estar entre " + minimo + " y " + maximo + ".");
        }
    }

    /** Pide una respuesta s/n. */
    private Boolean leerSiNo(String mensaje) {
        while (true) {
            System.out.print(mensaje + " (s/n): ");
            String respuesta = teclado.nextLine().trim().toLowerCase();
            if (respuesta.equals("s")) {
                return true;
            }
            if (respuesta.equals("n")) {
                return false;
            }
            System.out.println("Responda con 's' o 'n'.");
        }
    }
}