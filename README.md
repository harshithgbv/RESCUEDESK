# 🚨 RESCUEDESK – Emergency Response Dispatch Simulator

A Java-based desktop application that simulates an emergency response and dispatch management system. RESCUEDESK helps manage emergency incidents, prioritize requests, assign appropriate emergency units, and track incident resolution through an interactive dashboard.

## 📌 Project Overview

RESCUEDESK is designed to demonstrate how object-oriented programming and data structures can be applied to a real-world emergency response scenario.

The application allows users to register incidents, automatically dispatch available emergency units based on incident type and severity, monitor unit availability, and resolve incidents.

## ✨ Key Features

- **Incident Registration:** Register emergency incidents with descriptions, categories, and severity levels.
- **Priority-Based Dispatch:** Prioritize incidents using a priority queue.
- **Automatic Unit Assignment:** Assign suitable available emergency units based on incident category.
- **Emergency Fleet Management:** Manage ambulances, fire engines, and police units.
- **Incident Resolution:** Resolve dispatched incidents and release assigned units.
- **Interactive Dashboard:** Monitor incidents, statistics, emergency units, and activity logs.
- **Data Persistence:** Store and retrieve incident records using CSV files.
- **Report Generation:** Generate incident summaries and status statistics.

## 🖥️ Application Screenshots

> Add actual screenshots of your running application in the `screenshots` folder.

| Dashboard | Incident Management |
|---|---|
| ![Dashboard](screenshots/dashboard.png) | ![Incident Management](screenshots/incidents.png) |

| Emergency Fleet | Dispatch and Resolution |
|---|---|
| ![Emergency Fleet](screenshots/fleet.png) | ![Dispatch](screenshots/dispatch.png) |

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 25 | Core application development |
| Java Swing | Graphical user interface |
| Java Collections Framework | Incident and emergency unit management |
| PriorityQueue | Severity-based incident prioritization |
| File Handling | CSV-based data persistence |
| Eclipse IDE | Development environment |

## 🧠 Object-Oriented Programming Concepts

RESCUEDESK demonstrates several important OOP concepts:

- **Encapsulation:** Data and operations are organized within classes.
- **Inheritance:** Specialized emergency units extend the common emergency unit model.
- **Polymorphism:** Different emergency units implement their response behavior.
- **Abstraction:** Common dispatch behavior is represented through an interface.
- **Modularity:** The application is separated into models, services, interfaces, utilities, and UI components.

## 🏗️ Project Structure

```text
RESCUEDESK/
│
├── data/
│   └── incidents.csv
│
├── src/
│   ├── module-info.java
│   └── rescuedesk/
│       ├── Main.java
│       ├── ReportTest.java
│       │
│       ├── interfaces/
│       │   └── Dispatchable.java
│       │
│       ├── models/
│       │   ├── Incident.java
│       │   ├── EmergencyUnit.java
│       │   ├── Ambulance.java
│       │   ├── FireEngine.java
│       │   └── PoliceUnit.java
│       │
│       ├── services/
│       │   ├── IncidentManager.java
│       │   ├── DispatchManager.java
│       │   └── ReportGenerator.java
│       │
│       ├── ui/
│       │   └── Dashboard.java
│       │
│       └── utils/
│           └── FileManager.java
│
├── .gitignore
├── .project
├── .classpath
└── README.md
```

## ⚙️ Installation and Execution

### Prerequisites

- Java Development Kit (JDK) 25
- Windows, Linux, or macOS
- Terminal or command prompt

### 1. Clone the Repository

```bash
git clone https://github.com/harshithgbv/RESCUEDESK.git
```

### 2. Navigate to the Project

```bash
cd RESCUEDESK
```

### 3. Compile the Source Code

**PowerShell:**

```powershell
javac -d bin (Get-ChildItem .\src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
```

### 4. Run the Application

```powershell
java --module-path bin -m RESCUEDESK/rescuedesk.Main
```

The RESCUEDESK dashboard should open.

> Run the application from the project root directory so that the CSV data file at `data/incidents.csv` can be accessed.

## 🚑 Emergency Unit Categories

| Unit | Identifier | Responsibility |
|---|---|---|
| Ambulance | AMB-101 | Medical emergencies |
| Fire Engine | FIR-201 | Fire emergencies |
| Police Unit | POL-301 | Security emergencies |

## 📊 Incident Severity Levels

| Severity | Priority |
|---|---|
| CRITICAL | Highest |
| HIGH | High |
| MEDIUM | Moderate |
| LOW | Lowest |

## 💾 Data Management

Incident records are stored in:

```text
data/incidents.csv
```

The application loads saved incident records when launched and updates the CSV file when incidents are registered, dispatched, or resolved.

## 🎯 Project Objectives

- Apply object-oriented programming concepts in Java.
- Implement priority-based emergency incident management.
- Demonstrate inheritance, interfaces, and polymorphism.
- Build an interactive desktop application using Java Swing.
- Understand file handling and persistent data storage.
- Simulate emergency unit allocation and resource management.

## 🔮 Future Enhancements

- Real-time geographical incident tracking.
- Map-based emergency unit visualization.
- Database integration.
- Improved dispatch optimization.
- User authentication and role-based access.
- Network-based multi-user support.
- Real-time notifications.

## 👨‍💻 Project Information

**Project:** RESCUEDESK – Emergency Response Dispatch Simulator

**Category:** Java Application / Object-Oriented Programming

**Development Environment:** Eclipse IDE

**Project Type:** Academic Team Project

**Contributors:** B V Harshith Gowda Bhanu Prakash C Bharath Kumar S

---

*RESCUEDESK is an educational simulation project developed to demonstrate emergency incident management, object-oriented programming, and priority-based resource allocation.*