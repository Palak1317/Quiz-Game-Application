# Quiz Game Application

A console-based Quiz Game Application developed in Java that presents randomly selected multiple-choice questions to the user. The application ensures that questions are not repeated and evaluates the user's responses to calculate a final score.

## Description

This project is designed to demonstrate fundamental Java concepts such as control structures, collections, and user input handling. The quiz system dynamically selects questions using randomization and prevents duplication using a HashSet. It provides an interactive command-line experience where users can test their knowledge of core Java concepts.

## Features

* Random selection of questions for each quiz session
* Ensures no repetition of questions using HashSet
* Multiple-choice questions covering core Java concepts
* Real-time answer input and evaluation
* Score tracking and final result display
* Simple and user-friendly console interface
* Efficient use of Java utilities such as Scanner and Random

## Technologies Used

* Java
* Java Collections Framework (HashSet)
* Scanner (for user input)
* Random class (for question generation)

## How It Works

1. The program starts and displays the quiz title.
2. Five random questions are selected from a pool of ten.
3. Each question is displayed with four options.
4. The user selects an answer.
5. The program checks the answer and updates the score.
6. After all questions are answered, the final score is displayed.

## Project Structure

* `Quiz.java` – Main class containing quiz logic, question handling, and scoring system

## How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/Palak1317/Quiz-Game-Application.git
   ```

2. Navigate to the project directory:

   ```bash
   cd Quiz-Game-Application
   ```

3. Compile the program:

   ```bash
   javac Quiz.java
   ```

4. Run the program:

   ```bash
   java Quiz
   ```

## Future Improvements

* Add more questions and categories
* Implement difficulty levels
* Provide feedback for correct/incorrect answers
* Add timer-based questions
* Convert into GUI-based application
* Store questions externally (file or database)

## Author

Dhanani Palak
