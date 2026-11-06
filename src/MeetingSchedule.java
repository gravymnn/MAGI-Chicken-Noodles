package src;

public class MeetingSchedule extends TimedSchedule {

    public MeetingSchedule(String title, String date,
                           String startTime, String endTime, String room) {
        super(title, date, startTime, endTime, room);
    }

    @Override
    public String getType() {
        return "Meeting";
    }
}
