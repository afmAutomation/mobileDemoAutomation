# Mobile App Automation

A mobile automation framework built using Java, Appium, Cucumber, TestNG, and Maven for automating mobile application testing.

## Tech Stack

- Java 21
- Maven
- Appium Java Client 8.6.0
- Selenium
- Cucumber
- TestNG
- Log4j2

## Project Structure

```text
MobileApp_Automation/
│
├── src/
│   ├── apps/                    # Local app files - ignored by Git
│   │
│   ├── main/
│   │   ├── java/
│   │   │   ├── pageobjects/     # Page Object classes
│   │   │   ├── stepdefinitions/ # Cucumber step definitions
│   │   │   └── utils/           # Utility/helper classes
│   │   │
│   │   └── resources/            # Main resources
│   │
│   └── test/
│       ├── java/
│       │   └── runner/           # Test runners
│       │
│       └── resources/
│           └── features/         # Cucumber feature files
│
├── pom.xml                       # Maven configuration
├── .gitignore                    # Git ignore rules
└── README.md                     # Project documentation
```

## Prerequisites

- Java 21
- Maven
- Node.js
- Appium Server
- Android SDK
- Android device or emulator

## Reports

After execution, reports are generated in the `target/` directory.