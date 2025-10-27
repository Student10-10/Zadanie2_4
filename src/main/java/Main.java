// import static org.junit.jupiter.api.Assertions.assertEquals;

// import org.junit.jupiter.api.Test;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    System.out.println("Wybierz działanie:");
    System.out.println("1 - suma");
    System.out.println("2 - różnica");
    System.out.println("3 - iloczyn");
    System.out.println("4 - iloraz");
    System.out.print("Twój wybór: ");
    int wybor = scanner.nextInt();
    System.out.print("Podaj pierwszą liczbę: ");
    double a = scanner.nextDouble();
    System.out.print("Podaj drugą liczbę: ");
    double b = scanner.nextDouble();
    double wynik;
    switch (wybor) {
        case 1:
            wynik = a + b;
            System.out.println("Suma: " + wynik);
            break;
        case 2:
            wynik = a - b;
            System.out.println("Różnica: " + wynik);
            break;
        case 3:
            wynik = a * b;
            System.out.println("Iloczyn: " + wynik);
            break;
        case 4:
            if (b != 0) {
                wynik = a / b;
                System.out.println("Iloraz: " + wynik);
            } else {
                System.out.println("Nie można dzielić przez zero.");
            }
            break;
        default:
            System.out.println("Nieprawidłowy wybór.");
    }
    scanner.close();
  
      
  }

  // @Test
  // void addition() {
  //     assertEquals(2, 1 + 1);
  // }
}