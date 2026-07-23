package ui;

import database.EventDAO;
import database.RegistrationDAO;
import model.Event;
import util.PortalData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class AdminPortal extends JFrame {

    private static AdminPortal activeAdminPortal;

    private final PortalData data;
    private final EventDAO eventDAO;
    private final RegistrationDAO registrationDAO;

    private JTable eventsTable;
    private JTable registeredStudentsTable;
    private DefaultTableModel eventsTableModel;
    private DefaultTableModel studentsTableModel;

    public AdminPortal(PortalData data) {
        this.data = data;
        this.eventDAO = data.getEventDAO();
        this.registrationDAO = data.getRegistrationDAO();
        activeAdminPortal = this;

        setTitle("Admin Portal");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        Theme.applyBackground(getContentPane());

        JPanel topPanel = new JPanel(new BorderLayout(10, 10));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Theme.applyBackground(topPanel);

        JLabel titleLabel = new JLabel("Admin Dashboard", SwingConstants.CENTER);
        titleLabel.setFont(Theme.TITLE_FONT);
        titleLabel.setForeground(Theme.DARK_BLUE);
        topPanel.add(titleLabel, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
        Theme.applyBackground(buttonPanel);

        JButton viewEventsButton = new JButton("View Events");
        JButton addEventButton = new JButton("Add Event");
        JButton deleteEventButton = new JButton("Delete Event");
        JButton refreshButton = new JButton("Refresh");
        JButton viewStudentsButton = new JButton("View Participants");
        JButton logoutButton = new JButton("Logout");

        Theme.styleButton(viewEventsButton, Theme.PRIMARY_BLUE);
        Theme.styleButton(addEventButton, Theme.PRIMARY_BLUE);
        Theme.styleButton(deleteEventButton, Theme.PRIMARY_BLUE);
        Theme.styleButton(refreshButton, Theme.DARK_BLUE);
        Theme.styleButton(viewStudentsButton, Theme.DARK_BLUE);
        Theme.styleButton(logoutButton, Theme.DARK_BLUE);

        buttonPanel.add(viewEventsButton);
        buttonPanel.add(addEventButton);
        buttonPanel.add(deleteEventButton);
        buttonPanel.add(refreshButton);
        buttonPanel.add(viewStudentsButton);
        buttonPanel.add(logoutButton);

        topPanel.add(buttonPanel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        Theme.applyBackground(centerPanel);

        JPanel eventsPanel = new JPanel(new BorderLayout(10, 10));
        eventsPanel.setBorder(BorderFactory.createTitledBorder("Events"));
        Theme.applyBackground(eventsPanel);

        String[] eventColumns = {"ID", "Name", "Date", "Time", "Venue", "Description", "Registrations"};
        eventsTableModel = new DefaultTableModel(eventColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        eventsTable = new JTable(eventsTableModel);
        eventsPanel.add(new JScrollPane(eventsTable), BorderLayout.CENTER);

        JPanel studentsPanel = new JPanel(new BorderLayout(10, 10));
        studentsPanel.setBorder(BorderFactory.createTitledBorder("Registered Students"));
        Theme.applyBackground(studentsPanel);

        String[] studentColumns = {"Roll Number", "Student Name", "Branch", "Year"};
        studentsTableModel = new DefaultTableModel(studentColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        registeredStudentsTable = new JTable(studentsTableModel);
        studentsPanel.add(new JScrollPane(registeredStudentsTable), BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, eventsPanel, studentsPanel);
        splitPane.setResizeWeight(0.7);
        splitPane.setDividerLocation(650);
        centerPanel.add(splitPane, BorderLayout.CENTER);
        add(centerPanel, BorderLayout.CENTER);

        viewEventsButton.addActionListener(e -> loadEvents());
        addEventButton.addActionListener(e -> addEvent());
        deleteEventButton.addActionListener(e -> deleteSelectedEvent());
        refreshButton.addActionListener(e -> refreshTables());
        viewStudentsButton.addActionListener(e -> viewParticipantsForSelectedEvent());
        logoutButton.addActionListener(e -> {
            dispose();
            new LoginWindow(data).setVisible(true);
        });

        clearTables();
    }

    @Override
    public void dispose() {
        if (activeAdminPortal == this) {
            activeAdminPortal = null;
        }
        super.dispose();
    }

    public static void refreshAllOpenPortals() {
        if (activeAdminPortal != null && activeAdminPortal.isDisplayable()) {
            activeAdminPortal.refreshTables();
        }
    }

    private void clearTables() {
        eventsTableModel.setRowCount(0);
        studentsTableModel.setRowCount(0);
    }

    private void loadEvents() {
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
                    event.getDescription(),
                    registrationCount
            });
        }
    }

    private void addEvent() {
        JTextField nameField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField timeField = new JTextField();
        JTextField venueField = new JTextField();
        JTextArea descriptionArea = new JTextArea(4, 20);

        Object[] message = {
                "Event Name:", nameField,
                "Date:", dateField,
                "Time:", timeField,
                "Venue:", venueField,
                "Description:", new JScrollPane(descriptionArea)
        };

        int option = JOptionPane.showConfirmDialog(this, message, "Add Event", JOptionPane.OK_CANCEL_OPTION);
        if (option == JOptionPane.OK_OPTION) {
            Event event = new Event();
            event.setEventName(nameField.getText().trim());
            event.setDate(dateField.getText().trim());
            event.setTime(timeField.getText().trim());
            event.setVenue(venueField.getText().trim());
            event.setDescription(descriptionArea.getText().trim());

            if (event.getEventName().isEmpty() || event.getDate().isEmpty() || event.getTime().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill the required event details.");
                return;
            }

            boolean added = eventDAO.addEvent(event);
            if (added) {
                JOptionPane.showMessageDialog(this, "Event added successfully.");
                loadEvents();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to add event.");
            }
        }
    }

    private void deleteSelectedEvent() {
        int selectedRow = eventsTable.getSelectedRow();
        if (selectedRow < 0) {
            JOptionPane.showMessageDialog(this, "Please select an event to delete.");
            return;
        }

        int eventId = Integer.parseInt(eventsTableModel.getValueAt(selectedRow, 0).toString());
        int confirm = JOptionPane.showConfirmDialog(this, "Delete this event?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            boolean deleted = eventDAO.deleteEvent(eventId);
            if (deleted) {
                JOptionPane.showMessageDialog(this, "Event deleted successfully.");
                loadEvents();
                loadRegisteredStudents();
            } else {
                JOptionPane.showMessageDialog(this, "Unable to delete event.");
            }
        }
    }

    private void refreshTables() {
        loadEvents();
        if (eventsTable.getSelectedRow() >= 0) {
            viewParticipantsForSelectedEvent();
        } else {
            studentsTableModel.setRowCount(0);
        }
    }

    private void viewParticipantsForSelectedEvent() {
        int selectedRow = eventsTable.getSelectedRow();
        if (selectedRow < 0) {
            studentsTableModel.setRowCount(0);
            return;
        }

        int eventId = Integer.parseInt(eventsTableModel.getValueAt(selectedRow, 0).toString());
        ArrayList<String[]> participants = registrationDAO.getParticipantsForEvent(eventId);
        studentsTableModel.setRowCount(0);
        for (String[] row : participants) {
            studentsTableModel.addRow(row);
        }
    }

    private void loadRegisteredStudents() {
        if (eventsTable.getSelectedRow() >= 0) {
            viewParticipantsForSelectedEvent();
        } else {
            studentsTableModel.setRowCount(0);
        }
    }
}
