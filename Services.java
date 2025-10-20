import java.util.List;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.function.Predicate;
import java.time.LocalDate;

public class Services {

    private static final Map<TipoTurno, Double> FACTORES_DE_PAGO = new HashMap<>();

    static {
        FACTORES_DE_PAGO.put(TipoTurno.NOCHE, 1.5);
        FACTORES_DE_PAGO.put(TipoTurno.GUARDIA, 2.0);
        FACTORES_DE_PAGO.put(TipoTurno.DIA, 1.0);
        FACTORES_DE_PAGO.put(TipoTurno.AUSENCIA, 0.0);
    }

    public static void reporteHorastrabajadas() {
        List<RegistroTurno> turnos = getTurnosSinAusencia(Common.getTurnos());
        Map<String, List<Integer>> horasPorEmpleado = Common.agruparPor(
                turnos,
                RegistroTurno::empleadoId,
                turno -> turno.horas());

        System.out.println("\n1. Reporte de Horas Trabajadas:");
        horasPorEmpleado.forEach((id, horas) -> {
            int totalHoras = horas.stream().mapToInt(Integer::intValue).sum();
            System.out.println("ID: " + id + ", Total Horas: " + totalHoras);
        });

    }

    public static void personalTurnosGuardia() {
        List<RegistroTurno> turnosGuardia = Common.filtrarLista(Common.getTurnos(), turno -> turno.tipo() == TipoTurno.GUARDIA);

        List<String> empleadosConGuardiaIds = Common.obtenerValoresUnicos(turnosGuardia, RegistroTurno::empleadoId);    
        
        List<String> nombresGuardia = Common.getEmpleados().stream()
                .filter(empleado -> empleadosConGuardiaIds.contains(empleado.id())) 
                .map(Empleado::nombre)
                .distinct()
                .collect(Collectors.toList());

        System.out.println("\n2. Personal con Turnos de Guardia:");
        nombresGuardia.forEach(nombre -> System.out.println("Nombre: " + nombre));
    }

    public static void calculadoraSalarioMensual(String nombre) {
        List<Empleado> empleados = Common.getEmpleados();

        // Encontrar el empleado por nombre sin distinción de mayúsculas/minúsculas y sin espacios
        Empleado empleado = Common.obtenerElemento(empleados, 
                e -> e.nombre().trim().equalsIgnoreCase(nombre.trim()), 
                "Empleado no encontrado");

        List<RegistroTurno> turnos = Common.getTurnos();

        // Calcular el salario de ese empleado
        double salario = Services.calcularSalario(empleado, turnos);

        // Imprimir el salario de ese empleado
        System.out.println("\n3. Calculadora de Salario Mensual Genérica:");
        System.out.println("El salario de " + empleado.nombre() + " es: " + salario);
    }

    // Método para probar y validar los turnos
    public static void validadorTurnos(int horas) {
        List<RegistroTurno> turnos = Common.getTurnos(); // Obtener la lista de turnos

        // Usar el validador de turnos largos
        List<RegistroTurno> turnosLargos = turnos.stream()
                .filter(validadorTurnosLargos(horas)) // Filtrar los turnos que exceden 10 horas
                .toList(); // Convertir a lista
        
        System.out.println("\n4. Generador de Validadores de Turnos:");
        turnosLargos.forEach(turno -> 
            System.out.println("Fecha: " + turno.fecha() + ", Horas: " + turno.horas())
        );
    }

    // Método principal para calcular el salario de un empleado
    public static double calcularSalario(Empleado empleado, List<RegistroTurno> turnos) {
        return turnos.stream()
                     .filter(turno -> turno.empleadoId().equals(empleado.id()))  // Filtrar turnos del empleado
                     .mapToDouble(turno -> turno.horas() * obtenerFactorDePago(turno.tipo())) // Multiplicar horas por el factor de pago
                     .sum(); // Sumar el salario de todos los turnos
    }

    // Obtener el factor de pago según el tipo de turno
    private static double obtenerFactorDePago(TipoTurno tipoTurno) {
        return FACTORES_DE_PAGO.getOrDefault(tipoTurno, 0.0);
    }   

    private static List<RegistroTurno> getTurnosSinAusencia(List<RegistroTurno> turnos) {
        return filtrarTurnos(turnos, TipoTurno.AUSENCIA);
    }

    private static List<RegistroTurno> filtrarTurnos(List<RegistroTurno> turnos, TipoTurno tipoTurno) {
        return turnos.stream()
                .filter(t -> t.tipo() != tipoTurno)
                .toList();
    }

    // Generador de validadores para turnos
    private static Predicate<RegistroTurno> generarValidadorDeTurnos(int maxHoras) {
        return turno -> turno.horas() > maxHoras;
    }

    // Validador específico para turnos largos (más de 10 horas)
    private static Predicate<RegistroTurno> validadorTurnosLargos(int horas) {
        return generarValidadorDeTurnos(horas); // El valor de 10 representa el límite de horas
    }

    

    

}