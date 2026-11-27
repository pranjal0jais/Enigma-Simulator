package org.pranjal.core;

public enum RotorType {
    I("EKMFLGDQVZNTOWYHXUSPAIBRCJ", 16),
    II("AJDKSIRUXBLHWTMCQGZNPYFVOE", 4),
    III("BDFHJLCPRTXVZNYEIWGAKMUSQO", 21),
    IV("ESOVPZJAYQUIRHXLNFTGKDCMWB", 9),
    V("VZBRGITYUPSDNHLXAWMJQOFECK", 25);

    private final String wiring;
    private final int notchPosition;

    RotorType(String wiring, int notchPosition) {
        this.wiring = wiring;
        this.notchPosition = notchPosition;
    }

    public String getWiring() {
        return wiring;
    }

    public int getNotchPosition() {
        return notchPosition;
    }
}