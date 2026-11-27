# Enigma Simulator

A command-line simulation of the WWII Enigma machine, written in Java.

## Features

- **Rotors** with forward/backward signal paths and stepping, including the historical **double-step** anomaly
- **Reflectors** and a configurable **plugboard** (add/remove letter pairs)
- **Symmetric encryption**: encoding a ciphertext with the same settings returns the plaintext
- **Verified** against test vectors (basic message, double-step case, multi-rotor setup with plugboard pairs)
- **Interactive, menu-driven CLI** for choosing rotors, start positions and plugboard pairs, then encoding messages
- **Reset** to the original start positions at any time

## How It Works

Each letter passes through the machine like this:

```
Plugboard -> Rotors (right to left) -> Reflector -> Rotors (left to right) -> Plugboard
```

Before each letter is encoded, the rotors step (the rightmost every time, with carry-over and double-stepping for the others).

> Note: ring settings are not implemented; only rotor start positions are used.

## Getting Started

**Requirements:** Java (JDK 17 or newer recommended) and Maven

```bash
# Clone the repository
git clone https://github.com/pranjal0jais/Enigma-Simulator.git
cd Enigma-Simulator

# Build the project
mvn clean package

# Run the CLI (replace with your main class and jar name)
java -cp target/classes com.example.Main
```

## Usage

1. Pick your rotors and reflector
2. Set the rotor start positions
3. Add any plugboard pairs
4. Enter a message to encode
5. To decrypt, reset to the same settings and encode the ciphertext

## Author

Built by [Pranjal](https://github.com/pranjal0jais).
