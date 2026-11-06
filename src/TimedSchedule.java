package src;

public abstract class TimedSchedule extends Schedule {
    private String startTime;
    private String endTime;
    private String room;

    public TimedSchedule(String title, String date,
                         String startTime, String endTime, String room) {
        super(title, date);
        setTimeRange(startTime, endTime);
        this.room = room;
    }

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public String getRoom() {
        return room;
    }

    public void setRoom(String room) {
        this.room = room;
    }

    public void setTimeRange(String startTime, String endTime) {
        int start = TimeParser.toMinutes(startTime);
        int end = TimeParser.toMinutes(endTime);

        if (end <= start) {
            throw new IllegalArgumentException(
                    "End time must be later than start time."
            );
        }

        this.startTime = startTime;
        this.endTime = endTime;
    }

    public boolean overlaps(TimedSchedule other) {
        int thisStart = TimeParser.toMinutes(startTime);
        int thisEnd = TimeParser.toMinutes(endTime);
        int otherStart = TimeParser.toMinutes(other.startTime);
        int otherEnd = TimeParser.toMinutes(other.endTime);

        return thisStart < otherEnd && otherStart < thisEnd;
    }

    @Override
    public String getDetails() {
        return "Time: " + startTime + " - " + endTime
                + " | Room: " + room;
    }
}
