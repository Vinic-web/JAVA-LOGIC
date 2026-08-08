import java.util.Scanner;
public class SaudacaoSimples {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("-----SAUDACAO------");
        String nome = in.nextLine();
        int idade = in.nextInt();
        System.out.println("\nOlá " + nome + "! Voce tem " + idade + " anos.");
        in.close();
    }
}