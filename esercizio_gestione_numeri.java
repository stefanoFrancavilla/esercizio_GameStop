package corso_java;
import java.util.Scanner;
public class esercio_completo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*Esercizio: Menu di gestione numeri*/


        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci un numero: ");
        int n = scanner.nextInt();
        scanner.nextLine();

        boolean run = true;

        while (run) {
            System.out.println("\n=== Menù Principale ===");
            System.out.println("1. Stampare tutti i numeri da 1 a n");
            System.out.println("2. Stampare tutti i numeri pari da 1 a n");
            System.out.println("3. Stampare tutti i numeri dispari da 1 a n");
            System.out.println("4. Verificare se un numero è pari o dispari");
            System.out.println("5. Uscire");

            System.out.print("Scelta: ");
            int scelta = scanner.nextInt();

            switch (scelta) {
                case 1:
                    System.out.println("Tutti i numeri da 1 a " + n + " sono:");
                    for (int i = 1; i <= n; i++) {
                        System.out.print(i + " ");
                    }
                    System.out.println();
                    break;

                case 2:
                    System.out.println("Tutti i numeri pari da 1 a " + n + " sono:");
                    for (int i = 1; i <= n; i++) {
                        if (i % 2 == 0) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 3:
                    System.out.println("Tutti i numeri dispari da 1 a " + n + " sono:");
                    for (int i = 1; i <= n; i++) {
                        if (i % 2 != 0) {
                            System.out.print(i + " ");
                        }
                    }
                    System.out.println();
                    break;

                case 4:
                    if (n % 2 == 0) {
                        System.out.println("Il numero inserito è pari");
                    } else {
                        System.out.println("Il numero inserito è dispari");
                    }
                    break;

                case 5:
                    run = false;
                    System.out.println("Uscita dal menù.");
                    break;

                default:
                    System.out.println("Scelta non valida.");
                    break;
            }
        }

        scanner.close();
    }
}
