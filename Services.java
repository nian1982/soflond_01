import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.time.LocalDate;

public class Services {

    public static void test() {
        // Map<String, List<Empleado>> agrupadosPorId = agruparPor(getEmpleados(),
        // Empleado::area);
        // System.out.println("\nAgrupados por ID:");
        // agrupadosPorId.forEach((area, empleadosArea) -> System.out.println(id + ": "
        // + empleadosArea));

        // Map<String, List<RegistroTurno>> turnosporId = agruparPor(getTurnos(),
        // RegistroTurno::empleadoId);
        // turnosporId.forEach((id, ) -> );

        Map<Area, String[]> agrupadosPorArea = agruparPor(getEmpleados(), Empleado::area, Empleado::nombre);
        System.out.println("\nAgrupados por Area (con nombres):");
        for (Map.Entry<Area, String[]> entry : agrupadosPorArea.entrySet()) {
            System.out.println(entry.getKey() + ": " + Arrays.toString(entry.getValue())); // Usamos Arrays.toString
        }

        Map<Area, String[]> agrupadosPorHoras = agruparPor(getEmpleados(), Empleado::area, Empleado::nombre);
        System.out.println("\nAgrupados por Area (con nombres):");
        for (Map.Entry<Area, String[]> entry : agrupadosPorArea.entrySet()) {
            System.out.println(entry.getKey() + ": " + Arrays.toString(entry.getValue())); // Usamos Arrays.toString
        }

        Map<Double, String[]> agrupadosPorSalario = agruparPor(getEmpleados(), Empleado::salarioBaseHora,
                Empleado::nombre);

        // Agrupar por empleadoId y sumar las horas
        Map<String, String[]> horasPorEmpleado = agruparPor(
                getTurnos(), // Lista de turnos
                RegistroTurno::empleadoId, // Criterio de agrupamiento: agrupamos por id de empleado
                turno -> String.valueOf(turno.horas()) // Transformamos a String el valor de horas
        );

        // Mostrar los resultados
        horasPorEmpleado.forEach((id, horas) -> System.out.println("ID: " + id + ", Horas: " + Arrays.toString(horas)));

    }

    private static <T, K> Map<K, String[]> agruparPor(List<T> lista, Function<T, K> criterio,
            Function<T, String> transformador) {
        // Agrupamos por la clave proporcionada por el criterio
        return lista.stream()
                .collect(Collectors.groupingBy(
                        criterio, // Clave de agrupamiento
                        Collectors.mapping(transformador, Collectors.toList()) // Transformamos los elementos a String
                ))
                .entrySet().stream()
                .collect(Collectors.toMap(
                        Map.Entry::getKey, // Clave del grupo
                        entry -> entry.getValue().toArray(new String[0]) // Convertimos la lista a un array de Strings
                ));
    }

    // private static <T, K> Map<K, String[]> agruparPor(List<T> lista, Function<T,
    // K> criterio,
    // Function<T, String> transformador) {
    // return lista.stream()
    // .collect(Collectors.groupingBy(
    // criterio,
    // Collectors.mapping(transformador, Collectors.toList())))
    // .entrySet().stream()
    // .collect(Collectors.toMap(
    // Map.Entry::getKey,
    // entry -> entry.getValue().toArray(new String[0])));
    // }

    // private static <T, K> Map<K, List<T>> agruparPor(List<T> lista, Function<T,
    // K> criterio) {
    // return lista.stream()
    // .collect(Collectors.groupingBy(criterio));
    // }

    private static List<RegistroTurno> getTurnosSinAusencia(List<RegistroTurno> turnos) {
        return filtrarTurnos(turnos, TipoTurno.AUSENCIA);
    }

    private static List<RegistroTurno> filtrarTurnos(List<RegistroTurno> turnos, TipoTurno tipoTurno) {
        return turnos.stream()
                .filter(t -> t.tipo() != tipoTurno)
                .toList();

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