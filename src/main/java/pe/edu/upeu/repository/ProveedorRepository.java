package pe.edu.upeu.repository;

import pe.edu.upeu.model.Proveedor;
import java.util.ArrayList;
import java.util.List;

/**
 * Repositorio que simula una base de datos utilizando un ArrayList.
 * Es responsable únicamente del almacenamiento y recuperación de datos (CRUD base).
 */
public class ProveedorRepository {
    
    // Lista donde almacenaremos los proveedores en memoria.
    private List<Proveedor> proveedoresRecursos;

    public ProveedorRepository() {
        // Inicializamos el ArrayList
        this.proveedoresRecursos = new ArrayList<>();
    }

    /**
     * Guarda un proveedor en la lista.
     * Valida que el RFC no exista previamente.
     */
    public void guardar(Proveedor proveedor) throws Exception {
        // Validar si un proveedor con ese RFC ya existe
        for (Proveedor p : proveedoresRecursos) {
            if (p.getRfc().equalsIgnoreCase(proveedor.getRfc())) {
                throw new Exception("Ya existe un proveedor registrado con el RFC proporcionado.");
            }
        }
        proveedoresRecursos.add(proveedor);
    }

    /**
     * Retorna todos los proveedores guardados.
     */
    public List<Proveedor> obtenerTodos() {
        return new ArrayList<>(proveedoresRecursos); // Devuelve una copia para mayor seguridad
    }

    /**
     * Busca un proveedor por su ID.
     */
    public Proveedor buscarPorId(String id) {
        for (Proveedor p : proveedoresRecursos) {
            if (p.getId().equals(id)) {
                return p;
            }
        }
        return null;
    }

    /**
     * Reemplaza el proveedor existente con los nuevos datos.
     */
    public void actualizar(Proveedor proveedor) throws Exception {
        boolean encontrado = false;
        
        for (int i = 0; i < proveedoresRecursos.size(); i++) {
            Proveedor pActual = proveedoresRecursos.get(i);
            
            // Validar que el RFC nuevo no entre en conflicto con otro.
            if (!pActual.getId().equals(proveedor.getId()) && pActual.getRfc().equalsIgnoreCase(proveedor.getRfc())) {
                throw new Exception("El nuevo RFC le pertenece a otro proveedor registrado.");
            }

            if (pActual.getId().equals(proveedor.getId())) {
                proveedoresRecursos.set(i, proveedor);
                encontrado = true;
                break;
            }
        }
        
        if (!encontrado) {
            throw new Exception("No se pudo actualizar: el proveedor no existe o fue eliminado.");
        }
    }

    /**
     * Elimina a un proveedor buscando por su ID.
     */
    public void eliminar(String id) throws Exception {
        int indexToRemove = -1;
        for (int i = 0; i < proveedoresRecursos.size(); i++) {
            if (proveedoresRecursos.get(i).getId().equals(id)) {
                indexToRemove = i;
                break;
            }
        }
        
        if (indexToRemove != -1) {
            proveedoresRecursos.remove(indexToRemove);
        } else {
            throw new Exception("El proveedor que intenta eliminar no se encontró.");
        }
    }
}
