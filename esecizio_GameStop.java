package corso_java;
import java.util.Scanner;
public class esecizio_GameStop {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner scanner = new Scanner(System.in);
	
		double contoParziale = 0;
		double fifa26 = 90;
		double minecraft = 56;
		double gta6 = 99;
		double batman = 39.5;
		double crush = 29.5;
		
		boolean run = true;
		
		while (run) {
			System.out.println("\n === Menù Principale === ");
			System.out.println("1. Aggiungi un gioco al carrello");
			System.out.println("2. Rimuovi un gioco dal carrello");
			System.out.println("3. Mostra carrello e totale parziale");
			System.out.println("4. Esci dal progamma");
			int opzione = scanner.nextInt();
			
			
		switch (opzione) {
		
		case 1:
			System.out.println("\n ---Menù Giochi---");
			System.out.println("1. fifa 26 - € " + fifa26);
			System.out.println("2. minecraft - € " + minecraft);
			System.out.println("3. gta 6 - € " + gta6);
			System.out.println("4. batman - € " + batman);
			System.out.println("5. crush - € " + crush);
			System.out.println("scegli un gioco");
			int scelta = scanner.nextInt();
			
			switch (scelta) {
			case 1: contoParziale += fifa26; break;
			case 2: contoParziale += minecraft; break;
			case 3: contoParziale += gta6; break;
			case 4: contoParziale += batman; break;
			case 5: contoParziale += crush; break;
			default : System.out.println("Scelta non valida");
			}
			System.out.println("conto parziale carrello : € " + contoParziale);
			break;
			
		case 2: {
			System.out.println("\n ---Rimuovi Giochi---");
			System.out.println("1. fifa 26 - € " + fifa26);
			System.out.println("2. minecraft - € " + minecraft);
			System.out.println("3. gta 6 - € " + gta6);
			System.out.println("4. batman - € " + batman);
			System.out.println("5. crush - € " + crush);
			System.out.println("scegli un gioco");
			int scelta2 = scanner.nextInt();
			
			switch (scelta2) {
			case 1: contoParziale -= fifa26; break;
			case 2: contoParziale -= minecraft; break;
			case 3: contoParziale -= gta6; break;
			case 4: contoParziale -= batman; break;
			case 5: contoParziale -= crush; break;
			default : System.out.println("Scelta non valida");
			
			contoParziale = Math.max(0,  contoParziale);
		}
			System.out.println("conto parziale carrello € " + contoParziale);
			break;
			
			}
		    case 3: {
		    
		    	System.out.println("il conto Parziale del carrello è di : € " + contoParziale);
			break;
		    }
		    case 4: {
		    	System.out.println("il conto Totale del carrello è di : € " + contoParziale);
		    	System.out.println("chiusura programma");
		    	run = false;
		    	break;
		    }
		    default : 
		    	System.out.println("scelta non valida");
		   
		
	  }
    } scanner.close();
  }
}
