package org.pranjal.core.rotor;

import org.pranjal.core.Utility;

public class Rotor {
    private final String wiring;
    private final int notchPosition;
    private int position;

    public Rotor(String wiring, int notchPosition, int position) {
        this.wiring = wiring;
        this.notchPosition = notchPosition;
        this.position = position;
    }

    public String getWiring() {
        return wiring;
    }

    public int getNotchPosition() {
        return notchPosition;
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(Integer position) {
        this.position = position;
    }

    public int encodeForward(int letterIndex){
        int wiredPos = (letterIndex + this.position) % 26;

        int output = Utility.letterToIndex(this.wiring.charAt(wiredPos));
        int result = (output - this.position + 26) % 26;
        return result;
    }

    public int encodeBackward(int letterIndex){
        int wiredPos = (letterIndex + position) % 26;
        int output = findReverse(wiredPos);
        int result = (output - position + 26) % 26;
        return result;
    }

    private int findReverse(int wiredPos) {
        for(int i = 0; i < 26; i++) {
            if(Utility.letterToIndex(this.wiring.charAt(i)) == wiredPos) {
                return i;
            }
        }
        return -1;
    }

    public void step(){
        this.position = (this.position+1)%26;
    }

}
