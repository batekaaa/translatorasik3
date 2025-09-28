import adapter.*;

public class Main {
    public static void main(String[] args) {
        Language english = new EnglishSpeaker();
        english.speak("Hello, how are you?");

        FrenchSpeaker french = new FrenchSpeaker();
        // french.speak("..."); // Такого метода нет!

        Language translatedFrench = new TranslatorAdapter(french);
        translatedFrench.speak("Bonjour, ça va?");
    }
}
