import java.util.Scanner;

    public class Main {
        public static void main(String[] args) {

            Scanner input  = new Scanner(System.in);

            try {
                int T = input.nextInt();

                int acertos = 0;

                for (int i = 0; i < 5; i++) {
                    int resposta = input.nextInt();

                    if (resposta == T) {
                        acertos++;
                    }
                }

                System.out.println(acertos);

            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
            input.close();
        }
    }

