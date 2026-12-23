import java.util.Scanner;

public class Tabuada {
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);

        System.out.println("----TABUADA----");

        int tabuada = in.nextInt();

        for(int i = 1; i <= 10; i++){
            System.out.printf("%d x %d = %d%n", tabuada, i, (tabuada*i));
        }

        in.close();
    }
}