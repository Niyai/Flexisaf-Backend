enum Day { MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY }

class Schedule {
    protected Day day;
    public Schedule(Day day) { this.day = day; }
}

class WorkSchedule extends Schedule {
    private int hoursWorked = 8; // Field/Variable

    public WorkSchedule(Day day) {
        super(day); // Constructor of super class
    }

    public void checkSchedule() {
        // If-else statement
        if (day == Day.SATURDAY || day == Day.SUNDAY) {
            System.out.println("It's the weekend! No work.");
        } else {
            System.out.println("Working on " + day + " for " + hoursWorked + " hours.");
        }
    }
}

public class VehicleApp {
    public static void main(String[] args) {
        WorkSchedule mySchedule = new WorkSchedule(Day.MONDAY);
        mySchedule.checkSchedule();
    }
}