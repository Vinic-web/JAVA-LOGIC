import java.util.Scanner;
import java.util.Locale;

public class MenuFormas{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        System.out.println("-----MENU DE FORMAS-----");
        Scanner in = new Scanner(System.in);
        System.out.printf("1 - Quadrado%n2 - Circulo%n3 - Triangulo%n");

        int resp = in.nextInt();
        switch(resp){
            case 1:
                Quadrado();
                break;
            case 2:
                Circulo();
                break;
            case 3:
                Triangulo();
                break;
            default:
                System.out.println("Opcao Invalida!");
        }
        in.close();
    }
    public static void Quadrado(){
        Scanner in = new Scanner(System.in);
        double lado = in.nextDouble();
        System.out.printf("Area do Quadrado: %.2f", lado*lado);
        in.close();
    }
    public static void Circulo(){
        Scanner in = new Scanner(System.in);
        double raio = in.nextDouble();
        System.out.printf("Area do Circulo: %.2f", (Math.PI*(raio*raio)));
        in.close();
    }
    public static void Triangulo(){
        Scanner in = new Scanner(System.in);
        double base = in.nextDouble();
        double height = in.nextDouble();
        System.out.printf("Area do Circulo: %.2f", ((base*height)/2));
        in.close();
    }
}