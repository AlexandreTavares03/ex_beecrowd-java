import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int[] num = new int[5];
        int soma = 0;

        for(int i = 0; i<num.length; i++){
            num[i] = input.nextInt();
        }

        int maior = num[0];

        for(int i =0; i < num.length; i++){
            System.out.println(num[i]);
        }

        for(int i =0; i < num.length; i++){
            soma = soma + num[i];
        }
        System.out.println(soma);

        for(int i =0; i < num.length; i++){
            if(num[i]> maior){
                maior=num[i];

            }
        }
        System.out.println(maior);

    input.close();
    }
}
