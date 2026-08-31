import java.util.Scanner;
import java.util.Locale;

public class CategoriaIMC{
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        System.out.println("----CATEGORIA IMC----");
        Scanner in = new Scanner(System.in);

        double peso = in.nextDouble();
        double altura = in.nextDouble();

        double IMC = peso/(altura*altura);

        if(IMC < 18.5){
            System.out.
            printf("IMC: %.2f%nAbaixo do peso", IMC );
        }else if(IMC <= 24.9){
            System.out.
            printf("IMC: %.2f%nNormal", IMC);
        }else if(IMC <= 29.9){
            System.out.
            printf("IMC: %.2f%nSobrepeso", IMC);
        }else{
            System.out.
            printf("IMC: %.2f%nObeso", IMC);
        }
        in.close();
    }
}