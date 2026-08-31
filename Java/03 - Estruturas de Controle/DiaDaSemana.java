    import java.util.Scanner;
    
    public class DiaDaSemana{
        public static void main(String[] args){
            System.out.println("----DIAS DA SEMANA----");
            Scanner in = new Scanner(System.in);
            int n1 = in.nextInt();
            switch(n1){
                case 1: System.out.println("Segunda"); break;
                case 2: System.out.println("Terca"); break;
                case 3: System.out.println("Quarta"); break;
                case 4: System.out.println("Quinta"); break;
                case 5: System.out.println("Sexta"); break;
                case 6: System.out.println("Sabado"); break;
                case 7: System.out.println("Domingo"); break;
                default: System.out.println("Inválido"); break;
            }
            in.close();
        }
    }