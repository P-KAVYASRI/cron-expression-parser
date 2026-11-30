# Cron Expression Parser

A Java-based Cron Expression Parser that validates and expands standard five-field cron expressions along with their associated commands.

## Features

- Parses five-field cron expressions followed by a command.
- Supports wildcard (`*`) expressions.
- Supports range expressions (`1-5`).
- Supports step expressions (`*/15`).
- Supports comma-separated values (`1,5,10`).
- Supports commands containing spaces.
- Validates cron field boundaries.
- Detects invalid cron expressions.
- Displays expanded cron fields in a structured format.
- Includes automated JUnit 5 test cases.

## Technologies Used

- Java 17
- Apache Maven
- JUnit 5
- VS Code

## Project Structure

```text
cron-expression-parser/
├── src/
│   ├── main/java/com/cronparser/
│   │   ├── Main.java
│   │   ├── CronParser.java
│   │   ├── CronResult.java
│   │   ├── FieldParser.java
│   │   ├── Validator.java
│   │   └── OutputFormatter.java
│   └── test/java/com/cronparser/
│       ├── FieldParserTest.java
│       ├── CronParserTest.java
│       └── ValidatorTest.java
├── pom.xml
├── README.md
└── .gitignore
```

## Cron Expression Format

A cron expression consists of five time fields followed by a command.

| Field | Allowed Values |
|---|---|
| Minute | 0-59 |
| Hour | 0-23 |
| Day of Month | 1-31 |
| Month | 1-12 |
| Day of Week | 0-7 |
| Command | Any non-empty command |

## Supported Expressions

| Expression | Meaning |
|---|---|
| `*` | Every possible value |
| `*/15` | Every 15 units |
| `1-5` | Range from 1 to 5 |
| `1,5,10` | Specific values |
| `1-10/2` | Every second value within the range |

## Installation and Execution

### Prerequisites

- Java JDK 17 or later
- Apache Maven

### Clone the repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd cron-expression-parser
```

### Build the project

```bash
mvn clean package
```

### Run the application

```bash
java -jar target/cron-expression-parser-1.0.0.jar
```

Enter the cron expression when prompted.

### Run automated tests

```bash
mvn clean test
```

## Example

### Input

```text
*/15 0 1,15 * 1-5 /usr/bin/find /home
```

### Output

```text
minute        0 15 30 45
hour          0
day of month  1 15
month         1 2 3 4 5 6 7 8 9 10 11 12
day of week   1 2 3 4 5
command       /usr/bin/find /home
```

## Testing

The project includes **30 automated JUnit 5 test cases** covering:

- Cron expression parsing
- Wildcard expansion
- Range expansion
- Step expressions
- Comma-separated values
- Field boundary validation
- Invalid expressions
- Command extraction and preservation

## Author

Cron Expression Parser Project
