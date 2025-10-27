# Cucumber Framework

A Cucumber BDD test automation framework for e-commerce applications using Selenium WebDriver and Java.

## Overview

This project provides a basic framework structure for behavior-driven testing with example scenarios for login and home page functionality. Most features are demonstration examples and not fully implemented.

## Tech Stack

- Java 25
- Cucumber 7.29.0
- Selenium WebDriver 4.37.0
- JUnit Platform 5.11.3
- Maven

## Project Structure

```
src/test/java/
├── config/          # WebDriver factory configuration
├── pages/           # Page Object Model classes
├── steps/           # Cucumber step definitions
├── runners/         # Test runners
└── utils/           # Helper utilities (Driver, Config, Screenshot, Wait)

src/test/resources/
├── features/        # Cucumber feature files
└── config.properties
```

## Setup

1. Install Java 25
2. Install Maven
3. Clone the repository
4. Run `mvn clean install`

## Running Tests

Execute tests using Maven:

```bash
mvn test
```

Run specific test runner:

```bash
mvn test -Dtest=TestRunner
```

## Configuration

Configure test settings in `src/test/resources/config.properties`

## Features

Current example scenarios:
- Login with valid/invalid credentials
- Login validation with scenario outlines
- Home page navigation (basic structure)

## Notes

This is a template framework with example scenarios. Most business logic and test implementations are incomplete and serve as structural examples.