       # Online Voting System using Java Collection Framework

## Project Description

Online Voting System is a console-based e-voting application developed using Core Java and the Java Collection Framework.

The system allows voters to register, log in, and cast one vote. It validates voter and candidate IDs, prevents duplicate voting, counts votes instantly, and declares the winner.

## Objectives

- Register voters and candidates with unique IDs.
- Allow each voter to cast only one vote.
- Validate voter and candidate IDs.
- Count votes in real time.
- Maintain a vote audit log.
- Display candidate rankings and the winner.
- Demonstrate the use of Java Collection Framework.

## Technologies Used

- **Programming Language:** Java
- **JDK:** 17
- **Collections Used:**
  - HashMap
  - HashSet
  - ArrayList
  - TreeMap
  - Collections
  - Comparator
- **Other APIs:**
  - `java.time.LocalDateTime`
  - `java.util.Scanner`

The project uses in-memory collections and does not require a database. 1

## Project Structure

```text
online-voting-system/
│
├── src/
│   ├── Voter.java
│   ├── Candidate.java
│   ├── Vote.java
│   ├── VotingSystem.java
│   └── Main.java
│
├── docs/
│   └── screenshots/
│
├── README.md
└── .gitignore         
