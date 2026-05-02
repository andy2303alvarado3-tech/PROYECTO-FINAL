package Datos_del_Paciente;
import java.util.Scanner;

public class Nombre_Edad {
public static void main(String[] args) {

    Scanner entrada = new Scanner(System.in);
    String  dato, identificacion, sintoma, caso, prioridad;
    int horaEntrada, nivelPrioridad = 0;

    System.out.print("Ingrese Nombre y Apellido: ");
    dato = entrada.nextLine();
    System.out.print("Ingrese DPI o Identificacion: ");
    identificacion = entrada.nextLine();
    System.out.println("Ingrese sus sintomas");
    sintoma = entrada.nextLine();
    System.out.println("Descripcion de su caso");
    caso = entrada.nextLine();
    System.out.print("Ingrese nivel de prioridad (leve, medio, grave, Urgente): ");
    prioridad = entrada.nextLine();
    System.out.print("Ingrese hora de entrada: ");
    entrada.nextInt();

    switch (prioridad.toLowerCase()){
        case "Urgente":
            nivelPrioridad = 1;
            break;
        case "Grave":
            nivelPrioridad = 2;
            break;
        case "Medio":
            nivelPrioridad = 3;
            break;
        case "Leve":
            nivelPrioridad = 4;
            break;
        default:
            nivelPrioridad = 5;
            break;
    }

    System.out.printf("%nDATOS DEL PACIENTE: ");
    System.out.printf("%nNombre: %s%nDPI =  " + identificacion, dato);
    System.out.printf("%nSintomas: %s%n Su caso es:" + caso, sintoma);
    System.out.printf("%nPrioridad: %s (Nivel numerico: %d)", prioridad.toLowerCase(), nivelPrioridad);
    System.out.printf("%nHora de Ingreso: %d", horaEntrada);

    System.out.println("Paciente Registrado correctamente en el sistema de triaje.");

}

}
