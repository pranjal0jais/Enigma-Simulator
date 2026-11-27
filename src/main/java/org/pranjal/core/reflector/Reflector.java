package org.pranjal.core.reflector;

import org.pranjal.core.Utility;

public class Reflector{
    private final String wiring;

    public String getWiring(){
        return this.wiring;
    }

    public Reflector(String wiring) {
        this.wiring = wiring;
    }

    public int reflect(int letterIndex){
        return Utility.letterToIndex(wiring.charAt(letterIndex));
    }
}
