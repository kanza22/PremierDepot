package tp1;

import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Veuillez entrer un numéro de programme (1, 2, 3, 4) : ");
        int choix;

        try {
            choix = scanner.nextInt();
        } catch (Exception e) {
            System.out.println("Entrée invalide. Veuillez entrer un entier.");
            scanner.close();
            return;
        }

        Program p;
        switch (choix) {
            case 1:
                p = new Program1();
                break;
            case 2:
                p = new Program2();
                break;
            case 3:
                p = new Program3();
                break;
            case 4:
            	p = new Program4();
            	break;
            default:
                System.out.println("Numéro de programme invalide.");
                scanner.close();
                return;
        }

        p.go();
        scanner.close();
    }
}
