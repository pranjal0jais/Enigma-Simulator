package org.pranjal.core.plugboard;

import org.pranjal.core.Utility;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Plugboard {
    private Map<Integer, Integer> plugConnection;

    public Plugboard(){
        this.plugConnection = new HashMap<>();
    }

    public int swap(int letterIndex) {
        return plugConnection.getOrDefault(letterIndex, letterIndex);
    }

    public void addPair(char ch1, char ch2){
        if(ch1 == ch2) {
            throw new IllegalArgumentException("Cannot pair same letters");
        }

        if(this.plugConnection.containsKey(Utility.letterToIndex(ch1)) || this.plugConnection.containsKey(Utility.letterToIndex(ch2))) {
            throw new IllegalArgumentException("Connection already exists");
        }

        this.plugConnection.put(Utility.letterToIndex(ch1), Utility.letterToIndex(ch2));
        this.plugConnection.put(Utility.letterToIndex(ch2), Utility.letterToIndex(ch1));
    }

    public void removePair(char ch){
        if(this.plugConnection.containsKey(Utility.letterToIndex(ch))) {
            this.plugConnection.remove(this.plugConnection.get(Utility.letterToIndex(ch)));
            this.plugConnection.remove(Utility.letterToIndex(ch));
        } else {
            throw new IllegalArgumentException("No pair exist");
        }
    }

    public void printPlugboardPairs(){
        System.out.println("Plugboard Connections");
        Set<Integer> printed = new HashSet<>();

        for (Map.Entry<Integer, Integer> entry : this.plugConnection.entrySet()) {
            int a = entry.getKey() + 'A';
            int b = entry.getValue() + 'A';

            if (!printed.contains(a) && !printed.contains(b)) {
                System.out.print("" + (char)a + (char)b + " ");
                printed.add(a);
                printed.add(b);
            }
        }
        System.out.println();
    }
}
