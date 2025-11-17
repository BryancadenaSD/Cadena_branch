/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.pruebage;

/**
 *
 * @author PC 12
 */
public abstract class Empleado {
    protected String nombre;
    protected int edad;
    protected double salario;
    protected int numeroHijos;

    // Contadores estáticos
    private static int totalEmpleados = 0;
    private static int totalDesarrolladores = 0;
    private static int totalGerentes = 0;

    public Empleado(String nombre, int edad, double salario, int numeroHijos) throws SalarioInvalidoException {
        if (salario < 0) {
            throw new SalarioInvalidoException("El salario no puede tener negativos");
        }
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.numeroHijos = numeroHijos;
        totalEmpleados++;
    }

    /**
     *
     * @return
     */
    public abstract double calcularBonificacion();

   
    // Métodos estáticos de conteo
    protected static void incrementarDesarrollador() {
        totalDesarrolladores++;
    }

    protected static void incrementarGerente() {
        totalGerentes++;
    }

    public static int getTotalEmpleado() {
        return totalEmpleados;
    }

    public static int getTotalDesarrollador() {
        return totalDesarrolladores;
    }

    public static int getTotalGerente() {
        return totalGerentes;
    }

    // Getters básicos
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public double getSalario() { return salario; }
    public int getNumeroHijos() { return numeroHijos; }
    
}
