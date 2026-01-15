import java.util.Scanner;
public class Calcular_radio {
public static void main (String[]args){
    Scanner scanner = new Scanner (System.in);
    final double PI=3.1416;
    Double radio;
    Double resultado;
    //imprimimos en pantalla
    System.out.print("Hola buenas tardes");
    System.out.print("Introduce el radio: ");
    radio = scanner.nextDouble();
    resultado = PI*radio*radio;
    System.out.print("Tu resultado de tu area es: "+resultado);

}
}