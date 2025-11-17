/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebage;

/**
 *
 * @author PC 12
 */
public class Desarrollador extends Empleado implements Reportable {
    private final String lenguajeProgramacion;

    public Desarrollador(String nombre, int edad, double salario, int numeroHijos, String lenguajeProgramacion)
            throws SalarioInvalidoException {
        super(nombre, edad, salario, numeroHijos);
        this.lenguajeProgramacion = lenguajeProgramacion;
        incrementarDesarrollador();
    }

    /**
     *
     * @return
     */
    @Override
    public double calcularBonificacion() {
        // $20 por hijo
        return numeroHijos * 20.0;
    }

    @Override
    public String generarReporte() {
        return String.format(
            "Desarrollador: %s, Edad: %d, Salario: %.2f, Hijos: %d, Lenguaje: %s, Bonificación: %.2f",
            nombre, edad, salario, numeroHijos, lenguajeProgramacion, calcularBonificacion()
        );
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }
}
