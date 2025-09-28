package adapter;

public class EnglishSpeaker implements Language {
    @Override
    public void speak(String words) {
        System.out.println("Speaking in English: " + words);
    }
}
