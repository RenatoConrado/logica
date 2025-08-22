import static java.lang.System.out;

/**
 * Um número primo é um número maior que 1
 * que só é divisível por 1 e por ele mesmo
 */
public class Ex3 {
    public static void main(String[] args) {
        for (int i = 1; i < 100; i++) {
            isPrime(i);
        }
    }

    public static void isPrime(int number) {
        boolean greaterThan1 = number > 1;
        boolean divisibleBy1 = number % 1 == 0;
        boolean divisibleByItSelf = number % number == 0;

        boolean hasAnotherDivisor = false;
        for (int i = 2; i < number; i++) {
            hasAnotherDivisor = number % i == 0;
            if (hasAnotherDivisor) {
                break;
            }
        }

        boolean isPrime = greaterThan1
                          && divisibleBy1
                          && divisibleByItSelf
                          && !hasAnotherDivisor;
        if (isPrime) {
            out.printf("Número %d é primo%n", number);
        }
    }
}
