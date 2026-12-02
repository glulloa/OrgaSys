/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author liz
 */

public class PruebaRepositorio {

    public static void main(String[] args) {

        // Crear el repositorio de departamentos
        RepositorioMemoria<Departamento, Integer> repositorio
                = new RepositorioMemoria<>();

        // Crear un departamento
        Departamento departamento = new Departamento(
                1,
                "Tecnologia",
                50000
        );

        // 1. GUARDAR
        repositorio.guardar(departamento);
        System.out.println("Departamento guardado.");

        // 2. BUSCAR
        Departamento encontrado = repositorio.buscarPorId(1);

        System.out.println("Departamento encontrado:");
        System.out.println(encontrado);

        // 3. ACTUALIZAR
        Departamento actualizado = new Departamento(
                1,
                "Tecnologia y Sistemas",
                60000
        );

        repositorio.actualizar(actualizado);

        System.out.println("Departamento actualizado:");
        System.out.println(repositorio.buscarPorId(1));

        // 4. ELIMINAR
        repositorio.eliminar(1);

        System.out.println("Departamento despues de eliminar:");
        System.out.println(repositorio.buscarPorId(1));
    }
}
