package adapter;

public class TranslatorAdapter implements Language {
    private FrenchSpeaker frenchSpeaker;

    public TranslatorAdapter(FrenchSpeaker frenchSpeaker) {
        this.frenchSpeaker = frenchSpeaker;
    }

    @Override
    public void speak(String words) {
        frenchSpeaker.parler(words);
    }
}
