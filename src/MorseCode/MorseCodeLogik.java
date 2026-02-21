package MorseCode;

import java.util.HashMap;

public class MorseCodeLogik {

    private static final HashMap<Character, String> textToMorse = new HashMap<>();
    private static final HashMap<String, Character> morseToText = new HashMap<>();

    static {
        textToMorse.put('A', ".-");
        textToMorse.put('B', "-...");
        textToMorse.put('C', "-.-.");
        textToMorse.put('D', "-..");
        textToMorse.put('E', ".");
        textToMorse.put('F', "..-.");
        textToMorse.put('G', "--.");
        textToMorse.put('H', "....");
        textToMorse.put('I', "..");
        textToMorse.put('J', ".---");
        textToMorse.put('K', "-.-");
        textToMorse.put('L', ".-..");
        textToMorse.put('M', "--");
        textToMorse.put('N', "-.");
        textToMorse.put('O', "---");
        textToMorse.put('P', ".--.");
        textToMorse.put('Q', "--.-");
        textToMorse.put('R', ".-.");
        textToMorse.put('S', "...");
        textToMorse.put('T', "-");
        textToMorse.put('U', "..-");
        textToMorse.put('V', "...-");
        textToMorse.put('W', ".--");
        textToMorse.put('X', "-..-");
        textToMorse.put('Y', "-.--");
        textToMorse.put('Z', "--..");
        textToMorse.put(' ', "/"); // Mellanslag till '/'

        for (Character key : textToMorse.keySet()) {
            morseToText.put(textToMorse.get(key), key);
        }
    }

    public static String textToMorse(String text) {
        StringBuilder morse = new StringBuilder();
        text = text.toUpperCase();
        for (char c : text.toCharArray()) {
            if (textToMorse.containsKey(c)) {
                morse.append(textToMorse.get(c)).append(" ");
            } else {
                System.out.println("Ogiltig karaktär: " + c + ". Den kommer att ignoreras.");
                //Felhantering1 hoppar över ogiltiga karaktärer
            }
        }
        return morse.toString().trim();
    }

    public static String morseToText(String morse) {
        StringBuilder text = new StringBuilder();
        String[] words = morse.trim().split("\\s*/\\s*"); // Dela på '/'
        for (String word : words) {
            String[] letters = word.trim().split("\\s+");
            for (String letter : letters) {
                if (morseToText.containsKey(letter)) {
                    text.append(morseToText.get(letter));
                } else {
                    System.out.println("Ogiltig morsekod: " + letter);
                }
            }
            text.append(" ");
        }
        return text.toString().trim();
    }

}
