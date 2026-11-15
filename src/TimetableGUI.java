package src;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Locale;
import javax.swing.*;
import javax.swing.border.*;

public class TimetableGUI extends JFrame {

    // ================= COLORS =================

    private static final Color SPACE = new Color(3, 4, 22);
    private static final Color NAVY = new Color(7, 12, 30);
    private static final Color PANEL = new Color(10, 17, 40);
    private static final Color FIELD = new Color(17, 27, 53);

    private static final Color BLUE = new Color(59, 130, 246);
    private static final Color DEEP_BLUE = new Color(30, 58, 138);
    private static final Color LIGHT_BLUE = new Color(30, 58, 100);

    private static final Color TEXT = new Color(219, 234, 254);
    private static final Color MUTED = new Color(148, 163, 184);

    private static final Font PIXEL_FONT =
            new Font("Monospaced", Font.BOLD, 11);

    private static final Font BODY_FONT =
            new Font("Monospaced", Font.PLAIN, 12);

    private static final Font LABEL_FONT =
            new Font("Monospaced", Font.BOLD, 10);

    // ================= SCHEDULE MANAGER =================

    private final ScheduleManager manager = new ScheduleManager();

    // ================= FORM FIELDS =================

    private final JTextField titleField = new JTextField();
    private final JTextField dateField = new JTextField();
    private final JTextField startField = new JTextField();
    private final JTextField endField = new JTextField();
    private final JTextField roomField = new JTextField();

    private final JComboBox<String> typeBox =
            new JComboBox<>(new String[]{
                    "Class", "Meeting", "Project", "To Do"
            });

    // Dynamic form rows and labels.
    private JPanel fieldsPanel;
    private JPanel titleRow;
    private JPanel dateRow;
    private JPanel startRow;
    private JPanel endRow;
    private JPanel roomRow;
    private JPanel categoryRow;

    private JLabel titleLabel;
    private JLabel dateLabel;
    private JLabel startLabel;
    private JLabel endLabel;
    private JLabel roomLabel;

    // ================= SCHEDULE LISTS =================

    private final DefaultListModel<Schedule> classModel =
            new DefaultListModel<>();

    private final DefaultListModel<Schedule> meetingModel =
            new DefaultListModel<>();

    private final DefaultListModel<Schedule> projectModel =
            new DefaultListModel<>();

    private final DefaultListModel<Schedule> todoModel =
            new DefaultListModel<>();

    private final JList<Schedule> classList =
            new JList<>(classModel);

    private final JList<Schedule> meetingList =
            new JList<>(meetingModel);

    private final JList<Schedule> projectList =
            new JList<>(projectModel);

    private final JList<Schedule> todoList =
            new JList<>(todoModel);

    private Schedule selectedSchedule;

    private final JLabel statusLabel =
            new JLabel(" SYSTEM READY ");

    private final JButton addButton = new JButton("ADD");
    private final JButton editButton = new JButton("EDIT");
    private final JButton deleteButton = new JButton("DELETE");
    private final JButton clearButton = new JButton("CLEAR");

    // ================= CONSTRUCTOR =================

