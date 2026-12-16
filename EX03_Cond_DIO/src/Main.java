import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner (System.in);

        int num1 = 0;
        int num2 = 0;
        String opcao;

        System.out.println("Informe o 1° numero :");
        num1 = input.nextInt();
        System.out.println("Informe o 2° numero :");
        num2 = input.nextInt();

        if(num2 < num1){
            System.out.println("ATENÇÃO!! O 2° numero necessariamente deve ser maior que o primeiro");
        } else {
            input.nextLine();
            System.out.println("Escolha uma opção (par ou impar");
            opcao = input.nextLine();
            switch (opcao){
                case "par":
                    for(int i = num1 + 1; i < num2 ; i++ ){
                        if(i % 2 == 0){
                            System.out.println(i);
                        }
                    }
                    break;
                case "impar":
                    for(int i = num1 + 1; i < num2 ; i++ ){
                        if(i % 2 != 0){
                            System.out.println(i);
                        }
                    }
                break;
            }
        }

        input.close();
    }
}
