public interface PhoneObserver {
    /**
     * Called when a new digit is added to the model.
     * @param newDigit the digit just added (0-9)
     * @param model the phone model source
     */
    void onDigitAdded(int newDigit, PhoneModel model);
}
