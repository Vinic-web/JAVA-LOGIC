import java.util.Scanner;

public class SomaAteZero {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("----SOMA ATE ZERO----");

        int nm = 0;
        int aux;
        do{
            aux = in.nextInt();
            nm += aux;
        }while(aux != 0);

        System.out.println("Soma: " + nm);

        in.close();
    }
}
