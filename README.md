# RESCUEDESK – Emergency Response Dispatch Simulator

RESCUEDESK is a Java-based emergency response dispatch simulation system designed to manage emergency incidents and coordinate response units through a graphical user interface.

## Overview

The application simulates how emergency services can receive incidents, prioritize responses, assign suitable emergency units, and maintain incident records.

## Features

- Emergency incident management
- Incident severity and status tracking
- Emergency unit assignment
- Ambulance, fire engine, and police unit models
- Priority-based incident handling
- Graphical user interface using Java Swing
- CSV-based incident data storage
- Emergency response report generation

## Object-Oriented Programming Concepts

The project demonstrates:

- Encapsulation
- Inheritance
- Polymorphism
- Abstraction
- Interfaces
- Modular code organization

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Core programming language |
| Java Swing | Graphical user interface |
| CSV | Incident data storage |
| Eclipse IDE | Development environment |

## Project Structure

```text
RESCUEDESK/
├── data/
│   └── incidents.csv
├── src/
│   ├── module-info.java
│   └── rescuedesk/
│       ├── Main.java
│       ├── ReportTest.java
│       ├── interfaces/
│       ├── models/
│       ├── services/
│       ├── ui/
│       └── utils/
├── .classpath
├── .project
├── .gitignore
└── README.md
```

## How to Run

1. Install Java 25 JDK.
2. Clone this repository.
3. Open Eclipse IDE.
4. Select **File → Import → Existing Projects into Workspace**.
5. Select the cloned RESCUEDESK folder.
6. Locate `rescuedesk.Main.java`.
7. Run the application as a Java application.

## Team Project

Developed as an academic Java Object-Oriented Programming project.

## Future Improvements

- Enhanced emergency analytics dashboard
- Improved incident reporting
- More realistic dispatch optimization
- Database integration
- Additional emergency response features

---

**RESCUEDESK – Simulating smarter emergency response management.**
