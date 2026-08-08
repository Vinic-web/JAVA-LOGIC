import java.util.Scanner;
import java.util.Locale;

public class CirculoCompleto {
    public static void main(String[] args){
        System.out.println("-----CIRCULO COMPLETO-----");

        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);
        double raio = in.nextDouble();

        System.out.printf("Area: %.2f%nPerimetro: %.2f", (Math.PI*(raio * raio)), ((2*(Math.PI))*raio));
        in.close();
    }
}