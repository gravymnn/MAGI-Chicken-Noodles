package src;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Arrays;
import java.util.Comparator;

public class ScheduleManager {

    private Schedule[] schedules;
    private int size;

    private static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("M/d");

    public ScheduleManager() {
        schedules = new Schedule[10];
        size = 0;
    }

    public int getSize() {
        return size;
    }

    public Schedule getSchedule(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid schedule index.");
        }

        return schedules[index];
    }

    public void add(Schedule schedule) {
        if (schedule == null) {
            throw new IllegalArgumentException("Schedule cannot be null.");
        }

        checkConflict(schedule, -1);
        ensureCapacity();

        schedules[size] = schedule;
        size++;
    }

    public void edit(int index, Schedule updatedSchedule) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid schedule index.");
        }

        if (updatedSchedule == null) {
            throw new IllegalArgumentException("Schedule cannot be null.");
        }

        checkConflict(updatedSchedule, index);
        schedules[index] = updatedSchedule;
    }

    public void delete(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid schedule index.");
        }

        for (int i = index; i < size - 1; i++) {
            schedules[i] = schedules[i + 1];
        }

        schedules[size - 1] = null;
        size--;
    }

    public void clear() {
        Arrays.fill(schedules, null);
        size = 0;
    }

    private void ensureCapacity() {
        if (size == schedules.length) {
            schedules = Arrays.copyOf(schedules, schedules.length * 2);
        }
    }

    private void checkConflict(Schedule newSchedule, int ignoredIndex) {
        if (!(newSchedule instanceof TimedSchedule)) {
            return;
        }

        TimedSchedule newTimed = (TimedSchedule) newSchedule;

        for (int i = 0; i < size; i++) {
            if (i == ignoredIndex) {
                continue;
            }

            Schedule existing = schedules[i];

            if (existing instanceof TimedSchedule) {
                TimedSchedule existingTimed = (TimedSchedule) existing;

                boolean sameDate = existing.getDate().equalsIgnoreCase(
                        newSchedule.getDate()
                );

                if (sameDate && newTimed.overlaps(existingTimed)) {
                    throw new IllegalArgumentException(
                            "Schedule conflict with: " + existing.getTitle()
                    );
                }
            }
        }
    }

    public Schedule[] getSortedSchedules() {
        Schedule[] sorted = Arrays.copyOf(schedules, size);

        Arrays.sort(sorted, Comparator
                .comparing(this::getSortDate)
                .thenComparing(this::getSortTime));

        return sorted;
    }

    private LocalDate getSortDate(Schedule schedule) {
        try {
            return LocalDate.parse(
                    schedule.getDate() + "/" + LocalDate.now().getYear(),
                    DateTimeFormatter.ofPattern("M/d/yyyy")
            );
        } catch (DateTimeParseException e) {
            return LocalDate.MAX;
        }
    }

    private int getSortTime(Schedule schedule) {
        try {
            if (schedule instanceof TimedSchedule) {
                return TimeParser.toMinutes(
                        ((TimedSchedule) schedule).getStartTime()
                );
            }

            if (schedule instanceof ProjectSchedule) {
                return TimeParser.toMinutes(
                        ((ProjectSchedule) schedule).getDeadline()
                );
            }
        } catch (IllegalArgumentException ignored) {
            // Place schedules with invalid times last for that date.
        }

        return 0;
    }

    public int indexOfReference(Schedule target) {
        for (int i = 0; i < size; i++) {
            if (schedules[i] == target) {
                return i;
            }
        }

        return -1;
    }
}