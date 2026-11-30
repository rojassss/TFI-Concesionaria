package disenio.clases;

import disenio.enums.EstadoVehiculo;
import disenio.enums.TipoVehiculo;
import disenio.excepciones.DatosInvalidosException;
import disenio.excepciones.VehiculoDuplicadoException;
import disenio.excepciones.VehiculoNoEncontradoException;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// Coordina validaciones, reglas del stock, repositorio y guardado en CSV.
public class ConcesionariaService {

    private RepositorioGenerico<Vehiculo> repositorio = new RepositorioGenerico<>();
    private ArchivoCSV archivo = new ArchivoCSV();
    private static final String RUTA_ARCHIVO = "stock.csv";

    // Valida los datos y evita ids repetidos antes de guardar en el repositorio.
    public void agregarVehiculo(Vehiculo vehiculo)
            throws DatosInvalidosException, VehiculoDuplicadoException {
        validar(vehiculo);
        if (repositorio.existe(vehiculo.getId())) {
            throw new VehiculoDuplicadoException("Ya existe un vehículo con el id " + vehiculo.getId());
        }
        repositorio.agregar(vehiculo);
    }

    public void eliminarVehiculo(Integer id) throws VehiculoNoEncontradoException {
        if (!repositorio.existe(id)) {
            throw new VehiculoNoEncontradoException("No existe un vehículo con el id " + id);
        }
        repositorio.eliminar(id);
    }

    public Vehiculo buscarPorId(Integer id) throws VehiculoNoEncontradoException {
        Vehiculo vehiculo = repositorio.buscarPorId(id);
        if (vehiculo == null) {
            throw new VehiculoNoEncontradoException("No existe un vehículo con el id " + id);
        }
        return vehiculo;
    }

    public List<Vehiculo> listarTodos() {
        return repositorio.listar();
    }

    // Filtra el stock quedándose solo con el tipo de vehículo pedido.
    public List<Vehiculo> listarPorTipo(TipoVehiculo tipo) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : repositorio.listar()) {
            if (v.getTipo() == tipo) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    // Calcula el siguiente id sumando 1 al id más alto actual.
    public Integer obtenerProximoId() {
        int maximo = 0;
        for (Vehiculo v : repositorio.listar()) {
            if (v.getId() > maximo) {
                maximo = v.getId();
            }
        }
        return maximo + 1;
    }

    public void cargarStock() throws IOException {
        for (Vehiculo v : archivo.cargar(RUTA_ARCHIVO)) {
            repositorio.agregar(v);
        }
    }

    public void guardarStock() throws IOException {
        archivo.guardar(repositorio.listar(), RUTA_ARCHIVO);
    }

    // Verifica que los campos obligatorios y rangos del vehículo sean válidos.
    private void validar(Vehiculo v) throws DatosInvalidosException {
        if (v == null) {
            throw new DatosInvalidosException("El vehículo no puede ser nulo.");
        }
        if (v.getId() == null || v.getId() <= 0) {
            throw new DatosInvalidosException("El id debe ser un número positivo.");
        }
        if (v.getMarca() == null || v.getMarca().isBlank()) {
            throw new DatosInvalidosException("La marca no puede estar vacía.");
        }
        if (v.getModelo() == null || v.getModelo().isBlank()) {
            throw new DatosInvalidosException("El modelo no puede estar vacío.");
        }
        if (v.getColor() == null || v.getColor().isBlank()) {
            throw new DatosInvalidosException("El color no puede estar vacío.");
        }
        if (v.getAnio() == null || v.getAnio() < 1950 || v.getAnio() > 2030) {
            throw new DatosInvalidosException("El año debe estar entre 1950 y 2030.");
        }
        if (v.getPrecioBase() == null || v.getPrecioBase() <= 0) {
            throw new DatosInvalidosException("El precio debe ser mayor a cero.");
        }
        if (v.getEstado() == null) {
            throw new DatosInvalidosException("Debe indicar si el vehículo es nuevo o usado.");
        }
        // Si es usado, exige un kilometraje positivo.
        if (v.getEstado() == EstadoVehiculo.USADO
                && (v.getKilometraje() == null || v.getKilometraje() <= 0)) {
            throw new DatosInvalidosException("Un vehículo usado debe tener kilometraje mayor a cero.");
        }
    }

}