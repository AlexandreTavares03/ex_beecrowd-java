import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int qtd = input.nextInt();
        while (qtd <= 0){
           System.out.println("qtd precisa ser um numero positivo");
           qtd = input.nextInt();
        }

        double[] tempos = new double[qtd];
        double mediaTemp = 0;
        double somaTemp = 0;

        for(int i = 0; i < tempos.length ; i++){
            System.out.println("Digite os tempos");
            tempos[i] = input.nextDouble();
        }

        double menorTemp = tempos[0];
        double maiorTemp = tempos[0];

        for (int i = 0; i <tempos.length; i ++){
            if(tempos[i] < menorTemp){
                menorTemp = tempos[i];
            }
        }

        for (int i = 0; i < tempos.length; i ++){
            if(tempos[i] > maiorTemp){
                maiorTemp = tempos[i];
            }
        }

        for (int i = 0; i < tempos.length; i++) {
            somaTemp = somaTemp + tempos[i];
        }
        mediaTemp = somaTemp/qtd;

        int treinosAbaixoOuIgualMedia = 0;
        for (int i = 0; i < tempos.length; i++) {
            if (tempos[i] <= mediaTemp) {
                treinosAbaixoOuIgualMedia++;
            }
        }

        System.out.println("Menor tempo: " + menorTemp);
        System.out.println("Maior tempo: " + maiorTemp);
        System.out.printf("Média tempo: %.2f%n",mediaTemp);
        System.out.println("Treinos com tempo menor ou igual a media: " + treinosAbaixoOuIgualMedia);

        input.close();
    }
}
