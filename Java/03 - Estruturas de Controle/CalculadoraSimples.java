import java.util.Scanner;
import java.util.Locale;

public class CalculadoraSimples {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        System.out.println("----CALCULADORA SIMPLES----");
        Scanner in = new Scanner(System.in);

        double n1 = in.nextDouble();
        double n2 = in.nextDouble();
        char operador = in.next().charAt(0);


            switch(operador){
                case '/': 
                    if(n2 != 0){
                        System.out.printf("Resultado: %.2f", n1/n2);
                    }else{
                        System.out.println("Erro");
                    }
                    break;
                case '+': System.out.printf("Resultado: %.2f", n1 + n2); break;
                case '-': System.out.printf("Resultado: %.2f", n1 - n2); break;
                case '*': System.out.printf("Resultado: %.2f", n1 * n2); break;
                default: System.out.println("Operador invalido!");
            }
        in.close();
    }
}