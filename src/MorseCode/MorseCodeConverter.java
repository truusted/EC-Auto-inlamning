package MorseCode;

import java.util.Scanner;

import static MorseCode.MorseCodeLogik.morseToText;
import static MorseCode.MorseCodeLogik.textToMorse;

public class MorseCodeConverter {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Välj konvertering:");
        System.out.println("1. Engelska till morsekod");
        System.out.println("2. Morsekod till engelska");
        System.out.print("Ange val (1 eller 2): ");
        int choice = scanner.nextInt();
        scanner.nextLine(); // Konsumera newline

        if (choice == 1) {
            System.out.print("Ange text att konvertera till morsekod: ");
            String inputText = scanner.nextLine();
            String morse = textToMorse(inputText);
            System.out.println("Morse: " + morse);
        } else if (choice == 2) {
            System.out.print("Ange morsekod att konvertera till engelska (använd mellanslag mellan bokstäver och '/' mellan ord): ");
            String inputMorse = scanner.nextLine();
            String text = morseToText(inputMorse);
            System.out.println("Text: " + text);
        } else if (choice != 1 && choice != 2) {
            System.out.println("Ogiltigt val. Vänligen starta programmet igen och välj 1 eller 2.");
            scanner.close(); // Felhantering2 Avsluta programmet tidigt vid ogiltigt val av mode.
        } else{
            System.out.println("Ogiltigt val.");
        }

        scanner.close();
    }

}

