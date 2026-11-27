package org.pranjal.core;

import org.pranjal.core.plugboard.Plugboard;
import org.pranjal.core.reflector.Reflector;
import org.pranjal.core.rotor.Rotor;

public class EnigmaMachine{
    private final Rotor left;
    private final Rotor middle;
    private final Rotor right;
    private final Reflector reflector;
    private final Plugboard plugboard;
    private final int leftPosition;
    private final int middlePosition;
    private final int rightPosition;

    public EnigmaMachine(RotorType leftRotor, RotorType middleRotor, RotorType rightRotor, ReflectorsType reflectorType,
                         int leftPosition, int middlePosition, int rightPosition){
        this.left = new Rotor(leftRotor.getWiring(), leftRotor.getNotchPosition(), leftPosition);
        this.middle = new Rotor(middleRotor.getWiring(), middleRotor.getNotchPosition(), middlePosition);
        this.right = new Rotor(rightRotor.getWiring(), rightRotor.getNotchPosition(), rightPosition);
        this.reflector = new Reflector(reflectorType.getWiring());
        this.plugboard = new Plugboard();
        this.leftPosition = leftPosition;
        this.middlePosition = middlePosition;
        this.rightPosition = rightPosition;
    }

    public void addPlugboardPair(char ch1, char ch2){
        this.plugboard.addPair(ch1, ch2);
    }

    public void removePlugboardPair(char ch){
        this.plugboard.removePair(ch);
    }

    public void printPlugboardConnections(){
        this.plugboard.printPlugboardPairs();
    }

    public String encode(String plaintext){
        StringBuilder encryptedText = new StringBuilder();
        for(char ch : plaintext.toCharArray()) {
            encryptedText.append(encode(ch));
        }
        return encryptedText.toString();
    }

    public String getCurrentRotorsPosition(){
        char leftChar = (char) ('A' + left.getPosition());
        char middleChar = (char) ('A' + middle.getPosition());
        char rightChar = (char) ('A' + right.getPosition());
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(leftChar).append(middleChar).append(rightChar).append("]");
        return sb.toString();
    }

    public char encode(char plaintext){
        stepRotors();
        int letterIndex = plaintext - 'A';

        int swappedLetterIndex = this.plugboard.swap(letterIndex);

        int forward = this.left.encodeForward(this.middle.encodeForward(this.right.encodeForward(swappedLetterIndex)));

        int reflectedLetterIndex = this.reflector.reflect(forward);

        int backward = this.right.encodeBackward(this.middle.encodeBackward(this.left.encodeBackward(reflectedLetterIndex)));

        int finalSwappedLetterIndex = this.plugboard.swap(backward);

        return (char) (finalSwappedLetterIndex + 'A');
    }

    public void reset(){
        this.left.setPosition(this.leftPosition);
        this.middle.setPosition(this.middlePosition);
        this.right.setPosition(this.rightPosition);
    }

    private void stepRotors() {
        boolean stepMiddle = (this.right.getNotchPosition() == this.right.getPosition()
                || this.middle.getNotchPosition() == this.middle.getPosition());
        boolean stepLeft = (this.middle.getNotchPosition() == this.middle.getPosition());

        this.right.step();
        if(stepMiddle) this.middle.step();
        if(stepLeft) this.left.step();
    }
}
