# Cricket Team Management System

A comprehensive Java console-based application to model and manage a Cricket Team, its players, coaches, support staff, franchises, and match statistics.

## Overview

This project is an Object-Oriented Programming (OOP) implementation of a Cricket Team Management System. It models various entities involved in managing a cricket team, calculating their performance metrics, simulating player statistics, and tracking matches.

## Core Features

- **Entity Modeling**: Comprehensive models for `Player`, `Coach`, `SupportStaff`, `Franchise`, and `Match`.
- **Performance Evaluation**: Implements an `Evaluatable` interface to automatically grade Players and Coaches based on their domain-specific statistics (e.g., Batting Average, Strike Rate, Trophies Won, Years of Experience).
- **Match Tracking**: Abstract match tracking extended specifically for T20 formats.
- **Interfaces and Abstraction**: Leverages Java's interfaces (`Displayable`, `Evaluatable`) and abstract classes (`Person`, `Match`) to structure the system logically and enforce contracts.
- **Detailed Statistics**: Comprehensive `PlayerStats` tracking including runs, balls faced, fifties, centuries, wickets, overs bowled, catches, economy, strike rate, and average.

## Project Structure

- `Displayable` (Interface): Enforces a `display()` method on all renderable team entities.
- `Evaluatable` (Interface): Enforces `performanceRating()` and `performanceGrade()` calculation on performance-measured entities.
- `Person` (Abstract Class): Base class for humans in the system, maintaining state like name, age, nationality, and role.
- `Player` (Class): Extends `Person`. Encompasses batting and bowling functionality and stats tracking.
- `PlayerStats` (Class): Dedicated class separating concerns for statistical tracking of a player.
- `Coach` & `SupportStaff` (Classes): Extending `Person` to add coach/staff-specific tracking.
- `Franchise` (Class): Represents the team franchise, location, and ownership.
- `Match` & `T20Match` (Classes): Models game tracking and results specific to different cricket event formats.
- `CricketTeamManagementSystem` (Main Class): The entry point illustrating the instantiation and functionality of the entities.

## Getting Started

### Prerequisites

- Java Development Kit (JDK) 8 or higher.

### Compilation

Navigate to the directory containing the file and compile it via the command line:

```bash
javac hmmm.java
```

### Execution

Run the compiled main class:

```bash
java CricketTeamManagementSystem
```

## Example Output

Running the system produces an output similar to the following, detailing the entities and their performance evaluating based on the data provided:

```text
  ────────────────────────────────────────────────────────
  Name           : Virat Kohli
  Age            : 37
  Country        : India
  Jersey         : #18
  Role           : Batsman
  Captain        : No
  Contract       : 300.0 Lakhs
  --- Statistics ---
  Matches        : 1
  Runs           : 85
  Bat Avg        : 85.00
  Strike Rate    : 340.00
  50s / 100s     : 1 / 0
  Wickets        : 0
  Economy        : 0.00
  Catches        : 0
  Perf. Rating   : 70.0  [A (Excellent)]
  ────────────────────────────────────────────────────────
  ────────────────────────────────────────────────────────
  Name        : Rahul Dravid
  Age         : 50
  Nationality : India
  Role        : Coach
  Expertise      : Head Coach
  Experience     : 20 years
  Salary         : 200.0 Lakhs/yr
  Trophies       : 1
  Coach Rating   : 70.0  [Elite]
  ────────────────────────────────────────────────────────
  Franchise  : Royal Challengers (Bangaluru)
  Owner      : Ananya Birla
  Founded    : 2008
Total Persons created: 2
Total Players created: 1
```

## Concepts Demonstrated

- Inheritance and Class Hierarchies
- Interfaces and Abstract Classes
- Encapsulation
- Method Overloading and Overriding
- String Formatting (`String.format`, `printf`)

## License

This project is open-source and available under the terms of the MIT License.
