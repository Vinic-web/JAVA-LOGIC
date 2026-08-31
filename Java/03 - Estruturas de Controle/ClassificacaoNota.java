import java.util.Scanner;

public class ClassificacaoNota {
    public static void main(String[] args){
        System.out.println("----TRADUCAO DE NOTAS----");
        Scanner in = new Scanner(System.in);

        int nota = in.nextInt();

        if(nota <= 4){
            System.out.print("D");
        }else if(nota >=5 && nota <= 6){
            System.out.print("C");
        }else if(nota >=7 && nota <=8){
            System.out.print("B");
        }else{
            System.out.print("A");
        }

        in.close();
    }
}