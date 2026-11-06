package src;

public class ClassSchedule extends TimedSchedule {

    public ClassSchedule(String title, String date,
                         String startTime, String endTime, String room) {
        super(title, date, startTime, endTime, room);
    }

    @Override
    public String getType() {
        return "Class";
    }
}
