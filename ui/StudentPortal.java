package ui;

import database.CourseDAO;
import database.EventDAO;
import database.RegistrationDAO;
import database.TimetableDAO;
import model.Course;
import model.Event;
import model.Student;
import model.TimetableEntry;
import util.PortalData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentPortal extends JFrame {

    private final PortalData data;
    private final Student student;
    private final EventDAO eventDAO;
    private final RegistrationDAO registrationDAO;
    private final CourseDAO courseDAO;
    private final TimetableDAO timetableDAO;

    private JTable coursesTable;
    private JTable timetableTable;
    private JTable availableEventsTable;
    private JTable registeredEventsTable;
    private DefaultTableModel coursesTableModel;
    private DefaultTableModel timetableTableModel;
    private DefaultTableModel eventsTableModel;
    private DefaultTableModel registeredEventsTableModel;

    private JLabel profileLabel;
    private JLabel attendanceLabel;
    private JLabel sgpaLabel;
    private JLabel cgpaLabel;

    public StudentPortal(PortalData data, Student student) {
        this.data = data;
        this.student = student;
        this.eventDAO = data.getEventDAO();
        this.registrationDAO = data.getRegistrationDAO();
        this.courseDAO = data.getCourseDAO();
        this.timetableDAO = data.getTimetableDAO();

        setTitle("Student Portal");
        setSize(1200, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        Theme.applyBackground(getContentPane());

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Theme.applyBackground(topPanel);

        JLabel titleLabel = new JLabel("Student Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(Theme.TITLE_FONT);
        titleLabel.setForeground(Theme.DARK_BLUE);
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel infoPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        Theme.applyBackground(infoPanel);

        profileLabel = new JLabel();
        attendanceLabel = new JLabel();
        sgpaLabel = new JLabel();
        cgpaLabel = new JLabel();

        profileLabel.setFont(Theme.NORMAL_FONT);
        attendanceLabel.setFont(Theme.NORMAL_FONT);
        sgpaLabel.setFont(Theme.NORMAL_FONT);
        cgpaLabel.setFont(Theme.NORMAL_FONT);

        infoPanel.add(profileLabel);
        infoPanel.add(attendanceLabel);
        infoPanel.add(sgpaLabel);
        infoPanel.add(cgpaLabel);
        topPanel.add(infoPanel, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 0, 0));
        Theme.applyBackground(buttonPanel);

        JButton registerButton = new JButton("Register for Event");
        JButton logoutButton = new JButton("Logout");
        Theme.styleButton(registerButton, Theme.PRIMARY_BLUE);
        Theme.styleButton(logoutButton, Theme.DARK_BLUE);

        buttonPanel.add(registerButton);
        buttonPanel.add(logoutButton);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Theme.applyBackground(centerPanel);

        JPanel tablesPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        Theme.applyBackground(tablesPanel);

        JPanel coursesPanel = new JPanel(new BorderLayout(10, 10));
        coursesPanel.setBorder(BorderFactory.createTitledBorder("Course List"));
        Theme.applyBackground(coursesPanel);
        String[] courseColumns = {"Course", "Code", "Type", "Credits", "Faculty"};
        coursesTableModel = new DefaultTableModel(courseColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        coursesTable = new JTable(coursesTableModel);
        coursesPanel.add(new JScrollPane(coursesTable), BorderLayout.CENTER);
        tablesPanel.add(coursesPanel);

        JPanel timetablePanel = new JPanel(new BorderLayout(10, 10));
        timetablePanel.setBorder(BorderFactory.createTitledBorder("Timetable"));
        Theme.applyBackground(timetablePanel);
        String[] timetableColumns = {"Time", "Subject"};
        timetableTableModel = new DefaultTableModel(timetableColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        timetableTable = new JTable(timetableTableModel);
        timetablePanel.add(new JScrollPane(timetableTable), BorderLayout.CENTER);
        tablesPanel.add(timetablePanel);

        JPanel eventsPanel = new JPanel(new BorderLayout(10, 10));
        eventsPanel.setBorder(BorderFactory.createTitledBorder("Available Events"));
        Theme.applyBackground(eventsPanel);
        String[] eventColumns = {"ID", "Name", "Date", "Time", "Venue", "Registrations"};
        eventsTableModel = new DefaultTableModel(eventColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        availableEventsTable = new JTable(eventsTableModel);
        eventsPanel.add(new JScrollPane(availableEventsTable), BorderLayout.CENTER);
        tablesPanel.add(eventsPanel);

        JPanel registeredPanel = new JPanel(new BorderLayout(10, 10));
        registeredPanel.setBorder(BorderFactory.createTitledBorder("My Registered Events"));
        Theme.applyBackground(registeredPanel);
        String[] registeredColumns = {"ID", "Name", "Date", "Time", "Venue"};
        registeredEventsTableModel = new DefaultTableModel(registeredColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        registeredEventsTable = new JTable(registeredEventsTableModel);
        registeredPanel.add(new JScrollPane(registeredEventsTable), BorderLayout.CENTER);
        tablesPanel.add(registeredPanel);

        centerPanel.add(tablesPanel, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        registerButton.addActionListener(e -> registerForSelectedEvent());
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginWindow(data).setVisible(true);
        });

        loadStudentDetails();
        loadCourses();
        loadTimetable();
        loadAvailableEvents();
        loadRegisteredEvents();
    }

    private void loadStudentDetails() {
        profileLabel.setText("<html><b>Profile</b><br>Roll No: " + student.getRollNo() + "<br>Name: " + student.getName() + "<br>Branch: " + student.getBranch() + "<br>Year: " + student.getYear() + "</html>");
        attendanceLabel.setText("<html><b>Attendance</b><br>DSA: " + student.getAttendanceDSA() + "%<br>DMS: " + student.getAttendanceDMS() + "%<br>DSCO: " + student.getAttendanceDSCO() + "%<br>DBMS: " + student.getAttendanceDBMS() + "%</html>");
        sgpaLabel.setText("<html><b>SGPA</b><br>Sem 1: " + student.getSgpa1() + "<br>Sem 2: " + student.getSgpa2() + "</html>");
        cgpaLabel.setText("<html><b>CGPA</b><br>Overall: " + student.getCgpa() + "</html>");
    }

    private void loadCourses() {
        coursesTableModel.setRowCount(0);
        ArrayList<Course> courses = courseDAO.getAllCourses();
        for (Course course : courses) {
            coursesTableModel.addRow(new Object[]{
                    course.getCourseName(),
                    course.getCode(),
                    course.getType(),
                    course.getCredits(),
                    course.getFaculty()
            });
        }
    }

    private void loadTimetable() {
        timetableTableModel.setRowCount(0);
        ArrayList<TimetableEntry> entries = timetableDAO.getTimetable();
        for (TimetableEntry entry : entries) {
            timetableTableModel.addRow(new Object[]{entry.getTime(), entry.getSubject()});
        }
    }

    private void loadAvailableEvents() {
        eventsTableModel.setRowCount(0);
        ArrayList<Event> events = eventDAO.getAllEvents();
        for (Event event : events) {
            int registrationCount = eventDAO.getRegistrationCount(event.getEventID());
            eventsTableModel.addRow(new Object[]{
                    event.getEventID(),
                    event.getEventName(),
                    event.getDate(),
                    event.getTime(),
                    event.getVenue(),
                    registrationCount
            });
        }
    }

    private void loadRegisteredEvents() {
        registeredEventsTableModel.setRowCount(0);
        ArrayList<Integer> registeredIds = registrationDAO.getRegisteredEvents(student.getRollNo());
        for (Integer eventId : registeredIds) {
            Event event = eventDAO.getEventById(eventId);
            if (event != null) {
                registeredEventsTableModel.addRow(new Object[]{
                        event.getEventID(),
                        event.getEventName(),
                        event.getDate(),
                        event.getTime(),
                        event.getVenue()
                });
            }
        }
    }

    private void registerForSelectedEvent() {
        int selectedRow = availableEventsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an event to register.");
            return;
        }

        int eventId = Integer.parseInt(eventsTableModel.getValueAt(selectedRow, 0).toString());
        if (registrationDAO.alreadyRegistered(student.getRollNo(), eventId)) {
            JOptionPane.showMessageDialog(this, "You have already registered for this event.");
            return;
        }

        boolean registered = registrationDAO.registerStudent(student.getRollNo(), eventId);
        if (registered) {
            JOptionPane.showMessageDialog(this, "Registration Successful.");
            loadAvailableEvents();
            loadRegisteredEvents();
            AdminPortal.refreshAllOpenPortals();
        } else {
            JOptionPane.showMessageDialog(this, "Unable to register for the selected event.");
        }
    }
}
