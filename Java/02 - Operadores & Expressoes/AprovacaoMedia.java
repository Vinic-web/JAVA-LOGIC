import java.util.Scanner;
import java.util.Locale;

public class AprovacaoMedia {
    public static void main(String[] args){
        System.out.println("-----APROVACAO POR MEDIA----");
        Locale.setDefault(Locale.US);
        Scanner in = new Scanner(System.in);

        double n1 = in.nextDouble();
        double n2 = in.nextDouble();
        double media = (n1+n2)/2;
        System.out.printf("Media: %.2f%n", media);
        System.out.println(media > 6 ? "Aprovado" : "Reprovado");

        in.close();
    }
}