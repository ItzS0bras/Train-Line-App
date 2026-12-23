# Train Line App

A command-line application in Java that manages a single-line public transport network: it finds direct journeys between stations and calculates the minimum number of transfers. Built for the Algorithms and Data Structures course (2nd year).

## Features
- Add and remove journeys
- Find the earliest direct journey after a given time
- Find the direct journey with the fewest stops within a time interval
- Calculate the minimum number of transfers between two stations (breadth-first search)
- Save and restore the network between executions (`journeys.ser`)

## Technologies and concepts
Java, hash table with separate chaining, AVL tree, linked lists, queue, BFS, merge sort, binary search, serialization, JUnit 5.

## Design highlights
- Stations and journeys are stored in hash tables for fast lookup by name or ID.
- Each station indexes its departures by time in an AVL tree.
- The data structures are used instead of `java.util` collections, as required by the assignment.

## How to run
Requires JDK 17 or later. From the project root:

```bash
javac -d out Main.java Modules/*.java Exceptions/*.java dataStructures/*.java dataStructures/exceptions/*.java
java -cp out Main line.txt
```

`line.txt` has the number of stations on the first line, followed by one station name per line, in line order:

```
3
Lisbon
Sintra
Cascais
```

If `journeys.ser` already exists, the saved network is restored and the argument is ignored.

## Commands
Each value goes on its own line. Times use the `HH:mm` format.

| Command | Input |
|---|---|
| `addJourney` | ID, number of stops, then each stop with its times |
| `findJourney` | origin, destination, time |
| `findJourneyMinStops` | origin, destination, `min max` (same line) |
| `removeJourney` | ID |
| `minTransfers` | origin, destination |
| `help` | |
| `quit` | |

For `addJourney`, the first stop has only a departure time, the last only an arrival time, and the others have both.

## Tests
JUnit 5 tests are in `dataStructures/tests/`. They can be run from an IDE such as IntelliJ IDEA.

## Authors
Francisco Roque and Francisco Sobral

## Acknowledgements
Base data structure interfaces and classes were provided by the AED teaching team.
