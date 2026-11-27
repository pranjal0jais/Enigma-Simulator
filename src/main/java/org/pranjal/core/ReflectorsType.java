package org.pranjal.core;

public enum ReflectorsType {
    A("EJMZALYXVBWFCRQUONTSPIKHGD"),
    B("YRUHQSLDPXNGOKMIEBFZCWVJAT"),
    C("FVPJIAOYEDRZXWGCTKUQSBNMHL");

    private final String wiring;

    ReflectorsType(String wiring) {
        this.wiring = wiring;
    }

    public String getWiring() {
        return wiring;
    }
}
