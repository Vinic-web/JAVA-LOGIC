import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("----FIBONACCI----");

        int nm = in.nextInt();
        long anterior = 1;
        long atual = 1;
        for(int i = 1; i <= nm; i++){
            System.out.print(anterior + " ");
            long proximo = anterior + atual;
            anterior = atual;
            atual = proximo;
        }

        in.close();
    }
}