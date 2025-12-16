# Longhorn Network Lab

**ECE 422C Lab 4, 5, and 6**
**Author:** Niranjan Telkikar

---

## Project Description

Longhorn Network Lab is a Java-based simulation of a student social network. The system models students as nodes in a weighted, undirected graph and applies classical algorithms to support roommate matching, pod formation, and internship referral discovery. Concurrency is used to simulate asynchronous interactions such as friend requests and chat messaging.

The design follows the provided UML diagram and prescribed method signatures.

---

## System Architecture

### Core Domain Classes

#### `Student` (abstract)

* Fields: name, age, gender, year, major, GPA, roommatePreferences, previousInternships
* Method:

  * `calculateConnectionStrength(Student other) : int`

#### `UniversityStudent` (extends `Student`)

* Concrete implementation of connection strength calculation
* Accessors for all student attributes

Connection strength rules:

* +5 if students are roommates
* +4 per shared internship
* +3 if same major
* +2 if same age

---

### Graph Representation

#### `StudentGraph`

* Representation: adjacency list
* Internal structure:

  * `Map<UniversityStudent, List<Edge>>`

Methods:

* Constructor initializes nodes
* `addEdge(student1, student2, weight)`
* `getNeighbors(student)`
* `getAllNodes()`
* `displayGraph()`

Edges are undirected and only added if connection strength > 0.

#### `Edge`

* Fields:

  * `UniversityStudent student`
  * `int weight`

---

### Algorithms

#### Roommate Matching

**Class:** `GaleShapley`

* Implements the Gale–Shapley stable matching algorithm
* Uses preference lists from input data
* Students without preferences remain unmatched

---

#### Pod Formation

**Class:** `PodFormation`

* Uses Prim’s algorithm to construct a Minimum Spanning Tree for each connected component
* MSTs are partitioned into pods of size ≤ `podSize`
* Connection strength is used directly as the edge weight

---

#### Referral Path Finding

**Class:** `ReferralPathFinder`

* Uses Dijkstra’s algorithm to find the strongest referral path
* Edge weights are inverted during traversal (e.g., `10 - weight`)
* Terminates when a student with the target internship company is reached

---

## Multithreading

### Concurrent Interactions

#### `FriendRequestThread`

* Simulates sending and accepting friend requests

#### `ChatThread`

* Simulates messaging between students

Concurrency Details:

* Threads implement `Runnable`
* `ExecutorService` is used for thread management
* Shared resources are protected using synchronization or concurrent collections

---

## Utilities

#### `DataParser`

* Parses student data from input files
* Handles missing or malformed fields gracefully

#### `Main`

* Program entry point
* Orchestrates parsing, graph construction, algorithm execution, and thread simulation

---

## UML Diagram

The system structure and class relationships follow the provided UML diagram:

* Inheritance: `UniversityStudent` → `Student`
* Aggregation: `StudentGraph` → `Edge`
* Associations: algorithms operate over `StudentGraph`

---

## Assumptions and Constraints

* Student names are unique
* No edges are created for zero-strength connections
* Disconnected graph components are handled independently
* Algorithms must terminate gracefully when no valid solution exists

---

## Technologies Used

* Java
* Java Collections Framework
* Java Concurrency Utilities

---

## Testing

* Verified using provided `input_sample.txt` and `output_sample.txt`
* Additional edge cases tested:

  * Isolated nodes
  * Disconnected components
  * Concurrent friend requests and chat threads

---

## Notes

This implementation adheres strictly to the provided UML diagram and lab specifications, focusing on correctness, modularity, and algorithmic clarity.
