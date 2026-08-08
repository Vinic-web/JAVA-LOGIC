import java.util.Scanner;
import java.util.Locale;

public class SalarioLiquido {
    public static void main(String[] args){
        System.out.println("-----SALARIO LIQUIDO-----");

        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);
        double salario = in.nextDouble();

        double inss = salario * 0.11;
        double IR = salario * 0.13335;
        double liquido = salario - inss - IR;

        System.out.printf("INSS: R$ %.2f %nIR: R$ %.2f%nLiquido: R$ %.2f", inss, IR, liquido);
        in.close();
    }
}