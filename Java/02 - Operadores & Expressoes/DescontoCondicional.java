import java.util.Locale;
import java.util.Scanner;

public class DescontoCondicional {
    public static void main(String[] args){
        System.out.println("-----DESCONTO CONDICIONAL-----");
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);
        double n1 = in.nextDouble();

        System.out.println(n1 > 200 ? "Valor final: " + (n1 * 0.9) : "Valor final: " + n1);

        in.close();
    }
}