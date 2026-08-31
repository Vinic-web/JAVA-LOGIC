import java.util.Scanner;
import java.util.Locale;
public class ClassificarTriangulo{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);

        System.out.println("----CLASSIFICADOR DE TRIANGULO----");

        Scanner in = new Scanner(System.in);

        double a = in.nextDouble();
        double b = in.nextDouble();
        double c = in.nextDouble();

        if(a + b > c && a + c > b && b + c > a){
            if(a == b && b == c){
                System.out.println("Equilatero");
            }else if(a == b || a == c || b == c){
                System.out.println("Isoceles");
            }
            else{
                System.out.println("Escaleno");
            }
        }else{
            System.out.println("Triangulo inválido");
        }
            in.close();
    }
}