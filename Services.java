import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.time.LocalDate;

public class Services {

    public static void reporteHorastrabajadas() {
        List<RegistroTurno> turnos = getTurnosSinAusencia(getTurnos());
        Map<String, List<Integer>> horasPorEmpleado = agruparPor(
                getTurnos(),
                RegistroTurno::empleadoId,
                turno -> turno.horas());

        System.out.println("\n1. Reporte de Horas Trabajadas:");
        horasPorEmpleado.forEach((id, horas) -> {
            int totalHoras = horas.stream().mapToInt(Integer::intValue).sum();
            System.out.println("ID: " + id + ", Total Horas: " + totalHoras);
        });

    }

    public static void test() {
        // Agrupar por empleadoId y obtener una lista de horas
        Map<String, List<Integer>> horasPorEmpleado = agruparPor(
                getTurnos(), // Lista de turnos
                RegistroTurno::empleadoId, // Criterio de agrupamiento
                turno -> turno.horas() // Transformador para obtener las horas (puedes usar otro campo si lo deseas)
        );

        // Mostrar las horas por empleado
        horasPorEmpleado.forEach((id, horas) -> {
            int totalHoras = horas.stream().mapToInt(Integer::intValue).sum(); // Sumar las horas
            System.out.println("ID: " + id + ", Horas: " + horas + ", Total Horas: " + totalHoras);
        });

        // Agrupar por área y obtener una lista de empleados
        Map<Area, List<Empleado>> empleadosPorArea = agruparPor(
                getEmpleados(), // Lista de empleados
                Empleado::area, // Criterio de agrupamiento: agrupar por área
                empleado -> empleado // El transformador es el propio empleado
        );

        // Mostrar los empleados agrupados por área
        empleadosPorArea.forEach((area, empleados) -> {
            System.out.println("Área: " + area);
            empleados.forEach(empleado -> System.out.println("\tEmpleado: " + empleado.nombre()));
        });

    }

    /**
     * Agrupa datos de una lista por un filtro
     * parametros = Lista, filtro, datos que se quieren obtener (Retornar)
     * retorno = Map llave -> filtro : valor = datos que se quieren obtener
     * (Retornar)
     */
    private static <T, K, R> Map<K, List<R>> agruparPor(List<T> lista, Function<T, K> criterio,
            Function<T, R> transformador) {
        return lista.stream()
                .collect(Collectors.groupingBy(
                        criterio,
                        Collectors.mapping(transformador, Collectors.toList())));
    }

    private static List<RegistroTurno> getTurnosSinAusencia(List<RegistroTurno> turnos) {
        return filtrarTurnos(turnos, TipoTurno.AUSENCIA);
    }

    private static List<RegistroTurno> filtrarTurnos(List<RegistroTurno> turnos, TipoTurno tipoTurno) {
        return turnos.stream()
                .filter(t -> t.tipo() != tipoTurno)
                .toList();
    }

    private static <T> void imprimirListaDatos(List<T> lista) {
        lista.forEach(System.out::println);
    }

    private static List<Empleado> getEmpleados() {
        List<Empleado> personal = List.of(
                new Empleado("E01", "Ana Gómez", Area.CARDIOLOGIA, 25.0),
                new Empleado("E02", "Luis Vera", Area.CIRUGIA, 45.0),
                new Empleado("E03", "Carlos Rivas", Area.PEDIATRIA, 28.0),
                new Empleado("E04", "Juan Mora", Area.CARDIOLOGIA, 22.0),
                new Empleado("E05", "Sofía Castro", Area.ONCOLOGIA, 35.0),
                new Empleado("E06", "Miguel Peña", Area.URGENCIAS, 38.0),
                new Empleado("E07", "Laura Díaz", Area.ADMINISTRACION, 18.0),
                new Empleado("E08", "Fernando Gil", Area.RADIOLOGIA, 33.0),
                new Empleado("E09", "Isabel Luna", Area.CIRUGIA, 48.0),
                new Empleado("E10", "Pedro Navas", Area.PEDIATRIA, 29.0),
                new Empleado("E11", "Valeria Sol", Area.URGENCIAS, 40.0),
                new Empleado("E12", "Ricardo León", Area.CARDIOLOGIA, 26.5),
                new Empleado("E13", "Mónica Marín", Area.ONCOLOGIA, 36.0),
                new Empleado("E14", "Andrés Salas", Area.ADMINISTRACION, 19.5),
                new Empleado("E15", "Gabriela Paz", Area.RADIOLOGIA, 34.5));

        return personal;
    }

    private static List<RegistroTurno> getTurnos() {
        return List.of(
                new RegistroTurno("E01", LocalDate.of(2024, 10, 1), TipoTurno.NOCHE, 12),
                new RegistroTurno("E02", LocalDate.of(2024, 10, 1), TipoTurno.DIA, 8),
                new RegistroTurno("E01", LocalDate.of(2024, 10, 2), TipoTurno.AUSENCIA, 0),
                new RegistroTurno("E04", LocalDate.of(2024, 10, 2), TipoTurno.DIA, 8),
                new RegistroTurno("E02", LocalDate.of(2024, 10, 3), TipoTurno.GUARDIA, 24),
                new RegistroTurno("E01", LocalDate.of(2024, 10, 3), TipoTurno.NOCHE, 12),
                new RegistroTurno("E04", LocalDate.of(2024, 10, 4), TipoTurno.NOCHE, 12),
                new RegistroTurno("E01", LocalDate.of(2024, 10, 5), TipoTurno.DIA, 8),
                new RegistroTurno("E02", LocalDate.of(2024, 10, 5), TipoTurno.DIA, 8),
                new RegistroTurno("E04", LocalDate.of(2024, 10, 6), TipoTurno.AUSENCIA, 0),
                new RegistroTurno("E01", LocalDate.of(2024, 10, 7), TipoTurno.NOCHE, 12),
                new RegistroTurno("E02", LocalDate.of(2024, 10, 8), TipoTurno.GUARDIA, 24),
                new RegistroTurno("E04", LocalDate.of(2024, 10, 8), TipoTurno.DIA, 8),
                new RegistroTurno("E01", LocalDate.of(2024, 10, 9), TipoTurno.DIA, 8),
                new RegistroTurno("E02", LocalDate.of(2024, 10, 10), TipoTurno.DIA, 8));
    }

}