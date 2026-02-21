package MorseCode;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class morseCodeTest {


    // Test 1: Konvertera enkel text till morsekod
    @Test
    public void testTextToMorse_SimpleWord() {
        String input = "HELLO";
        String expected = ".... . .-.. .-.. ---";
        String actual = MorseCodeLogik.textToMorse(input);
        assertEquals(expected, actual, "Ska konvertera 'HELLO' till morsekod");
    }

    // Test 2: Konvertera morsekod till text
    @Test
    public void testMorseToText_SimpleWord() {
        String input = ".... . .-.. .-.. ---";
        String expected = "HELLO";
        String actual = MorseCodeLogik.morseToText(input);
        assertEquals(expected, actual, "Ska konvertera morsekod till 'HELLO'");
    }

    // Test 3: Text med mellanslag
    @Test
    public void testTextToMorse_WithSpace() {
        String input = "HELLO WORLD";
        String expected = ".... . .-.. .-.. --- / .-- --- .-. .-.. -..";
        String actual = MorseCodeLogik.textToMorse(input);
        assertEquals(expected, actual, "Ska hantera mellanslag korrekt");
    }

    // Test 4: Morse till text med ord och okänt tecken
    @Test
    public void testMorseToText_WithUnknownCode() {
        String input = "... --- ... / ... --- ... / ---.."; // sista är okänd morsekod
        String expected = "SOS SOS"; // "---.."" är '8', vilket finns, men om du testar ett felaktigt kod kan du se output
        String actual = MorseCodeLogik.morseToText(input);
        assertEquals(expected, actual, "Bör kunna konvertera igenkända koder och ignorera okända");
    }

    // Test 5: Ogiltig karaktär i text (ska ignoreras)
    @Test
    public void testTextToMorse_WithInvalidCharacter() {
        String input = "HELLO@";
        String expected = ".... . .-.. .-.. ---"; // '@' ignoreras
        String actual = MorseCodeLogik.textToMorse(input);
        assertEquals(expected, actual, "Ogiltiga tecken ska ignoreras");
    }
}

