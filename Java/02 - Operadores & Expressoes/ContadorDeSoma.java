import java.util.Scanner;

public class ContadorDeSoma {
    public static void main(String[] args){
        System.out.println("-----CONTADOR DE SOMA-----");
        Scanner in = new Scanner(System.in);

        int soma = 0;
        for(int i = 0; i < 5; i++){
            int temp = in.nextInt();
            if(temp > 0){
                soma += temp;
            }
        }
        System.out.print("Soma dos positivos: " + soma);

        in.close();

    }
}