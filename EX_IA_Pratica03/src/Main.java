import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        String nome = input.nextLine();
        int anoNascmento = input.nextInt();
        int anoAtual = input.nextInt();

        int idade = anoAtual - anoNascmento;

        System.out.printf("%s tem %d anos", nome, idade);

        input.close();
    }
}
