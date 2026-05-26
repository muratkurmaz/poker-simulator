# Java Poker Simulator

A Java-based five-card poker simulator for dealing random hands and estimating the frequency of common poker hand categories.

## Overview

This project models a standard 52-card deck, deals five-card poker hands, classifies each hand, and reports estimated probabilities using repeated simulation trials.

The simulator currently detects:

- Pair
- Two pair
- Three of a kind
- Straight
- Flush
- Full house
- Four of a kind

## Project Structure

```text
.
├── src/
│   ├── main/java/comp1721/cwk2/
│   │   ├── Card.java
│   │   ├── CardCollection.java
│   │   ├── CardException.java
│   │   ├── Deck.java
│   │   ├── PokerHand.java
│   │   └── PokerStats.java
│   └── test/java/comp1721/cwk2/
│       └── PokerHandSmokeTest.java
├── docs/
│   └── sample-output.txt
├── .github/workflows/
│   └── java-ci.yml
├── .gitignore
├── pom.xml
└── README.md
```

## Requirements

- Java JDK 11 or later
- Git

No external Java libraries are required.

## Run from the Command Line

Compile the source files:

```bash
javac -d out src/main/java/comp1721/cwk2/*.java
```

Run the simulator:

```bash
java -cp out comp1721.cwk2.PokerStats poker.log 1000
```

The first argument is the log file name. The second argument is the number of simulation trials.

Each trial deals 10 five-card hands, so:

```text
1000 trials = 10,000 hands
```

## Example Output

```text
10,000 hands dealt

P(Pair)            = 42.150%
P(Two Pair)        =  4.780%
P(Three of a Kind) =  2.050%
P(Straight)        =  0.420%
P(Flush)           =  0.190%
P(Full House)      =  0.150%
P(Four of a Kind)  =  0.020%
```

The exact values vary between runs because the deck is shuffled randomly.

## Run Smoke Tests

Compile the main source files:

```bash
javac -d out src/main/java/comp1721/cwk2/*.java
```

Compile the smoke test:

```bash
javac -cp out -d out_test src/test/java/comp1721/cwk2/PokerHandSmokeTest.java
```

Run the smoke test:

```bash
java -cp out:out_test comp1721.cwk2.PokerHandSmokeTest
```

On Windows CMD, use `;` instead of `:` in the classpath:

```cmd
java -cp out;out_test comp1721.cwk2.PokerHandSmokeTest
```

## Main Classes

| Class | Purpose |
|---|---|
| `Card` | Represents a single playing card with rank and suit |
| `Deck` | Builds, shuffles, and deals from a standard 52-card deck |
| `PokerHand` | Stores five cards and checks hand categories |
| `PokerStats` | Runs repeated simulations and prints estimated probabilities |
| `CardException` | Handles invalid card/deck/hand operations |

## Notes

This is a compact educational Java project focused on object-oriented design, collections, simulation, and basic probability estimation. The code is organised using a standard Java package layout so it can be built locally or extended into a larger Maven project.

## Future Improvements

- Add full JUnit tests
- Add straight flush and royal flush detection
- Make the number of hands per trial configurable
- Add deterministic random seeds for reproducible experiments
- Refactor hand classification into a single ranking method

## Author

Murat Kurmaz
