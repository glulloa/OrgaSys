/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

import java.util.HashMap;
import java.util.Map;

public class RepositorioMemoria<T extends Identificable<ID>, ID>
        implements Repositorio<T, ID> {

    private Map<ID, T> datos;

    public RepositorioMemoria() {
        datos = new HashMap<>();
    }

    @Override
    public void guardar(T entidad) {
        datos.put(entidad.getId(), entidad);
    }

    @Override
    public T buscarPorId(ID id) {
        return datos.get(id);
    }

    @Override
    public void actualizar(T entidad) {
        if (datos.containsKey(entidad.getId())) {
            datos.put(entidad.getId(), entidad);
        }
    }

    @Override
    public void eliminar(ID id) {
        datos.remove(id);
    }
}
