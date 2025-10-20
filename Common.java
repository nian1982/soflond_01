import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.time.LocalDate;

class Common{

    // Filtrar una lista con una condición
    public static <T> List<T> filtrarLista(List<T> lista, Predicate<T> filtro) {
        return lista.stream()
                    .filter(filtro)
                    .toList();
    }

    // Obtener valores únicos de una lista, aplicando una función de extracción
    public static <T, R> List<R> obtenerValoresUnicos(List<T> lista, Function<T, R> extractor) {
        return lista.stream()
                    .map(extractor)  // Extraer el valor relevante utilizando el extractor
                    .distinct() 
                    .toList();
    }

    // Función genérica para obtener un elemento de una lista basado en un filtro
    public static <T> T obtenerElemento(List<T> lista, Predicate<T> condicion, String mensajeError) {
        return lista.stream()
                    .filter(condicion)
                    .findFirst()
                    .orElseThrow(() -> new IllegalArgumentException(mensajeError));
    }

    /**
     * Agrupa datos de una lista por un filtro
     * parametros = Lista, filtro, datos que se quieren obtener (Retornar)
     * retorno = Map llave -> filtro : valor = datos que se quieren obtener
     * (Retornar)
     */
    public static <T, K, R> Map<K, List<R>> agruparPor(List<T> lista, Function<T, K> criterio,
            Function<T, R> transformador) {
        return lista.stream()
                .collect(Collectors.groupingBy(
                        criterio,
                        Collectors.mapping(transformador, Collectors.toList())));
    }

    public static <T> void imprimirListaDatos(List<T> lista) {
        lista.forEach(System.out::println);
    }

    public static List<Empleado> getEmpleados() {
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

    public static List<RegistroTurno> getTurnos() {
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