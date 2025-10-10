import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Store a phone number, digit-by-digit
 */
public class PhoneModel {
    private final List<Integer> digits = new ArrayList<>();
    private final List<PhoneObserver> observers = new ArrayList<>();

    public void addDigit(int newDigit) {
        if (newDigit < 0 || newDigit > 9) {
            // ignore invalid digits to keep model sane
            return;
        }
        digits.add(newDigit);
        notifyObservers(newDigit);
    }

    public List<Integer> getDigits() {
        return Collections.unmodifiableList(digits);
    }

    public String getNumberAsString() {
        StringBuilder sb = new StringBuilder();
        for (Integer d : digits) {
            sb.append(d);
        }
        return sb.toString();
    }

    public void addObserver(PhoneObserver observer) {
        if (observer != null) {
            observers.add(observer);
        }
    }

    public void removeObserver(PhoneObserver observer) {
        observers.remove(observer);
    }

    private void notifyObservers(int newDigit) {
        for (PhoneObserver obs : observers) {
            obs.onDigitAdded(newDigit, this);
        }
    }
}
