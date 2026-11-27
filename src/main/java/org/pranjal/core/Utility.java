package org.pranjal.core;

public class Utility {

    public static int letterToIndex(char ch) {
        return ch - 'A';
    }

    public static char indexToLetter(int letterIndex){
        return (char) ('A' + letterIndex);
    }
}
