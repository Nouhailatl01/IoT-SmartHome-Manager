# 🏠 IoT Smart Home Manager

A Java desktop application for monitoring and controlling smart home IoT devices, built with a clean **MVC architecture**, a **Swing GUI dashboard**, and full data persistence via **JSON** and **Excel**.

> Academic mini-project — Object-Oriented Programming · ENSA Oujda · GSEIR4

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Architecture](#architecture)
- [Device Hierarchy](#device-hierarchy)
- [Project Structure](#project-structure)
- [Exception Handling](#exception-handling)
- [Data Persistence](#data-persistence)
- [Getting Started](#getting-started)
- [Build with Ant](#build-with-ant)
- [GUI Screenshots](#gui-screenshots)
- [Technologies](#technologies)

---

## Overview

**IoT Smart Home Manager** is a Java Swing desktop application that simulates a smart home control panel. It allows users to connect, monitor, and manage a variety of IoT devices (sensors, actuators, cameras) through an intuitive dashboard interface. The application enforces proper OOP design with abstract classes, inheritance, and custom exception handling.

---

## Features

| Feature | Description |
|---|---|
| 📡 **Device Management** | Add, connect, disconnect, and remove IoT devices |
| 📊 **Live Measurements** | Record and display sensor readings with timestamps |
| 📜 **Measurement History** | Persistent log of all sensor data |
| 📁 **Import / Export** | Load and save device configurations via JSON or Excel |
| 🔔 **System Logs** | Real-time activity log panel in the dashboard |
| ⚠️ **Custom Exceptions** | Robust error handling with domain-specific exceptions |
| 🖥️ **Swing Dashboard** | Table-based GUI to visualize all connected devices |

---

## Architecture

The application follows a strict **Model-View-Controller (MVC)** pattern:

```
iot/
├── model/       → Business logic & device classes
├── view/        → Swing GUI (DashboardIoT)
├── controller/  → IoTController (orchestrates logic)
├── data/        → JSONReader & ExcelReader for I/O
└── main/        → Main.java (entry point)
```

**Key design principles:**
- Abstract base class `AppareilConnecte` for all devices
- Polymorphism via the `mesurer()` abstract method
- Centralized device management through `GestionIoT`
- Clear separation between UI and business logic

---

## Device Hierarchy

```
AppareilConnecte (abstract)
│
├── Sensors
│   ├── CapteurTemperature
│   ├── CapteurHumidite
│   ├── CapteurQualiteAir
│   └── CapteurDebitEau
│
├── Actuators
│   ├── ActionneurLumiere
│   ├── ActionneurVentilation
│   └── ActionneurVolet
│
└── Cameras
    └── CameraIP
```

---

## Project Structure

```
TP5.swing/
│
├── src/
│   └── iot/
│       ├── main/
│       │   └── Main.java
│       ├── model/
│       │   ├── AppareilConnecte.java         ← abstract base class
│       │   ├── CapteurTemperature.java
│       │   ├── CapteurHumidite.java
│       │   ├── CapteurQualiteAir.java
│       │   ├── CapteurDebitEau.java
│       │   ├── ActionneurLumiere.java
│       │   ├── ActionneurVentilation.java
│       │   ├── ActionneurVolet.java
│       │   ├── CameraIP.java
│       │   ├── GestionIoT.java               ← central model manager
│       │   ├── AppareilException.java         ← parent exception
│       │   ├── AppareilDejaConnecteException.java
│       │   ├── AppareilNonConnecteException.java
│       │   ├── AppareilIntrouvableException.java
│       │   ├── ConnexionException.java
│       │   ├── MesureException.java
│       │   └── ImportExportException.java
│       ├── view/
│       │   └── DashboardIoT.java
│       ├── controller/
│       │   └── IoTController.java
│       └── data/
│           ├── JSONReader.java
│           └── ExcelReader.java
│
├── data/
│   ├── appareils.json                         ← device configuration
│   └── historique.txt                         ← measurement history
│
└── build.xml                                  ← Ant build file
```

---

## Exception Handling

All device operations throw domain-specific exceptions for clean error propagation:

| Exception | Trigger |
|---|---|
| `AppareilException` | Parent exception for all IoT errors |
| `AppareilDejaConnecteException` | Connecting an already-connected device |
| `AppareilNonConnecteException` | Performing an operation on a disconnected device |
| `AppareilIntrouvableException` | Searching for a non-existent device |
| `ConnexionException` | Connection/disconnection failures |
| `MesureException` | Errors during sensor measurement |
| `ImportExportException` | Failures during JSON/Excel import or export |

---

## Data Persistence

### JSON Configuration (`appareils.json`)
Devices are serialized to JSON for persistent storage:

```json
{
  "type": "CapteurTemperature",
  "nom": "Capteur Salon",
  "connecte": true
}
```

### Measurement History (`historique.txt`)
All sensor readings are logged with timestamps for audit and analysis.

### Excel Import/Export
Device lists can be imported from or exported to `.xlsx` files via `ExcelReader.java`.

---

## Getting Started

### Prerequisites

- **Java Development Kit (JDK)** 11 or higher
  - Check your Java version: `java -version`
  - Download from [oracle.com](https://www.oracle.com/java/technologies/downloads/) or use OpenJDK
- **Apache Ant** (for building)
  - Download from [ant.apache.org](https://ant.apache.org/bindownload.cgi)
  - Check installation: `ant -version`
- **Git** (optional, for cloning)

### Installation & Setup

1. **Clone or download the project:**
   ```bash
   git clone <repository-url>
   cd rapport_java/TP5.swing
   ```

2. **Verify project structure:**
   ```bash
   ls src/iot/
   ls build.xml
   ```

3. **Check the configuration file:**
   - Review `config.properties` for app settings
   - Check `assets/appareils.json` for pre-loaded devices

### Running the Application

#### Option 1: Using Ant (Recommended)
```bash
cd TP5.swing
ant clean
ant compile
ant run
```

#### Option 2: Manual Compilation & Execution
```bash
cd TP5.swing

# Compile all Java files
javac -d build/classes -sourcepath src src/iot/main/Main.java

# Copy assets to build
cp assets/*.json build/classes/assets/

# Run the application
java -cp build/classes iot.main.Main
```

#### Option 3: Using the Batch File (Windows)
```bash
cd TP5.swing
run.bat
```

---

## Build with Ant

### Available Ant Targets

```bash
# Compile all source files
ant compile

# Run the application
ant run

# Package as executable JAR
ant jar

# Clean build artifacts
ant clean

# Full rebuild (clean + compile)
ant rebuild
```

### Build Configuration

View `nbproject/project.properties` for:
- Source directory: `src/`
- Build directory: `build/classes/`
- Output JAR: `TP5-IoT.jar`

---

## GUI Screenshots

The application provides a comprehensive Swing-based dashboard with multiple views:

### 1. Main Dashboard Overview
![Complete Dashboard](screenshots/01_dashboard_complet.png)
The main interface showing all connected IoT devices in a tabular format with control options.

### 2. Dashboard with Tabs
![Dashboard Tabs](screenshots/02_dashboard_onglet.png)
Organized interface with multiple tabs for different device categories and functions.

### 3. Devices Table
![Devices Table](screenshots/03_appareils_table.png)
Detailed table view of all connected devices with real-time status and measurement data.

### 4. Actions Panel
![Actions Panel](screenshots/04_actions_panel.png)
Control panel for device operations: connect, disconnect, measure, configure devices.

### 5. Measurement History
![Measurement History](screenshots/05_historique_mesures.png)
Historical view of all sensor measurements with timestamps for analysis and auditing.

### 6. System Logs
![System Logs](screenshots/06_logs_systeme.png)
Real-time system activity log showing all application events and errors.

---

## Technologies

| Technology | Role | Version |
|---|---|---|
| **Java** | Core language | JDK 11+ |
| **Swing** | Desktop GUI framework | Built-in |
| **JSON** | Device configuration persistence | Apache Gson / org.json |
| **Excel** | Spreadsheet import/export | Apache POI |
| **Apache Ant** | Build automation | 1.10+ |
| **NetBeans** | IDE (optional) | Latest |

---

## Usage Example

```java
// Initialize the IoT manager
GestionIoT iot = new GestionIoT();

// Add a temperature sensor
CapteurTemperature sensor = new CapteurTemperature("Salon", "192.168.1.10");
iot.ajouterAppareil(sensor);

// Connect the device
sensor.connecter();

// Record a measurement
double temperature = sensor.mesurer();
System.out.println("Current temperature: " + temperature + "°C");

// Disconnect when done
sensor.deconnecter();
```

---

## Project Files

- [GUIDE_CODE_DEMONSTRATION.md](GUIDE_CODE_DEMONSTRATION.md) — Code walkthrough and examples
- [RAPPORT_IoT_FINAL.md](RAPPORT_IoT_FINAL.md) — Complete project report
- [INDEX.md](INDEX.md) — Project index
- [INVENTAIRE_FICHIERS.md](INVENTAIRE_FICHIERS.md) — File inventory

---

## Author

**Nouhaila** — Engineering Student, GSEIR · ENSA Oujda · Université Mohammed Premier

## License

Academic project — ENSA Oujda

---

*Built as part of the Object-Oriented Programming coursework — GSEIR4*
*Last updated: March 2026*
