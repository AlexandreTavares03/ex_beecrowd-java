import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double venda = - 1;
        int vendValidas = 0;
        double valTotal = 0;
        double medVenValidas = 0;
        
        while (venda != 0){
            venda = input.nextDouble();
                if(venda > 0){
                    vendValidas++;
                    valTotal = valTotal+venda;
                } else {
                    System.out.println("Valor invalido! Digite um valor positivo ou 0 para sair.");
                }
        }

        if(vendValidas>0){
            medVenValidas= valTotal/vendValidas;
        }

        System.out.println(vendValidas);
        System.out.println(valTotal);
        System.out.println("Media:" + medVenValidas);

        input.close();
    }
}
