package org.pranjal.cli;

import org.pranjal.core.EnigmaMachine;
import org.pranjal.core.ReflectorsType;
import org.pranjal.core.RotorType;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Interactive {

    private static final Scanner sc = new Scanner(System.in);

    private static RotorType[] rotors = new RotorType[3];
    private static ReflectorsType reflector;
    private static String start;
    private static final List<String> pairs = new ArrayList<>();
    private static boolean autoReset = true;

    private static EnigmaMachine enigma;

    public static void run() {
        run(List.of(RotorType.I, RotorType.II, RotorType.III), ReflectorsType.B, "AAA", List.of());
    }

    public static void run(List<RotorType> initialRotors, ReflectorsType initialReflector,
                           String initialStart, List<String> initialPairs) {
        rotors = initialRotors.toArray(new RotorType[0]);
        reflector = initialReflector;
        start = initialStart;
        pairs.clear();
        pairs.addAll(initialPairs);
        enigma = build();

        System.out.println("=== Enigma Simulator ===");

        boolean running = true;
        while (running) {
            printMenu();
            try {
                switch (prompt("> ").trim()) {
                    case "1" -> setRotors();
                    case "2" -> setReflector();
                    case "3" -> setStart();
                    case "4" -> plugboardMenu();
                    case "5" -> processMessage();
                    case "6" -> resetRotors();
                    case "7" -> toggleAutoReset();
                    case "8" -> showConfig();
                    case "0" -> running = false;
                    default -> System.out.println("Unknown option.");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye.");
    }

    private static EnigmaMachine build() {
        EnigmaMachine m = new EnigmaMachine(
                rotors[0], rotors[1], rotors[2],
                reflector,
                start.charAt(0) - 'A', start.charAt(1) - 'A', start.charAt(2) - 'A');
        for (String p : pairs) {
            m.addPlugboardPair(p.charAt(0), p.charAt(1));
        }
        return m;
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("1) Set rotors");
        System.out.println("2) Set reflector");
        System.out.println("3) Set start positions");
        System.out.println("4) Plugboard");
        System.out.println("5) Encrypt / decrypt text");
        System.out.println("6) Reset rotors to start positions");
        System.out.println("7) Auto-reset before each message: " + (autoReset ? "ON" : "OFF") + " (toggle)");
        System.out.println("8) Show settings");
        System.out.println("0) Exit");
    }

    private static void setRotors() {
        System.out.println("Available rotors: " + Arrays.toString(RotorType.values()));
        String[] parts = prompt("Rotors, left to right (e.g. I II III): ")
                .trim().toUpperCase().split("[\\s,]+");
        if (parts.length != 3) {
            System.out.println("Enter exactly 3 rotors.");
            return;
        }

        RotorType[] chosen = new RotorType[3];
        for (int i = 0; i < 3; i++) {
            chosen[i] = findRotor(parts[i]);
            if (chosen[i] == null) {
                System.out.println("Unknown rotor '" + parts[i] + "'.");
                return;
            }
        }
        if (chosen[0] == chosen[1] || chosen[1] == chosen[2] || chosen[0] == chosen[2]) {
            System.out.println("Each rotor can only be used once.");
            return;
        }

        rotors = chosen;
        enigma = build();
        System.out.println("Rotors set.");
    }

    private static void setReflector() {
        System.out.println("Available reflectors: " + Arrays.toString(ReflectorsType.values()));
        String in = prompt("Reflector: ").trim().toUpperCase();

        ReflectorsType chosen = null;
        for (ReflectorsType r : ReflectorsType.values()) {
            if (r.name().equals(in)) chosen = r;
        }
        if (chosen == null) {
            System.out.println("Unknown reflector '" + in + "'.");
            return;
        }

        reflector = chosen;
        enigma = build();
        System.out.println("Reflector set.");
    }

    private static void setStart() {
        String in = prompt("Start positions, left to right (e.g. ADU): ").trim().toUpperCase();
        if (!in.matches("[A-Z]{3}")) {
            System.out.println("Enter exactly 3 letters, A-Z.");
            return;
        }

        start = in;
        enigma = build();
        System.out.println("Start positions set.");
    }

    private static void plugboardMenu() {
        System.out.println("Plugboard: " + (pairs.isEmpty() ? "(no cables)" : String.join(" ", pairs)));
        String choice = prompt("[a]dd pair, [r]emove pair, [c]lear all, [b]ack: ").trim().toLowerCase();

        switch (choice) {
            case "a" -> {
                String in = prompt("Pair (e.g. AM): ").trim().toUpperCase().replace(" ", "");
                if (!in.matches("[A-Z]{2}")) {
                    System.out.println("Enter two letters, e.g. AM.");
                    return;
                }
                if (in.charAt(0) == in.charAt(1)) {
                    System.out.println("A letter can't be plugged to itself.");
                    return;
                }
                enigma.addPlugboardPair(in.charAt(0), in.charAt(1)); // throws if a letter is already used
                pairs.add(in);
                System.out.println("Added " + in + ".");
            }
            case "r" -> {
                String in = prompt("Either letter of the pair to remove: ").trim().toUpperCase();
                if (!in.matches("[A-Z]")) {
                    System.out.println("Enter a single letter.");
                    return;
                }
                enigma.removePlugboardPair(in.charAt(0)); // throws if not plugged
                pairs.removeIf(p -> p.indexOf(in.charAt(0)) >= 0);
                System.out.println("Removed.");
            }
            case "c" -> {
                pairs.clear();
                enigma = build();
                System.out.println("Plugboard cleared.");
            }
            default -> { }
        }
    }

    private static void processMessage() {
        String raw = prompt("Text (spaces and punctuation are removed): ");
        String text = raw.toUpperCase().replaceAll("[^A-Z]", "");
        if (text.isEmpty()) {
            System.out.println("Nothing to encode.");
            return;
        }
        if (autoReset) enigma.reset();
        String out = enigma.encode(text);

        System.out.println("Output:  " + out);
        System.out.println("Grouped: " + group(out));
        if (!autoReset) {
            System.out.println("(Rotors have advanced. Use option 6 to reset before decrypting.)");
        }
    }

    private static void resetRotors() {
        enigma.reset();
        System.out.println("Rotors reset to " + start + ".");
    }

    private static void toggleAutoReset() {
        autoReset = !autoReset;
        System.out.println("Auto-reset is now " + (autoReset ? "ON" : "OFF")
                + (autoReset ? " (each message starts at the start positions)."
                             : " (rotors keep stepping between messages; use option 6 to reset)."));
    }

    private static void showConfig() {
        System.out.println("Rotors (L M R): " + rotors[0] + " " + rotors[1] + " " + rotors[2]);
        System.out.println("Reflector:      " + reflector);
        System.out.println("Start position: " + start);
        System.out.println("Plugboard:      " + (pairs.isEmpty() ? "none" : String.join(" ", pairs)));
        System.out.println("Auto-reset:     " + (autoReset ? "ON" : "OFF"));
    }

    private static RotorType findRotor(String name) {
        for (RotorType r : RotorType.values()) {
            if (r.name().equals(name)) return r;
        }
        return null;
    }

    private static String group(String s) {
        return s.replaceAll("(.{5})(?=.)", "$1 ");
    }

    private static String prompt(String msg) {
        System.out.print(msg);
        if (!sc.hasNextLine()) {
            System.out.println();
            System.exit(0);
        }
        return sc.nextLine();
    }
}
