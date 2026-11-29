# StudyTracker

A Java program for tracking study sessions and weekly totals by course.

## The Problem

I have trouble keeping track of how much time I spend studying for each course. I want to know whether I'm spending too much time on one class and not enough on another.

## How It Works

1. Upon startup the program loads previously recorded study sessions from `sessions.txt`.
2. The user can then choose from three options: create a new study session, view the weekly totals, or exit the program.
3. When adding a study session the user enters the course name and the minutes studied, and the program automatically grabs today's date.
4. The program rejects any blank course names and invalid minutes before saving to `sessions.txt`.
5. The weekly summary shows the total minutes and percentage of study time spent on each course over the past 7 days.

### System Diagram

![System diagram](docs/studyTrackerFlowchart.png)

## Tech Stack

- Java 26
- IntelliJ IDEA used for development
- IO.readln() and IO.println() for input and output
- ArrayList to store study sessions and track weekly totals
- LocalDate to record dates and filter study sessions
- BufferedReader and FileReader to load saved sessions
- PrintWriter and FileOutputStream to save new sessions

Each saved study session has the course name, date, and minutes studied. No external libraries or data sources are used.

## Setup

1. Make sure that Java 26 and Git are installed.
2. Open a new terminal
3. Clone this GitHub repo: `git clone https://github.com/rmartin-ds/StudyTracker.git`
4. Go to the project folder: `cd StudyTracker`
5. Compile the Java files: `javac src/StudySession.java src/StudyTracker.java`
6. Run the program: `java -cp src StudyTracker`

On the first launch, the program says "No file found." This is intended because `sessions.txt` is created when the first study session is saved.

## Usage

An example of adding a study session and viewing the weekly totals:

```text
1) Add a study session
2) View study totals over the past 7 days
3) Exit the program

Enter your choice: 1
Enter course name: CS 193
Enter minutes studied: 25

You successfully added a new study session!

1) Add a study session
2) View study totals over the past 7 days
3) Exit the program

Enter your choice: 2
CS 193: 25 minutes (21.74%)
MA 166: 90 minutes (78.26%)
```

## Roadmap

- [ ] Set weekly study goals for each course.
- [x] Show percentage of study time spent on each course.
- [ ] Compare weekly totals with study goals and previous weeks.

## Demo

[StudyTracker video walkthrough](https://drive.google.com/file/d/13GSa0COyvXJJLnS6EmcG6oXLgN-qtuAM/view?usp=sharing)

## Author

Richie Martin, [Github](https://github.com/rmartin-ds)
