package app;

import model.Direccion;
import model.Empleado;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("-----------------------");
        Empleado empleado1 = new Empleado("Juan Gonzales", "714", "Operador", "jgonzales@gmail.com", "+56929749676", new Direccion("San Lorenzo", "Calama", "Antofagasta"));
        System.out.println(empleado1.toString());
        System.out.println("-----------------------");
        Empleado empleado2 = new Empleado("Fernando Villar", "681", "Gerente", "fvillar@gmail.com", "+56920436325", new Direccion("San Antonio", "La Serena", "Coquimbo"));
        System.out.println(empleado2.toString());
        System.out.println("-----------------------");
        Empleado empleado3 = new Empleado("Emilia Rincon", "497", "Operador", "erincon@gmail.com", "+56958371932", new Direccion("Cerro Chena", "Los Angeles", "Bio Bio"));
        System.out.println(empleado3.toString());
    }
}