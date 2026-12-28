# LMS Project — Maintenance Guide

## Project Overview

The Library Management System (LMS) manages books,
library items, borrowing periods and book availability.

## Software Requirements

- Java JDK 17 or later
- Apache Maven
- VS Code or IntelliJ IDEA

## Build

Run the following command from the project root.

    mvn clean install

## Test

Execute the JUnit test suite using the following command.

    mvn test

## Run

Run the LibraryItemFactory demonstration.

    java -cp target/classes LibraryItemFactory

## Generate API Documentation

    mvn javadoc:javadoc

Open the generated documentation in a browser.

    target/reports/apidocs/index.html

## Notes for Contributors

- All checked exceptions must extend Exception
  and carry a clear message.
- New LibraryItem subtypes must be registered
  in LibraryItemFactory.
- Maintain accurate Javadoc comments.
- Update documentation whenever code changes.
- Run all unit tests before submitting changes.
- Run mvn checkstyle:check before opening a pull request.