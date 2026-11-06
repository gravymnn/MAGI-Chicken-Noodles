package src;

public abstract class Schedule {
    private String title;
    private String date;

    public Schedule(String title, String date) {
        this.title = title;
        this.date = date;
    }

    public String getTitle() {
        return title;
    }

    public String getDate() {
        return date;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public abstract String getType();

    public abstract String getDetails();

    public String toDisplayString() {
        return "[" + getType() + "] " + title
                + " | Date: " + date
                + " | " + getDetails();
    }
}
