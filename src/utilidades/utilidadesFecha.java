package utilidades;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class utilidadesFecha {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static boolean esFechaPosteriorActual(LocalDate fecha) {
        return fecha != null && fecha.isAfter(LocalDate.now());
    }
    

    public static long diasFaltan(LocalDate fecha) {
        if (fecha == null) {
            return 0;
        }
        return ChronoUnit.DAYS.between(LocalDate.now(), fecha);
    }

    public static String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            return "";
        }
        return fecha.format(FORMATO_FECHA);
    }
}