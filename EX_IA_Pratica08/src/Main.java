import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        String opcao = "";
        int n1=0 , n2=0;
        int soma = 0;
        int sub = 0;
        int mult = 0;
        int div = 0;

        opcao = input.nextLine();

        switch (opcao){
            case "somar":
                n1 = input.nextInt();
                n2 = input.nextInt();
                soma = n1 + n2;
                System.out.printf("A soma e : %d %n", soma);
                break;
            case "subtrair":
                n1 = input.nextInt();
                n2 = input.nextInt();
                sub = (Math.abs(n1 - n2));
                System.out.printf("A subtração e : %d %n", sub);
                break;
            case "multiplicar":
                n1 = input.nextInt();
                n2 = input.nextInt();
                mult = n1 * n2;
                System.out.printf("A multiplicacao e : %d %n", mult);
                break;
            case "dividir":
                n1 = input.nextInt();
                n2 = input.nextInt();
                if(n2==0){
                    System.out.println("Atenção, não é possivel dividir o numero por zero");
                } else{
                    div = n1 / n2;
                }
                System.out.printf("A divisao e : %d %n", div);
                break;
            default:
                System.out.println("Opcao invalida");
        }

    }
}
