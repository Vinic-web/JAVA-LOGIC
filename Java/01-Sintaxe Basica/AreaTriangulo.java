import java.util.Scanner;

public class AreaTriangulo {
    public static void main(String[] args){

        System.out.println("-----AREA DO TRIANGULO------");
        Scanner in = new Scanner (System.in);
        double base = in.nextDouble();
        double altura = in.nextDouble();

        System.out.printf("Area: %.2f", ((base * altura)/2));
        in.close();
    }
}