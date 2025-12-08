package com.xavier;

/**
 * Ejemplo 5.6 - Registros anidados (Empleado - Domicilio)
 */
public class Ejemplo5_6 {

    // ============================
    // Clase anidada: DOMICILIO
    // ============================
    static class Domicilio {

        String calle;
        int numero;
        String ciudad;
        String pais;

        public Domicilio(String calle, int numero, String ciudad, String pais) {
            this.calle = calle;
            this.numero = numero;
            this.ciudad = ciudad;
            this.pais = pais;
        }

        @Override
        public String toString() {
            return calle + " #" + numero + ", " + ciudad + ", " + pais;
        }
    }

    // ============================
    // Clase principal: EMPLEADO
    // ============================
    static class Empleado {

        int numero;
        String nombre;
        Domicilio direccion;
        String departamento;
        int nivel;
        double sueldo;

        public Empleado(int numero, String nombre, Domicilio direccion,
                        String departamento, int nivel, double sueldo) {

            this.numero = numero;
            this.nombre = nombre;
            this.direccion = direccion;
            this.departamento = departamento;
            this.nivel = nivel;
            this.sueldo = sueldo;
        }

        @Override
        public String toString() {
            return "Empleado: " + nombre +
                   "\nDepartamento: " + departamento +
                   "\nDirección: " + direccion +
                   "\nNivel: " + nivel +
                   "\nSueldo: $" + sueldo;
        }
    }

    public static void main(String[] args) {
        // Ejemplo mínimo (opcional para el alumno)
        Domicilio d = new Domicilio("Av. Reforma", 55, "CDMX", "México");
        Empleado e = new Empleado(1, "Juan Pérez", d, "Sistemas", 2, 18000);
        System.out.println(e);
    }
}
