/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebage;

/**
 *
 * @author PC 12
 */
public class Gerente extends Empleado implements Reportable {
    private final int numeroEquiposACargo;

    public Gerente(String nombre, int edad, double salario, int numeroHijos, int numeroEquiposACargo)
            throws SalarioInvalidoException {
        super(nombre, edad, salario, numeroHijos);
        this.numeroEquiposACargo = numeroEquiposACargo;
        incrementarGerentes();
    }

    @Override
    public double calcularBonificacion() {
        // $10 por hijo
        return numeroHijos * 10.0;
    }

    @Override
    public String generarReporte() {
        return String.format(
            "Gerente: %s, Edad: %d, Salario: %.2f, Hijos: %d, Equipos a cargo: %d, Bonificación: %.2f",
            nombre, edad, salario, numeroHijos, numeroEquiposACargo, calcularBonificacion()
        );
    }

    public int getNumeroEquiposACargo() {
        return numeroEquiposACargo;
    }

    private void incrementarGerentes() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    
