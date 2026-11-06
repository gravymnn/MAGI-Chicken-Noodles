package src;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ScheduleStorage {

    private static final String FILE_NAME = "schedule.json";

    private static final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public static void save(ScheduleManager manager) {
        JsonArray array = new JsonArray();

        for (int i = 0; i < manager.getSize(); i++) {
            Schedule schedule = manager.getSchedule(i);

            JsonObject object = new JsonObject();

            object.addProperty("type", schedule.getType());
            object.addProperty("title", schedule.getTitle());
            object.addProperty("date", schedule.getDate());

            if (schedule instanceof TimedSchedule) {
                TimedSchedule timed = (TimedSchedule) schedule;

                object.addProperty("startTime", timed.getStartTime());
                object.addProperty("endTime", timed.getEndTime());
                object.addProperty("room", timed.getRoom());

            } else if (schedule instanceof ProjectSchedule) {
                ProjectSchedule project = (ProjectSchedule) schedule;

                object.addProperty("deadline", project.getDeadline());
            }

            array.add(object);
        }

        try {
            Files.writeString(
                    Path.of(FILE_NAME),
                    gson.toJson(array)
            );

            System.out.println("Schedules saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving schedules: " + e.getMessage());
        }
    }

    public static void load(ScheduleManager manager) {
        Path path = Path.of(FILE_NAME);

        if (!Files.exists(path)) {
            return;
        }

        try {
            String content = Files.readString(path);
            JsonArray array = JsonParser.parseString(content).getAsJsonArray();

            manager.clear();

            for (JsonElement element : array) {
                JsonObject object = element.getAsJsonObject();

                String type = object.get("type").getAsString();
                String title = object.get("title").getAsString();
                String date = object.get("date").getAsString();

                Schedule schedule = null;

                switch (type) {
                    case "Class":
                        schedule = new ClassSchedule(
                                title,
                                date,
                                object.get("startTime").getAsString(),
                                object.get("endTime").getAsString(),
                                object.get("room").getAsString()
                        );
                        break;

                    case "Meeting":
                        schedule = new MeetingSchedule(
                                title,
                                date,
                                object.get("startTime").getAsString(),
                                object.get("endTime").getAsString(),
                                object.get("room").getAsString()
                        );
                        break;

                    case "Project":
                        schedule = new ProjectSchedule(
                                title,
                                date,
                                object.get("deadline").getAsString()
                        );
                        break;

                    case "To Do":
                        schedule = new TodoSchedule(title, date);
                        break;

                    default:
                        System.out.println(
                                "Skipped unknown schedule type: " + type
                        );
                        break;
                }

                if (schedule != null) {
                    try {
                        manager.add(schedule);
                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Skipped schedule: " + e.getMessage()
                        );
                    }
                }
            }

            System.out.println("Schedules loaded successfully.");

        } catch (IOException | IllegalStateException |
                 com.google.gson.JsonSyntaxException e) {
            System.out.println("Error loading schedules: " + e.getMessage());
        }
    }
}