    public TimetableGUI() {

        setTitle("Timetable and Schedule Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1000, 700);
        setMinimumSize(new Dimension(900, 650));
        setLocationRelativeTo(null);

        ScheduleStorage.load(manager);

        JPanel root = new SpaceBackgroundPanel();
        root.setLayout(new BorderLayout());
        root.setBorder(new EmptyBorder(18, 20, 18, 20));

        setContentPane(root);

        root.add(createWindow(), BorderLayout.CENTER);

        typeBox.addActionListener(e -> updateFormHints());

        addButton.addActionListener(e -> addSchedule());
        editButton.addActionListener(e -> editSchedule());
        deleteButton.addActionListener(e -> deleteSchedule());
        clearButton.addActionListener(e -> clearForm());

        setupListSelection();
        refreshScheduleLists();
        updateFormHints();
    }

    // ================= MAIN WINDOW =================

    private JPanel createWindow() {

        JPanel window = new JPanel(new BorderLayout());
        window.setBackground(NAVY);

        window.setBorder(new CompoundBorder(
                new LineBorder(BLUE, 3),
                new CompoundBorder(
                        new MatteBorder(3, 3, 3, 3, DEEP_BLUE),
                        new EmptyBorder(7, 7, 7, 7)
                )
        ));

        // TITLE BAR

        JPanel titleBar = new JPanel(new BorderLayout());

        titleBar.setBackground(new Color(12, 22, 48));

        titleBar.setBorder(new CompoundBorder(
                new MatteBorder(0, 0, 2, 0, BLUE),
                new EmptyBorder(7, 10, 7, 10)
        ));

        JLabel appTitle = new JLabel(
                "◆  TIMETABLE AND SCHEDULE MANAGEMENT SYSTEM"
        );

        appTitle.setFont(PIXEL_FONT);
        appTitle.setForeground(TEXT);

        titleBar.add(appTitle, BorderLayout.CENTER);

        JPanel windowControls =
                new JPanel(new FlowLayout(FlowLayout.RIGHT, 4, 0));

        windowControls.setOpaque(false);

        windowControls.add(createWindowControl("-"));
        windowControls.add(createWindowControl("□"));
        windowControls.add(createWindowControl("×"));

        titleBar.add(windowControls, BorderLayout.EAST);

        // MAIN BODY

        JPanel body = new JPanel(new BorderLayout(10, 10));

        body.setBackground(SPACE);

        body.setBorder(new EmptyBorder(12, 12, 8, 12));

        JPanel content = new JPanel(new GridBagLayout());
        content.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();

        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weighty = 1;
        gbc.insets = new Insets(0, 0, 0, 10);

        // LEFT FORM

        gbc.gridx = 0;
        gbc.weightx = 0.43;

        content.add(createFormPanel(), gbc);

        // RIGHT SCHEDULE LISTS

        gbc.gridx = 1;
        gbc.weightx = 0.57;
        gbc.insets = new Insets(0, 0, 0, 0);

        content.add(createSchedulePanel(), gbc);

        statusLabel.setFont(
                new Font("Monospaced", Font.BOLD, 10)
        );

        statusLabel.setForeground(new Color(147, 197, 253));
        statusLabel.setBorder(new EmptyBorder(5, 2, 0, 2));

        body.add(content, BorderLayout.CENTER);
        body.add(statusLabel, BorderLayout.SOUTH);

        window.add(titleBar, BorderLayout.NORTH);
        window.add(body, BorderLayout.CENTER);

        return window;
    }

    // ================= WINDOW BUTTONS =================

    private JButton createWindowControl(String text) {

        JButton button = new JButton(text);

        button.setFont(
                new Font("Monospaced", Font.BOLD, 11)
        );

        button.setForeground(TEXT);
        button.setBackground(PANEL);

        button.setBorder(
                new LineBorder(BLUE, 1)
        );

        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(23, 21));

        button.addActionListener(e -> {

            if (text.equals("-")) {
                setState(JFrame.ICONIFIED);
            }

            if (text.equals("□")) {

                if (getExtendedState() == JFrame.MAXIMIZED_BOTH) {
                    setExtendedState(JFrame.NORMAL);
                } else {
                    setExtendedState(JFrame.MAXIMIZED_BOTH);
                }
            }

            if (text.equals("×")) {
                dispose();
            }
        });

        return button;
    }

    // ================= FORM PANEL =================

