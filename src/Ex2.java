import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Crie um programa onde o computador vai sortear um número entre 0 e 100,
 * em seguida o usuário tentará adivinhar até acertar,
 * ajudando o usuário dizendo se é maior ou menor o número,
 * e no final diga quantas vezes ele tentou acertar.
 */
public class Ex2 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        var randomNumber = (int) (Math.random() * 101);
        out.println("Adivinhe o número aleatório entre 0 a 100: " + randomNumber);

        boolean isCorrect = false;
        int tryCount = 0;
        while (!isCorrect) {
            int guessedNumber = -1;
            try {
                out.print("Digite um número: ");
                guessedNumber = scanner.nextInt();

                tryCount++;

                if ((guessedNumber < 0) || (guessedNumber > 100)) {
                    throw new InputMismatchException();
                }

                if (guessedNumber < randomNumber) {
                    out.println("O seu número é menor que o aleatório");
                }
                if (guessedNumber > randomNumber) {
                    out.println("O seu número é maior que o aleatório");
                }
            }
            catch (InputMismatchException e) {
                err.println("Digite um numero valido");
                scanner.nextLine();
            }
            catch (Exception e) {
                err.println("Exceção Inesperada: " + e.getMessage());
            }

            if (guessedNumber == randomNumber) {
                isCorrect = true;
            }
            out.println();
        }
        out.println("Acertou: " + randomNumber);
        out.println("Numero de Tentativas: " + tryCount);

        out.println("Fechando Programa");
        scanner.close();
    }
}
