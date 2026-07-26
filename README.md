# Contact Book

A console-based Contact/Address Book manager written in pure Java. Add, search,
update, and delete contacts through a simple text menu, with all data
automatically saved to a local CSV file so it persists between runs.

## Description

Contact Book is a lightweight command-line application for managing personal
or professional contacts directly from the terminal. It's built with plain
Java (no external runtime dependencies) and follows a simple layered
architecture — a UI layer, a business-logic layer, and a persistence layer —
to keep the codebase easy to read, test, and extend.

## Topics

`java` `console-application` `cli` `crud` `file-io` `csv` `junit5` `maven`
`object-oriented-programming` `beginner-project` `address-book` `data-persistence`

## Features

- **Add** new contacts (name, phone, email, address)
- **View** all contacts, sorted alphabetically by name
- **Search** by name, phone number, or email (case-insensitive, partial match)
- **Update** an existing contact's details
- **Delete** a contact, with a confirmation prompt
- **Persistent storage** — contacts are saved to `contacts.csv` and reloaded
  automatically the next time the app starts
- Duplicate detection (same name + phone won't be added twice)
- Unit tests covering the core business logic

## Project Structure

```
contact-book-java/
├── src/
│   ├── main/java/com/contactbook/
│   │   ├── Main.java                # Console UI / menu loop
│   │   ├── Contact.java             # Contact model + CSV (de)serialization
│   │   ├── ContactManager.java      # Business logic (add/search/update/delete)
│   │   └── ContactRepository.java   # File-based persistence
│   └── test/java/com/contactbook/
│       └── ContactManagerTest.java  # JUnit 5 tests
├── pom.xml
├── README.md
├── CONTRIBUTING.md
└── CODE_OF_CONDUCT.md
```

## Requirements

- Java 17 or later (JDK)
- Maven 3.6+ (optional, only needed to run the test suite or build a jar)

## Getting Started

### Option 1 — Run with plain `javac` / `java` (no Maven needed)

```bash
git clone https://github.com/<your-username>/contact-book-java.git
cd contact-book-java

# Compile
javac -d out $(find src/main/java -name "*.java")

# Run
java -cp out com.contactbook.Main
```

### Option 2 — Build and run with Maven

```bash
git clone https://github.com/<your-username>/contact-book-java.git
cd contact-book-java

# Run the test suite
mvn test

# Package into a runnable jar
mvn package
java -jar target/contact-book.jar
```

## Usage

On launch, you'll see a menu:

```
=====================================
        CONTACT BOOK  (v1.0)
=====================================

-------------------------------------
1. Add Contact
2. View All Contacts
3. Search Contact
4. Update Contact
5. Delete Contact
6. Exit
Choose an option:
```

Type the number of the action you want and follow the prompts. All changes
are saved immediately to `contacts.csv` in the directory you ran the app
from, so you can close and reopen the app without losing data.

## Sample Session

```
Choose an option: 1
Name: Ada Lovelace
Phone: 555-0100
Email: ada@example.com
Address: London, UK
Contact added successfully.

Choose an option: 2

Total contacts: 1
=====================================
Name    : Ada Lovelace
Phone   : 555-0100
Email   : ada@example.com
Address : London, UK
-------------------------------------
```

## Running Tests

```bash
mvn test
```

The test suite (`ContactManagerTest`) covers adding, searching, updating,
deleting, duplicate prevention, sorting, and persistence across manager
instances, using a temporary file so it never touches your real data.

## Roadmap / Ideas for Contributors

- Import/export contacts as `.vcf` (vCard)
- Group contacts into categories (family, work, etc.)
- Add input validation for phone numbers and emails
- Add a simple password-protected lock on startup

See [CONTRIBUTING.md](CONTRIBUTING.md) if you'd like to help with any of these.