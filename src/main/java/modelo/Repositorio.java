/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public interface Repositorio<T extends Identificable<ID>, ID> {

    void guardar(T entidad);

    T buscarPorId(ID id);

    void actualizar(T entidad);

    void eliminar(ID id);
}
