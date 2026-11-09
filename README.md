# Finite State Machine — Paint File Parser

**Course:** CSC207 – Software Design  
**Institution:** University of Toronto  
**Project Type:** Java Software Engineering Assignment  
**Technologies:** Java, JavaFX, Maven, JUnit, Regular Expressions

## Project Overview

This project extends a JavaFX drawing application with file persistence and parsing capabilities. It uses a finite-state machine and regular expressions to interpret structured drawing files, reconstruct graphical objects, and validate file formatting.

The project also applies object-oriented design principles to separate application logic, drawing operations, and file handling.

## Key Features

- **Finite-State File Parser:** Processes structured drawing files using state transitions to recognize different graphical objects and their attributes.
- **Regular Expression Validation:** Identifies and extracts shape properties, including coordinates, colours, dimensions, and fill settings.
- **Save and Load:** Supports saving drawings to files and reconstructing drawings from previously saved files.
- **Error Handling:** Detects invalid file structures and provides parsing error information.
- **Polyline Drawing:** Supports interactive creation of connected line segments with visual feedback.
- **Graphical Interface:** Uses JavaFX to provide an interactive drawing environment.

## Technical Implementation

### Finite-State Machine

The `PaintFileParser` class implements a state-based parsing process using a `switch` statement and regular expression matching.

The parser transitions between states corresponding to the expected components of the drawing file, including shape declarations, attributes, and closing markers.

This approach enables structured validation of the input and reconstruction of drawing commands.

### Object-Oriented Architecture

The application separates responsibilities across several components:

- **Model:** Represents drawing commands, shapes, and application state.
- **View:** Handles graphical rendering using JavaFX.
- **Controller:** Manages user interactions and drawing tools.
- **Persistence:** Handles serialization and parsing of drawing files.

The project incorporates the Visitor and Strategy design patterns to support separation of concerns and modular drawing functionality.

## My Contributions

My documented contributions include:

- Implementing interactive polyline drawing with live previews.
- Developing functionality for saving drawings to structured files.
- Implementing file loading and parsing using regular expressions and finite-state logic.
- Refactoring drawing architecture using the Visitor design pattern to separate rendering from model logic.
- Participating in sprint-based development and debugging.

## Testing

The repository contains JUnit tests for file parsing, along with sample valid and invalid drawing files for evaluating parser behaviour.

## Skills Demonstrated

- Finite-state machines and state-transition logic
- Regular expressions and structured text parsing
- File input/output and serialization
- Object-oriented design and software architecture
- Visitor and Strategy design patterns
- Error handling and input validation
- JavaFX application development
- Unit testing

## Repository Structure

- `a3/src/main/java/` — Application implementation
- `a3/src/test/java/` — JUnit tests
- `a3/src/test/resources/samplefiles/` — Sample parser input files
- `a3/scrum/` — Sprint planning and development records
- `a3/pom.xml` — Maven configuration
