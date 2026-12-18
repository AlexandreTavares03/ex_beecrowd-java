import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        int qtdTotalVoto = input.nextInt();
        int brancos = input.nextInt();
        int nulos = input.nextInt();
        int validos = input.nextInt();

        brancos = (brancos * 100)/200;
        nulos = (nulos * 100)/200;
        validos = (validos * 100)/200;

        System.out.println(brancos + "%");
        System.out.println(nulos + "%");
        System.out.println(validos + "%");

        input.close();
    }
}
