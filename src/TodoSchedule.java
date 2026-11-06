package src;

public class TodoSchedule extends Schedule {

    public TodoSchedule(String title, String date) {
        super(title, date);
    }

    @Override
    public String getType() {
        return "To Do";
    }

    @Override
    public String getDetails() {
        return "Activity";
    }
}
