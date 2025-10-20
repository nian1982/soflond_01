import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println("Funcionando...");

        // Services.test();
        Services.reporteHorastrabajadas();
        Services.personalTurnosGuardia();
        Services.calculadoraSalarioMensual("Ana Gómez");
        Services.validadorTurnos(20);
    }



    
}