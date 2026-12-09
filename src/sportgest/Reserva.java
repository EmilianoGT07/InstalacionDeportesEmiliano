
package sportgest;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Locale;

public class Reserva {
private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_HORA = DateTimeFormatter.ofPattern("HH:mm");

    private String codigo;
    private String nombreCliente;
    private Instalacion instalacion;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private int duracion;

    // Constructor completo
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
                   LocalDate fecha, LocalTime horaInicio, int duracion) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.instalacion = instalacion;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.duracion = duracion > 0 ? duracion : 1;
    }

    // Constructor
    public Reserva(String codigo, String nombreCliente, Instalacion instalacion,
                   LocalDate fecha, int duracion) {
        this(codigo, nombreCliente, instalacion, fecha, LocalTime.of(9, 0), duracion);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        if (nombreCliente != null && !nombreCliente.isBlank()) {
            this.nombreCliente = nombreCliente;
        }
    }

    public Instalacion getInstalacion() {
        return instalacion;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public int getDuracion() {
        return duracion;
    }

    // Métodos de cálculo e información básica
    public double calcularPrecio() {
        return instalacion.calcularPrecio(duracion);
    }

    public LocalTime getHoraFin() {
        return horaInicio.plusHours(duracion);
    }

    public void mostrarInformacion() {
        System.out.println(generarDescripcion());
    }

    // Métodos de cadenas (Fase 6)
    
    public boolean buscarCliente(String texto) {
        if (texto == null || nombreCliente == null) {
            return false;
        }
        return nombreCliente.toLowerCase().contains(texto.toLowerCase());
    }

    public String getNombreClienteMayusculas() {
        return nombreCliente.toUpperCase();
    }

    public String generarDescripcion() {
        StringBuilder sb = new StringBuilder();
        sb.append("RESERVA ").append(codigo).append("\n");
        sb.append("Cliente: ").append(nombreCliente).append("\n");
        sb.append("Instalación: ").append(instalacion.getNombre())
          .append(" (").append(instalacion.getTipo()).append(")\n");
        sb.append("Fecha: ").append(getFechaFormateada()).append("\n");
        sb.append("Horario: ").append(getHoraInicioFormateada())
          .append(" - ").append(getHoraFinFormateada()).append("\n");
        sb.append(String.format(Locale.US, "Precio: %.2f €", calcularPrecio()));
        return sb.toString();
    }

    // Métodos de fechas y horas (Fase 7)
    public String getFechaFormateada() {
        return fecha.format(FORMATO_FECHA);
    }

    public String getHoraInicioFormateada() {
        return horaInicio.format(FORMATO_HORA);
    }

    public String getHoraFinFormateada() {
        return getHoraFin().format(FORMATO_HORA);
    }

    public boolean esFechaFutura() {
        return fecha.isAfter(LocalDate.now());
    }

    public long diasHastaReserva() {
        return ChronoUnit.DAYS.between(LocalDate.now(), fecha);
    }

    public int getDuracionEnMinutos() {
        return duracion * 60;
    }

    public LocalDateTime getFechaHoraInicio() {
        return LocalDateTime.of(fecha, horaInicio);
    }

    public String obtenerMomentoReserva() {
        LocalDate hoy = LocalDate.now();
        if (fecha.equals(hoy)) {
            return "Hoy";
        } else if (fecha.equals(hoy.plusDays(1))) {
            return "Mañana";
        } else {
            return "Otro día (" + getFechaFormateada() + ")";
        }
    }
}