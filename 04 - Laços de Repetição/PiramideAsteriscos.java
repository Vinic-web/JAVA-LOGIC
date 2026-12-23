import java.util.Scanner;

public class PiramideAsteriscos {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.println("----PIRAMIDE DE ASTERISCOS----");

        int totalLinhas = in.nextInt();
        for(int i = 1; i <= totalLinhas; i++){
            for(int j = 0; j < i; j++)
                System.out.print("*");
            System.out.println();
        }
        in.close();
        
    }
}