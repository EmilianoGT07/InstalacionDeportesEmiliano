/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sportgest;

import java.util.Locale;

/**
 *
 * @author usumaniana
 */
public class Instalacion {

    public static final double IVA = 0.21;
    private static int numeroInstalaciones = 0;

    private String nombre;
    private String tipo;
    private double precioHora;
    private boolean disponible;

    // Constructor con disponibilidad por defecto
    
    public Instalacion(String nombre, String tipo, double precioHora) {
        this(nombre, tipo, precioHora, true);
    }

    // Constructor completo
    public Instalacion(String nombre, String tipo, double precioHora, boolean disponible) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precioHora = precioHora >= 0 ? precioHora : 0.0;
        this.disponible = disponible;
        numeroInstalaciones++;
    }

    // Constructor de copia
    public Instalacion(Instalacion otra) {
        this(otra.nombre, otra.tipo, otra.precioHora, otra.disponible);
    }

    public static int getNumeroInstalaciones() {
        return numeroInstalaciones;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre;
        }
    }

    public String getTipo() {
        return tipo;
    }

    public double getPrecioHora() {
        return precioHora;
    }

    public void setPrecioHora(double precioHora) {
        if (precioHora >= 0) {
            this.precioHora = precioHora;
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void cambiarDisponibilidad(boolean disponible) {
        this.disponible = disponible;
    }

    public double calcularPrecio(int horas) {
        if (horas <= 0) {
            return 0.0;
        }
        return precioHora * horas;
    }

    public double calcularPrecioConIva(int horas) {
        return calcularPrecio(horas) * (1 + IVA);
    }

    public void mostrarInformacion() {
        System.out.println(String.format(
            Locale.US,
            "%s (%s) | %.2f €/h | Disponible: %s", nombre, tipo, precioHora, disponible ? "Sí" : "No"));
    }
}
