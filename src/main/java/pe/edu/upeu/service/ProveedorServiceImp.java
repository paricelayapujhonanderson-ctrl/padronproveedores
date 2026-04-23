package pe.edu.upeu.service;

import pe.edu.upeu.enums.EstatusProveedor;
import pe.edu.upeu.model.Proveedor;
import pe.edu.upeu.repository.ProveedorRepository;
import java.util.List;

/**
 * Implementación de la interfaz ProveedorService.
 * Conecta la lógica de negocio (validaciones) con la capa de persistencia (Repository).
 */
public class ProveedorServiceImp implements ProveedorService {

    // Encapsulamos el acceso al Data Access Object (Repository)
    private ProveedorRepository repositorio;

    public ProveedorServiceImp() {
        this.repositorio = new ProveedorRepository();
    }

    @Override
    public void crearProveedor(Proveedor proveedor) throws Exception {
        // Validamos la lógica de modelo antes de mandarlo al repositorio
        proveedor.validar();
        // El repositorio se encarga de corroborar si el RFC ya existe y luego lo guarda
        repositorio.guardar(proveedor);
    }

    @Override
    public List<Proveedor> listarProveedores() {
        // Devuelve la lista completa solicitándola al repositorio
        return repositorio.obtenerTodos();
    }

    @Override
    public void actualizarProveedor(Proveedor proveedor) throws Exception {
        proveedor.validar();
        repositorio.actualizar(proveedor);
    }

    @Override
    public void eliminarProveedor(String id) throws Exception {
        repositorio.eliminar(id);
    }

    @Override
    public void cambiarEstatusProveedor(String id) throws Exception {
        Proveedor proveedor = repositorio.buscarPorId(id);
        if (proveedor == null) {
            throw new Exception("El proveedor no existe o fue eliminado.");
        }
        
        // Operación ternaria para alterar el estado actual
        if (proveedor.getEstatus() == EstatusProveedor.ACTIVO) {
            proveedor.setEstatus(EstatusProveedor.INACTIVO);
        } else {
            proveedor.setEstatus(EstatusProveedor.ACTIVO);
        }
        
        // Guardamos los cambios
        repositorio.actualizar(proveedor);
    }
}
