# Fitness Tracker

A simple Java program to record, view, and delete workouts.

## The Problem

I want to make it easier for people to keep track of their workouts and see their progress over time.

## How It Works

The program allows users to:
- Add workouts with exercises, sets, reps, and weights.
- Save workouts to a text file.
- View past workouts.
- Automatically load saved workouts when the program starts.
- Delete previously recorded workouts.
- Handle invalid user input without crashing on common input errors.

### System Diagram

![System Diagram](docs/SystemDiagram.png)

## Tech Stack

- **Language:** Java
- **Libraries:** Scanner, ArrayList, PrintWriter, FileWriter
- **Data Storage:** Text file (workouts.txt)
- **Tools:** VS Code, GitHub, Git
- **External Data:** None

## Setup

Make sure Java and Git are installed.
Clone the repository and navigate to the source folder.
Type this into terminal:

git clone https://github.com/aa-khandelwal/FitnessTracker.git
cd FitnessTracker/src
javac FitnessTracker.java
java FitnessTracker

## Usage

The program will have a simple menu:

1. Add Workout
2. View Workouts
3. Delete Workout
4. Exit

## Example Input

Enter exercise name: Bench Press
Enter number of sets: 3
Enter number of reps: 10
Enter weight (lbs): 135

## Example Output

Workout added successfully!
Total workouts: 1

When viewing past workouts (option 2):

Past Workouts:
1. Bench Press | Sets: 3 | Reps: 10 | Weight: 135.0 lbs

## Demo

Fitness Tracker Walkthrough: https://youtu.be/YVAKsv8kYMc

## Roadmap

## Completed Features
- [x] Add and save workouts
- [x] View past workouts
- [x] Load saved workouts upon startup
- [x] Validate user input
- [x] Delete past workouts

## Future Improvements
- [ ] Show workout progress graphs
- [ ] Set personal workout goals
- [ ] Edit existing workouts

## Project Documents

- [Eisenhower Matrix](docs/EisenhowerMatrix.pdf)
- [System Diagram](docs/SystemDiagram.png)

## Author

Aarav Khandelwal

**Status:** MVP and additional Schedule feature completed