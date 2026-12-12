# Study Tool

A web app that turns class notes into flashcards and multiple-choice quizzes.
Built with Java, Spring Boot, Thymeleaf, HTML, CSS and JavaScript.

## Features
- Paste notes as `word - meaning`, one per line
- Flip through flashcards (Show answer, Next, Previous)
- Multiple-choice quiz with a final score
- Save, reopen and delete study sets (stored as UTF-8 text files)
- Friendly error messages for empty or badly formatted notes
- Works for any language or subject, since you type your own meanings

## Run it
1. Install JDK 21
2. Open the project in IntelliJ IDEA
3. Run `StudytoolApplication`
4. Open http://127.0.0.1:8080

## Screenshots
![Home](screenshots/home.png)
![Quiz](screenshots/quiz.png)

## What I learned
- Spring Boot controllers and Thymeleaf templates
- Parsing text into objects
- File storage with Java NIO
- Building a responsive UI with CSS