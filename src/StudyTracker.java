import java.time.LocalDate;
import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;

public class StudyTracker {
    public static void main(String[] args) {
        IO.println("Welcome to Study Tracker!\n");

        // Automatically loads the user's saved study history so it can be accessed throughout the program.
        ArrayList<StudySession> studySessionsList = new ArrayList<>();
        try{
            loadSession(studySessionsList);
        } catch (IOException e) {
            IO.println("No file found.");
        }

        while(true) {
            IO.println("1) Add a study session\n2) View study totals over the past 7 days\n3) Exit the program");
            String choice = IO.readln("\nEnter your choice: ");
            if(choice.equals("1")) {
                String courseName = IO.readln("Enter course name: ").trim();

                // Ensures that the user enters something for the course name, so that blank names don't appear in the weekly total.
                while(courseName.isBlank()) {
                    IO.println("The course name cannot be blank.");
                    courseName = IO.readln("Enter course name: ").trim();
                }

                // Automatically grabs today's date to avoid formatting errors from manually doing it.
                LocalDate currentDate = LocalDate.now();

                // Makes sure that invalid times don't crash the program or affect any totals.
                int minutesStudied = 0;
                while(minutesStudied <= 0) {
                    try{
                        minutesStudied = Integer.parseInt(IO.readln("Enter minutes studied: "));
                        if(minutesStudied <= 0){
                            IO.println("Please enter a positive whole number.\n");
                        }
                    } catch(NumberFormatException e) {
                        IO.println("Please enter a positive whole number.\n");
                    }
                }

                // Creates and saves the study session prior to adding it to the list to avoid accepting sessions that fail to save.
                StudySession session = new StudySession(courseName, currentDate, minutesStudied);
                try{
                    saveSession(session);
                    studySessionsList.add(session);
                    IO.println("\nYou successfully added a new study session!\n");
                } catch (IOException e){
                    IO.println("Failed to save this study session.");
                }

            } else if(choice.equals("2")) {
                lastSevenDaysTotals(studySessionsList);
            } else if(choice.equals("3")) {
                IO.println("Exiting the program...");
                break;
            } else {
                IO.println("Please pick 1, 2, or 3\n");
            }
        }
    }

    // Created this helper to save each study session to a text file without replacing older recorded sessions.
    private static void saveSession(StudySession session) throws IOException {
        try(PrintWriter sessionWriter = new PrintWriter(new FileOutputStream("sessions.txt", true))) {
            sessionWriter.print(session.getCourse() + ",");
            sessionWriter.print(session.getDate().toString() + ",");
            sessionWriter.println(session.getMinutes());
        }
    }

    // Made this helper to keep the reading logic separate from the writing logic with both being outside of main
    private static void loadSession(ArrayList<StudySession> studySessionList) throws IOException {
        try(BufferedReader sessionReader = new BufferedReader(new FileReader("sessions.txt"))) {
            String line = sessionReader.readLine();
            while(line != null) {
                String[] elementOfList = line.split(",");
                String name = elementOfList[0];
                LocalDate date = LocalDate.parse(elementOfList[1]);
                int minutes = Integer.parseInt(elementOfList[2]);
                StudySession brandNewStudySession = new StudySession(name, date, minutes);
                studySessionList.add(brandNewStudySession);
                line = sessionReader.readLine();
            }
        }
    }

    private static void lastSevenDaysTotals(ArrayList<StudySession> studySessionList) {
        LocalDate todaysDate = LocalDate.now();
        // Made sure to subtract six days instead of seven to account for today being part of the week.
        LocalDate earliestDateFromToday = todaysDate.minusDays(6);

        // Chose to use two ArrayLists with the same indexes to keep track of each course and its accumulated study time.
        ArrayList<String> courseNames = new ArrayList<>();
        ArrayList<Integer> courseMinutes = new ArrayList<>();
        int totalStudyMinutes = 0;

        for (StudySession session : studySessionList){
            LocalDate sessionDate = session.getDate();
            if(!sessionDate.isBefore(earliestDateFromToday)) {
                int courseIndex = courseNames.indexOf(session.getCourse());
                totalStudyMinutes += session.getMinutes();
                /* Put this conditional here to prevent any duplicate entries of the same course from showing up in the weekly summary,
                since I want it to be a running total. */
                if(courseIndex == -1) {
                    courseNames.add(session.getCourse());
                    courseMinutes.add(session.getMinutes());
                } else {
                    int currentTotal = courseMinutes.get(courseIndex);
                    int newTotal = currentTotal + session.getMinutes();
                    courseMinutes.set(courseIndex, newTotal);
                }
            }
        }

        for (int i = 0; i < courseNames.size(); i++) {
            double percentageForEveryCourse = (courseMinutes.get(i) / (double) totalStudyMinutes) * 100;
            IO.println(courseNames.get(i) + ": " + courseMinutes.get(i) + " minutes (" + String.format("%.2f", percentageForEveryCourse) + "%)" );
        }
    }
}