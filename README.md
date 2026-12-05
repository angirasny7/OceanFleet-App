# OceanFleet App

## Project Overview

OceanFleet App is a Java-based console application developed for a marine research organization to manage cargo vessel performance records.

The application allows users to store vessel information, search for a vessel using its unique ID, and identify vessels with the highest average speed.

## Objectives

- Create and manage vessel performance records.
- Store vessel objects using the Java List collection.
- Retrieve vessel details using a unique vessel ID.
- Identify all vessels having the maximum average speed.
- Apply object-oriented programming principles.
- Organize development using Git branches and incremental use cases.

## Repository Structure

The repository follows a feature-based Git workflow.

| Branch | Purpose |
|---|---|
| `main` | Project documentation and Git configuration |
| `develop` | Integrated application development |
| `feature/uc1-create-vessel-model` | Create the Vessel model |
| `feature/uc2-store-vessel-records-using-list` | Store vessel records using List |
| `feature/uc3-retrieve-vessel-by-id` | Retrieve a vessel by ID |
| `feature/uc4-identify-high-performance-vessels` | Identify high-performance vessels |
| `feature/uc5-console-user-interface` | Implement the console interface |
| `feature/uc6-refactor-using-oops` | Refactor the application using OOP principles |

Each feature was developed independently and subsequently merged into the `develop` branch.

## Use Cases Implemented

### UC1 – Create Vessel Model
- Created the `Vessel` class.
- Added vessel ID, vessel name, average speed, and vessel type.
- Implemented a no-argument constructor and a parameterized constructor.
- Added getter and setter methods.

### UC2 – Store Vessel Records Using List
- Created the `VesselUtil` class.
- Used `List<Vessel>` to maintain vessel records.
- Implemented `addVesselPerformance()` to add vessel objects to the list.

### UC3 – Retrieve Vessel by ID
- Implemented `getVesselById()`.
- Searches for a vessel using its unique ID.
- Returns the matching vessel or `null` if no match exists.

### UC4 – Identify High-Performance Vessels
- Implemented `getHighPerformanceVessels()`.
- Finds the maximum average speed.
- Returns every vessel having that maximum speed, including ties.

### UC5 – Console User Interface
- Implemented the `UserInterface` class.
- Accepts vessel information through console input.
- Searches for a vessel using its ID.
- Displays the highest-performing vessels.

### UC6 – Refactor Using OOP Principles
- Refactored the console interface into smaller reusable methods.
- Separated vessel input, search, and display operations.
- Improved code organization and readability.

## Project Structure

```text
OceanFleet-App/
│
├── README.md
├── .gitignore
│
└── OceanFleet_App/
    └── src/
        └── main/
            └── java/
                ├── Vessel.java
                ├── VesselUtil.java
                └── UserInterface.java
```

## Technologies Used

- Java
- Oracle OpenJDK 25
- IntelliJ IDEA
- Git
- GitHub

## Concepts Applied

- Object-Oriented Programming
- Classes and Objects
- Encapsulation
- Constructors
- Getters and Setters
- Java Collections Framework
- List and ArrayList
- Iteration and Conditional Statements
- Methods and Code Reusability
- Git Branching and Merging

## Sample Input and Output

### Test Case 1 – Vessel Found

**Input**

```text
3
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:22.3:Cruise
V001
```

**Output**

```text
V001 | Sea King | Cargo | 25.5 knots
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
```

### Test Case 2 – Vessel Not Found and Multiple High-Performance Vessels

**Input**

```text
3
V001:Sea King:25.5:Cargo
V002:Ocean Star:18.0:Tanker
V003:Wave Rider:25.5:Cruise
V004
```

**Output**

```text
Vessel Id V004 not found
High performance vessels are
V001 | Sea King | Cargo | 25.5 knots
V003 | Wave Rider | Cruise | 25.5 knots
```

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/angirasny7/OceanFleet-App.git
```

2. Navigate to the project directory:

```bash
cd OceanFleet-App
```

3. Switch to the integrated development branch:

```bash
git checkout develop
```

4. Compile the Java source files from the repository root:

```bash
javac -d out .\OceanFleet_App\src\main\java\*.java
```

5. Run the application:

```bash
java -cp out UserInterface
```

6. Enter the number of vessels, vessel details in the required colon-separated format, and the vessel ID to search.

## Learning Outcomes

- Gained practical experience in developing a Java application using OOP concepts.
- Learned to store and retrieve objects using Java collections.
- Practiced searching and comparing object attributes.
- Improved code organization through method-based refactoring.
- Gained hands-on experience with Git branching, commits, pushes, and merges.
- Learned to develop an application incrementally through separate use cases.