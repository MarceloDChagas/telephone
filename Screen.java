/**
 * Prints things out to the screen, when needed
 * Printing to the screen:
 *  System.out.println("hello");
 */
public class Screen {
    private final PhoneModel model;
    private final PhoneObserver latestDigitObserver;
    private final PhoneObserver dialingObserver;

    public Screen(PhoneModel model) {
        this.model = model;
        // Observer 1: print the most recent digit
        latestDigitObserver = (newDigit, m) -> System.out.println(newDigit);
        // Observer 2: print the full number in the dialing sentence
        dialingObserver = (newDigit, m) -> System.out.println("Agora discando " + m.getNumberAsString() + "...");

        // Register observers on the model
        this.model.addObserver(latestDigitObserver);
        this.model.addObserver(dialingObserver);
    }
}
