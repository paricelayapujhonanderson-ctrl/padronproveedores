package pe.edu.upeu.service;

import pe.edu.upeu.model.Proveedor;
import java.util.List;

/**
 * Interfaz que define las operaciones (contrato) para el manejo de Proveedores.
 * Esto aplica el concepto de Abstracción en POO, ocultando los detalles de implementación.
 */
public interface ProveedorService {
    
    // Método para crear un nuevo proveedor
    void crearProveedor(Proveedor proveedor) throws Exception;

    // Método para obtener la lista de proveedores
    List<Proveedor> listarProveedores();

    // Método para actualizar los datos de un proveedor
    void actualizarProveedor(Proveedor proveedor) throws Exception;

    // Método para eliminar un proveedor según su ID
    void eliminarProveedor(String id) throws Exception;
    
    // Método para cambiar el estatus orgánicamente (activar/desactivar)
    void cambiarEstatusProveedor(String id) throws Exception;
}
