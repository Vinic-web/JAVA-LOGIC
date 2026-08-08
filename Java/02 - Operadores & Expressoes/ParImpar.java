import java.util.Scanner;

public class ParImpar{
    public static void main(String[] args){
        System.out.println("-----PAR E IMPAR-----");
        Scanner in = new Scanner(System.in);
        int valor = Math.abs(in.nextInt());
        System.out.println((valor % 2) == 1 ? "Impar" : "Par");
        in.close();
    }
}