import java.util.Scanner;

public class MaiorEMenor {
    public static void main(String[] args){
        Scanner in = new Scanner (System.in);
        System.out.println("----MAIOR E MENOR----");

        int maior, menor, aux;

            aux = in.nextInt();
            maior = aux;
            menor = aux;
        for(int i = 0; i < 9; i++){
            aux = in.nextInt();
            if(maior < aux)
                maior = aux;
            if(menor > aux)
                menor = aux;
        }

        System.out.printf("Maior: %d%nMenor: %d", maior, menor);

        in.close();
    }
}