    private JPanel createFormPanel() {

        JPanel panel = createDarkPanel();

        panel.setLayout(new BorderLayout(7, 8));

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(59, 130, 246), 2),
                new EmptyBorder(13, 13, 13, 13)
        ));

        JLabel heading =
                new JLabel("MANAGE YOUR SCHEDULE");

        heading.setFont(PIXEL_FONT);
        heading.setForeground(new Color(147, 197, 253));

        heading.setBorder(new EmptyBorder(0, 0, 8, 0));

        panel.add(heading, BorderLayout.NORTH);

        fieldsPanel = new JPanel(new GridBagLayout());
        fieldsPanel.setOpaque(false);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(6, 0, 6, 0);

        titleRow = createFormRow("TITLE", titleField);
        dateRow = createFormRow("DATE", dateField);
        startRow = createFormRow("START TIME", startField);
        endRow = createFormRow("END TIME", endField);
        roomRow = createFormRow("ROOM / LOCATION", roomField);
        categoryRow = createFormRow("CATEGORY", typeBox);

        fieldsPanel.add(titleRow, gbc);
        gbc.gridy++;
        fieldsPanel.add(dateRow, gbc);
        gbc.gridy++;
        fieldsPanel.add(startRow, gbc);
        gbc.gridy++;
        fieldsPanel.add(endRow, gbc);
        gbc.gridy++;
        fieldsPanel.add(roomRow, gbc);
        gbc.gridy++;
        fieldsPanel.add(categoryRow, gbc);

        panel.add(fieldsPanel, BorderLayout.CENTER);

        // BUTTONS

        JPanel buttons = new JPanel(new GridLayout(2, 2, 7, 7));

        buttons.setOpaque(false);
        buttons.setBorder(new EmptyBorder(8, 5, 0, 5));

        styleButton(addButton);
        styleButton(editButton);
        styleButton(deleteButton);
        styleButton(clearButton);

        buttons.add(addButton);
        buttons.add(editButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        panel.add(buttons, BorderLayout.SOUTH);

        // FIELD STYLING

        styleTextField(titleField, "Enter course or task");
        styleTextField(dateField, "e.g. 11/12 or November 12");
        styleTextField(startField, "e.g. 1:00 PM");
        styleTextField(endField, "e.g. 4:00 PM");
        styleTextField(roomField, "e.g. Lab 2");

        styleComboBox(typeBox);

        return panel;
    }

    private JPanel createDarkPanel() {

        JPanel panel = new JPanel();
        panel.setBackground(PANEL);

        return panel;
    }

    
    private JPanel createFormRow(String labelText, JComponent field) {

        JPanel row = new JPanel(new GridBagLayout());
        row.setOpaque(false);

        JLabel label = new JLabel("☆ " + labelText);
        label.setFont(LABEL_FONT);
        label.setForeground(new Color(147, 197, 253));

        if ("TITLE".equals(labelText)) titleLabel = label;
        if ("DATE".equals(labelText)) dateLabel = label;
        if ("START TIME".equals(labelText)) startLabel = label;
        if ("END TIME".equals(labelText)) endLabel = label;
        if ("ROOM / LOCATION".equals(labelText)) roomLabel = label;
        if ("CATEGORY".equals(labelText)) label.setText("CATEGORY");

        // Give every label exactly the same width.
        Dimension labelSize = new Dimension(125, 29);
        label.setPreferredSize(labelSize);
        label.setMinimumSize(labelSize);
        label.setMaximumSize(labelSize);

        GridBagConstraints gbc = new GridBagConstraints();

        // LABEL COLUMN
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.insets = new Insets(0, 0, 0, 8);
        row.add(label, gbc);

        // INPUT COLUMN
        gbc.gridx = 1;
        gbc.weightx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(0, 0, 0, 0);
        row.add(field, gbc);

        return row;
    }


    // ================= FIELD STYLING =================

    private void styleTextField(JTextField field, String hint) {

        field.setFont(BODY_FONT);
        field.setForeground(TEXT);
        field.setCaretColor(Color.WHITE);
        field.setBackground(FIELD);
        field.setToolTipText(hint);

        field.setBorder(new CompoundBorder(
                new LineBorder(BLUE, 1),
                new EmptyBorder(4, 6, 4, 6)
        ));

        field.setPreferredSize(new Dimension(150, 29));
    }

    private void styleComboBox(JComboBox<String> combo) {

        combo.setFont(BODY_FONT);
        combo.setForeground(TEXT);
        combo.setBackground(FIELD);

        combo.setBorder(
                new LineBorder(BLUE, 1)
        );

        combo.setPreferredSize(new Dimension(150, 29));
    }

    private void styleButton(JButton button) {

        button.setFont(
                new Font("Monospaced", Font.BOLD, 10)
        );

        button.setForeground(TEXT);
        button.setBackground(new Color(15, 29, 62));

        button.setBorder(new CompoundBorder(
                new LineBorder(BLUE, 1),
                new EmptyBorder(7, 6, 7, 6)
        ));

        button.setFocusPainted(false);
        button.setOpaque(true);

        button.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                button.setForeground(Color.WHITE);
                button.setBackground(new Color(30, 58, 100));
            }

            @Override
            public void mouseExited(MouseEvent e) {

                button.setForeground(TEXT);
                button.setBackground(new Color(15, 29, 62));
            }
        });
    }

    // ================= FORM HINTS =================

    private void updateFormHints() {

        if (fieldsPanel == null) {
            return;
        }

        String category = (String) typeBox.getSelectedItem();

        // Reset row visibility before applying the selected category.
        titleRow.setVisible(true);
        dateRow.setVisible(false);
        startRow.setVisible(false);
        endRow.setVisible(false);
        roomRow.setVisible(false);

        if ("Class".equals(category)) {

            titleLabel.setText("☆ COURSE");
            dateLabel.setText("☆ DAY");
            startLabel.setText("☆ START TIME");
            endLabel.setText("☆ END TIME");
            roomLabel.setText("☆ ROOM");

            dateRow.setVisible(true);
            startRow.setVisible(true);
            endRow.setVisible(true);
            roomRow.setVisible(true);

            titleField.setToolTipText("Enter course name");
            dateField.setToolTipText("Class date, e.g. 11/12");
            startField.setToolTipText("Class starting time");
            endField.setToolTipText("Class ending time");
            roomField.setToolTipText("Room or laboratory");

        } else if ("Meeting".equals(category)) {

            titleLabel.setText("☆ MEETING NAME");
            dateLabel.setText("☆ DAY");
            startLabel.setText("☆ START TIME");
            endLabel.setText("☆ END TIME");
            roomLabel.setText("☆ LOCATION");

            dateRow.setVisible(true);
            startRow.setVisible(true);
            endRow.setVisible(true);
            roomRow.setVisible(true);

            titleField.setToolTipText("Enter meeting name");
            dateField.setToolTipText("Meeting date, e.g. 11/12");
            startField.setToolTipText("Meeting starting time");
            endField.setToolTipText("Meeting ending time");
            roomField.setToolTipText("Meeting location");

        } else if ("Project".equals(category)) {

            titleLabel.setText("☆ PROJECT NAME");
            dateLabel.setText("☆ DUE DATE");
            endLabel.setText("☆ DUE TIME");

            dateRow.setVisible(true);
            endRow.setVisible(true);

            titleField.setToolTipText("Enter project or requirement name");
            dateField.setToolTipText("Project due date");
            endField.setToolTipText("Project due time, e.g. 11:59 PM");

        } else if ("To Do".equals(category)) {

            titleLabel.setText("☆ TASK / ACTIVITY");
            titleField.setToolTipText("Enter task or activity name");
        }

        fieldsPanel.revalidate();
        fieldsPanel.repaint();
    }

        // ================= SCHEDULE PANEL =================

    private JPanel createSchedulePanel() {

        JPanel panel = createDarkPanel();

        panel.setLayout(
                new BoxLayout(panel, BoxLayout.Y_AXIS)
        );

        panel.setBorder(new CompoundBorder(
                new LineBorder(new Color(59, 130, 246), 2),
                new EmptyBorder(11, 11, 11, 11)
        ));

        panel.add(createCategoryPanel(
                "— CLASS   ◆", classList
        ));

        panel.add(Box.createVerticalStrut(7));

        panel.add(createCategoryPanel(
                "— MEETINGS   ◆", meetingList
        ));

        panel.add(Box.createVerticalStrut(7));

        panel.add(createCategoryPanel(
                "— PROJECT   ◆", projectList
        ));

        panel.add(Box.createVerticalStrut(7));

        panel.add(createCategoryPanel(
                "— TO DO   ◆", todoList
        ));

        return panel;
    }

    private JPanel createCategoryPanel(
            String heading,
            JList<Schedule> list
    ) {

        JPanel section = new JPanel(new BorderLayout(4, 5));

        section.setBackground(PANEL);
        section.setOpaque(true);
        section.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel label = new JLabel(heading);

        label.setFont(
                new Font("Monospaced", Font.BOLD, 11)
        );

        label.setForeground(new Color(147, 197, 253));

        section.add(label, BorderLayout.NORTH);

        list.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        list.setFont(BODY_FONT);
        list.setBackground(PANEL);
        list.setForeground(TEXT);
        list.setFixedCellHeight(52);
        list.setCellRenderer(new ScheduleRenderer());
        list.setVisibleRowCount(2);

        JScrollPane scroll = new JScrollPane(list);

        scroll.setBorder(
                new LineBorder(new Color(30, 58, 100), 1)
        );

        scroll.setBackground(PANEL);
        scroll.getViewport().setBackground(PANEL);

        scroll.getVerticalScrollBar().setBackground(PANEL);

        section.add(scroll, BorderLayout.CENTER);

        section.setPreferredSize(new Dimension(400, 105));
        section.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 115)
        );

        return section;
    }

    // ================= LIST SELECTION =================

    private void setupListSelection() {

        classList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && classList.getSelectedValue() != null) {

                selectSchedule(classList.getSelectedValue());
            }
        });

        meetingList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && meetingList.getSelectedValue() != null) {

                selectSchedule(meetingList.getSelectedValue());
            }
        });

        projectList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && projectList.getSelectedValue() != null) {

                selectSchedule(projectList.getSelectedValue());
            }
        });

        todoList.addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()
                    && todoList.getSelectedValue() != null) {

                selectSchedule(todoList.getSelectedValue());
            }
        });
    }

    private void selectSchedule(Schedule schedule) {

        selectedSchedule = schedule;

        clearSelectionsExcept(schedule);

        titleField.setText(schedule.getTitle());
        dateField.setText(schedule.getDate());

        typeBox.setSelectedItem(schedule.getType());

        startField.setText("");
        endField.setText("");
        roomField.setText("");

        if (schedule instanceof TimedSchedule) {

            TimedSchedule timed = (TimedSchedule) schedule;

            startField.setText(timed.getStartTime());
            endField.setText(timed.getEndTime());
            roomField.setText(timed.getRoom());

        } else if (schedule instanceof ProjectSchedule) {

            ProjectSchedule project =
                    (ProjectSchedule) schedule;

            endField.setText(project.getDueTime());
        }

        updateFormHints();
    }

    private void clearSelectionsExcept(Schedule selected) {

        if (selected != classList.getSelectedValue()) {
            classList.clearSelection();
        }

        if (selected != meetingList.getSelectedValue()) {
            meetingList.clearSelection();
        }

        if (selected != projectList.getSelectedValue()) {
            projectList.clearSelection();
        }

        if (selected != todoList.getSelectedValue()) {
            todoList.clearSelection();
        }
    }

    // ================= CREATE SCHEDULE =================

    private Schedule createScheduleFromForm() {

        String title = titleField.getText().trim();
        String date = dateField.getText().trim();
        String category = (String) typeBox.getSelectedItem();

        String start = startField.getText().trim();
        String end = endField.getText().trim();
        String room = roomField.getText().trim();

        if (title.isEmpty()) {
            throw new IllegalArgumentException(
                    "Please enter a title, name, or task."
            );
        }

        switch (category) {

            case "Class":

                if (date.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Please enter the class day."
                    );
                }

                validateDate(date);
                return new ClassSchedule(title, date, start, end, room);

            case "Meeting":

                if (date.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Please enter the meeting date."
                    );
                }

                validateDate(date);
                return new MeetingSchedule(title, date, start, end, room);

            case "Project":

                if (date.isEmpty() || end.isEmpty()) {
                    throw new IllegalArgumentException(
                            "Please enter both the project due date and due time."
                    );
                }

                validateDate(date);
                TimeParser.parse(end);
                return new ProjectSchedule(title, date, end);

            case "To Do":

                // To Do items do not require a date or time.
                return new TodoSchedule(title, "");

            default:

                throw new IllegalArgumentException(
                        "Please select a valid category."
                );
        }
    }

    // ================= DATE VALIDATION =================

    private void validateDate(String date) {

        String input = date.trim();

        DateTimeFormatter strictNumeric =
                DateTimeFormatter.ofPattern("M/d/uuuu")
                        .withResolverStyle(ResolverStyle.STRICT);

        try {

            if (input.matches("\\d{1,2}/\\d{1,2}/\\d{4}")) {

                LocalDate.parse(input, strictNumeric);
                return;
            }

            if (input.matches("\\d{1,2}/\\d{1,2}")) {

                LocalDate.parse(
                        input + "/" + LocalDate.now().getYear(),
                        strictNumeric
                );

                return;
            }

        } catch (DateTimeParseException e) {

            throw new IllegalArgumentException(
                    "Invalid date. Please check the month and day."
            );
        }

        String[] patterns = {
                "MMMM d uuuu",
                "MMM d uuuu",
                "MMMM d",
                "MMM d"
        };

        for (String pattern : patterns) {

            try {

                DateTimeFormatter formatter =
                        DateTimeFormatter.ofPattern(
                                pattern,
                                Locale.ENGLISH
                        ).withResolverStyle(ResolverStyle.STRICT);

                String value = input;

                if (!pattern.contains("uuuu")) {
                    value += " " + LocalDate.now().getYear();
                    formatter = DateTimeFormatter.ofPattern(
                            pattern + " uuuu",
                            Locale.ENGLISH
                    ).withResolverStyle(ResolverStyle.STRICT);
                }

                LocalDate.parse(value, formatter);
                return;

            } catch (DateTimeParseException ignored) {
                // Try another date format.
            }
        }

        throw new IllegalArgumentException(
                "Enter a valid date such as 11/12 or November 12."
        );
    }

    // ================= ADD SCHEDULE =================

    private void addSchedule() {

        try {

            Schedule schedule = createScheduleFromForm();

            manager.add(schedule);

            ScheduleStorage.save(manager);

            refreshScheduleLists();
            clearForm();

            setStatus(" ENTRY ADDED SUCCESSFULLY! ");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    // ================= EDIT SCHEDULE =================

    private void editSchedule() {

        if (selectedSchedule == null) {

            showError("Select an item to edit!");
            return;
        }

        try {

            Schedule updated = createScheduleFromForm();

            int index = manager.indexOfReference(selectedSchedule);

            if (index == -1) {

                showError("Selected schedule could not be found.");
                return;
            }

            manager.edit(index, updated);

            ScheduleStorage.save(manager);

            refreshScheduleLists();
            clearForm();

            setStatus(" ENTRY UPDATED! ");

        } catch (IllegalArgumentException e) {

            showError(e.getMessage());
        }
    }

    // ================= DELETE SCHEDULE =================

    private void deleteSchedule() {

        if (selectedSchedule == null) {

            showError("Select an item to delete!");
            return;
        }

        int confirmation = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to delete this schedule?",
                "Confirm Deletion",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (confirmation == JOptionPane.YES_OPTION) {

            int index = manager.indexOfReference(selectedSchedule);

            if (index != -1) {

                manager.delete(index);

                ScheduleStorage.save(manager);

                refreshScheduleLists();
                clearForm();

                setStatus(" ENTRY DELETED! ");
            }
        }
    }

    // ================= CLEAR FORM =================

    private void clearForm() {

        titleField.setText("");
        dateField.setText("");
        startField.setText("");
        endField.setText("");
        roomField.setText("");

        classList.clearSelection();
        meetingList.clearSelection();
        projectList.clearSelection();
        todoList.clearSelection();

        selectedSchedule = null;

        typeBox.setSelectedIndex(0);

        updateFormHints();

        setStatus(" FORM CLEARED. ");
    }

    // ================= REFRESH LISTS =================

    private void refreshScheduleLists() {

        classModel.clear();
        meetingModel.clear();
        projectModel.clear();
        todoModel.clear();

        for (Schedule schedule : manager.getSortedSchedules()) {

            switch (schedule.getType()) {

                case "Class":
                    classModel.addElement(schedule);
                    break;

                case "Meeting":
                    meetingModel.addElement(schedule);
                    break;

                case "Project":
                    projectModel.addElement(schedule);
                    break;

                case "To Do":
                    todoModel.addElement(schedule);
                    break;

                default:
                    break;
            }
        }
    }

    // ================= STATUS AND ERRORS =================

    private void setStatus(String message) {

        statusLabel.setText(" ★ " + message + " ★ ");
    }

    private void showError(String message) {

        JOptionPane.showMessageDialog(
                this,
                message,
                "INPUT ERROR",
                JOptionPane.ERROR_MESSAGE
        );

        setStatus(" PLEASE CHECK YOUR INPUT. ");
    }

    // ================= HTML ESCAPE =================

    private static String escapeHtml(String text) {

        if (text == null) {
            return "";
        }

        return text.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

        // ================= SCHEDULE RENDERER =================

    private static class ScheduleRenderer extends JPanel
            implements ListCellRenderer<Schedule> {

        private final JLabel detailsLabel = new JLabel();

        ScheduleRenderer() {

            setLayout(new BorderLayout());

            setBorder(new CompoundBorder(
                    new MatteBorder(
                            0, 0, 1, 0,
                            new Color(30, 58, 100)
                    ),
                    new EmptyBorder(7, 8, 7, 6)
            ));

            detailsLabel.setFont(
                    new Font("Monospaced", Font.PLAIN, 11)
            );

            detailsLabel.setForeground(TEXT);

            add(detailsLabel, BorderLayout.CENTER);
        }

        @Override
        public Component getListCellRendererComponent(
                JList<? extends Schedule> list,
                Schedule schedule,
                int index,
                boolean isSelected,
                boolean cellHasFocus
        ) {

            String title = escapeHtml(schedule.getTitle());
            String date = escapeHtml(schedule.getDate());

            String details;

            if (schedule instanceof TimedSchedule) {

                TimedSchedule timed =
                        (TimedSchedule) schedule;

                details = date + " | " + title
                        + " | " + escapeHtml(timed.getStartTime())
                        + "-" + escapeHtml(timed.getEndTime())
                        + " | " + escapeHtml(timed.getRoom());

            } else if (schedule instanceof ProjectSchedule) {

                ProjectSchedule project =
                        (ProjectSchedule) schedule;

                String due = project.getDueTime() == null
                        || project.getDueTime().isEmpty()
                        ? ""
                        : " | Due: "
                        + escapeHtml(project.getDueTime());

                details = date + " | " + title + due;

            } else {

                details = date + " | " + title;
            }

            detailsLabel.setText(
                    "<html>" + (index + 1) + ". "
                            + details + "</html>"
            );

            if (isSelected) {

                setBackground(LIGHT_BLUE);

                detailsLabel.setForeground(
                        new Color(147, 197, 253)
                );

            } else {

                setBackground(PANEL);

                detailsLabel.setForeground(TEXT);
            }

            setOpaque(true);

            return this;
        }
    }

    // ================= COSMIC BACKGROUND =================

    private static class SpaceBackgroundPanel extends JPanel {

        SpaceBackgroundPanel() {

            setOpaque(true);
            setBackground(SPACE);
        }

        @Override
        protected void paintComponent(Graphics graphics) {

            super.paintComponent(graphics);

            Graphics2D g =
                    (Graphics2D) graphics.create();

            int w = getWidth();
            int h = getHeight();

            // DARK SPACE GRADIENT

            g.setPaint(new GradientPaint(
                    0, h,
                    new Color(15, 23, 42),
                    w, 0,
                    new Color(3, 4, 22)
            ));

            g.fillRect(0, 0, w, h);

            // STARS

            for (int i = 0; i < 150; i++) {

                int x = Math.floorMod(
                        i * 197 + 31,
                        Math.max(w, 1)
                );

                int y = Math.floorMod(
                        i * 113 + 17,
                        Math.max(h, 1)
                );

                int size = (i % 9 == 0) ? 3 : 2;

                if (i % 3 == 0) {

                    g.setColor(
                            new Color(147, 197, 253, 180)
                    );

                } else {

                    g.setColor(
                            new Color(255, 255, 255, 130)
                    );
                }

                g.fillRect(x, y, size, size);
            }

            // GALAXY

            int cx = (int) (w * 0.78);
            int cy = (int) (h * 0.72);

            for (int i = 0; i < 520; i++) {

                double angle = i * 0.105;

                double distance =
                        Math.pow(i / 520.0, 1.15)
                                * Math.min(w, h) * 0.43;

                double arm = angle
                        + ((i % 2 == 0) ? 0 : Math.PI);

                int x = cx + (int) (
                        Math.cos(arm) * distance * 1.25
                );

                int y = cy + (int) (
                        Math.sin(arm) * distance * 0.55
                );

                if (i % 4 == 0) {

                    g.setColor(
                            new Color(96, 165, 250, 170)
                    );

                } else if (i % 5 == 0) {

                    g.setColor(
                            new Color(167, 139, 250, 160)
                    );

                } else {

                    g.setColor(
                            new Color(255, 255, 255, 130)
                    );
                }

                g.fillRect(x, y, 2, 2);
            }

            // GALAXY CENTER

            g.setColor(
                    new Color(191, 219, 254, 210)
            );

            g.fillRect(cx - 3, cy - 2, 7, 4);

            g.dispose();
        }
    }

    // ================= MAIN =================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            TimetableGUI gui = new TimetableGUI();

            gui.setVisible(true);
        });
    }
}
