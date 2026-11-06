package src;

public class ProjectSchedule extends Schedule {
    private String deadline;

    public ProjectSchedule(String title, String date, String deadline) {
        super(title, date);
        this.deadline = deadline;
    }

    public String getDeadline() {
        return deadline;
    }

    public void setDeadline(String deadline) {
        this.deadline = deadline;
    }

    @Override
    public String getType() {
        return "Project";
    }

    @Override
    public String getDetails() {
        return "Deadline: " + deadline;
    }
}
