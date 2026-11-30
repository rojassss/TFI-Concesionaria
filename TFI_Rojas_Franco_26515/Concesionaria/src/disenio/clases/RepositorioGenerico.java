package disenio.clases;

import disenio.interfaces.Identificable;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

// Almacena objetos identificables en memoria ordenados por su id.
public class RepositorioGenerico<T extends Identificable> {

    // TreeMap ordena automáticamente las claves (id) de menor a mayor.
    private Map<Integer, T> elementos = new TreeMap<>();

    public void agregar(T elemento) {
        elementos.put(elemento.getId(), elemento);
    }

    public T buscarPorId(Integer id) {
        return elementos.get(id);
    }

    public void eliminar(Integer id) {
        elementos.remove(id);
    }

    public boolean existe(Integer id) {
        return elementos.containsKey(id);
    }

    public List<T> listar() {
        return new ArrayList<>(elementos.values());
    }
}