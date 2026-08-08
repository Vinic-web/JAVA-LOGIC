import java.util.Locale;
import java.util.Scanner;

public class FinanciamentoAutorizado {
    public static void main(String[] args){
        System.out.println("-----FINCAIAMENTO AUTORIZADO-----");
        Locale.setDefault(Locale.US);

        Scanner in = new Scanner(System.in);
        int idade = in.nextInt();
        double renda = in.nextDouble();

        System.out.println(idade >= 18 && renda >= 3000.00 ? "Aprovado" : "Reprovado");

        in.close();
    }
} 