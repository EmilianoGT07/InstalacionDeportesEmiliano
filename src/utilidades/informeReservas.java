package utilidades;

import java.time.LocalDate;
import java.util.Locale;
import sportgest.Instalacion;
import sportgest.Reserva;


public class informeReservas {

    public static String generarInforme(Reserva[] reservas) {
        StringBuilder sb = new StringBuilder();

        // Contar instalaciones diferentes utilizadas sin colecciones complejas
        Instalacion[] distintas = new Instalacion[reservas.length];
        int totalInstalacionesDistintas = 0;
        double importeTotal = 0.0;

        for (Reserva r : reservas) {
            importeTotal += r.calcularPrecio();

            boolean yaContada = false;
            for (int i = 0; i < totalInstalacionesDistintas; i++) {
                if (distintas[i].getNombre().equalsIgnoreCase(r.getInstalacion().getNombre())) {
                    yaContada = true;
                    break;
                }
            }
            if (!yaContada) {
                distintas[totalInstalacionesDistintas] = r.getInstalacion();
                totalInstalacionesDistintas++;
            }
        }

        
        System.out.println("====================================\n");
        System.out.println("       SPORTGEST - INFORME\n");
        System.out.println("====================================\n\n");
        System.out.println("Fecha: ")
        .append(UtilidadesFecha.formatearFecha(LocalDate.now())).append("\n\n");
        sb.append("Número de reservas: ").append(reservas.length).append("\n");
        sb.append("Instalaciones utilizadas: ").append(totalInstalacionesDistintas).append("\n\n");
        System.out.println("RESERVAS\n");
        System.out.println("------------------------------------\n");

        for (Reserva r : reservas) {
            sb.append(r.getCodigo()).append(" - ").append(r.getNombreCliente()).append("\n");
            sb.append(r.getInstalacion().getNombre())
              .append(" (").append(r.getInstalacion().getTipo()).append(")\n");
            sb.append(r.getFechaFormateada()).append(" - ")
              .append(r.getHoraInicioFormateada()).append(" a ")
              .append(r.getHoraFinFormateada()).append("\n");
            sb.append(String.format(Locale.US, "%.2f €\n\n", r.calcularPrecio()));
        }

        System.out.println("------------------------------------\n");
        sb.append(String.format(Locale.US, "IMPORTE TOTAL: %.2f €\n", importeTotal));
        System.out.println("====================================");

        return sb.toString();
    }
}
