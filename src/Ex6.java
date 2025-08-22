import java.util.InputMismatchException;
import java.util.Scanner;

import static java.lang.System.err;
import static java.lang.System.out;

/**
 * Crie um código onde o usuário digite uma expressão qualquer que use parênteses.
 * Seu aplicativo deverá analisar se
 * a expressão passada está com os parênteses abertos e fechados na ordem correta.
 */
public class Ex6 {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        out.println("Iniciando Programa");

        boolean executing = true;
        while (executing) {
            try {
                out.print("Digite uma expressão com parênteses: ");
                String expression = scanner.nextLine();

                {
                    boolean hasLeftBracket = expression.contains("(");
                    boolean hasRightBracket = expression.contains(")");
                    if (!hasLeftBracket || !hasRightBracket) {
                        throw new InputMismatchException();
                    }
                }

                var leftBracketIndex = expression.indexOf("(");
                var rightBracketIndex = expression.indexOf(")");
                if (leftBracketIndex < rightBracketIndex) {
                    out.println("Parênteses nos lugares certos");
                    executing = false;
                } else {
                    out.println("Parênteses nos lugares errados");
                }
            }
            catch (InputMismatchException e) {
                err.println("Digite uma expressão com ambos os parênteses");
                scanner.nextLine();
            }
            catch (Exception e) {
                err.println("Exceção Inesperada: " + e.getMessage());
            }
        }

        out.println("Encerrando Programa");
        scanner.close();
    }
}
