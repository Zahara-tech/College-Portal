package util;

import database.AdminDAO;
import database.EventDAO;
import database.RegistrationDAO;
import database.StudentDAO;
import database.CourseDAO;
import database.FacultyDAO;
import database.TimetableDAO;

public class PortalData {

    private StudentDAO studentDAO;
    private EventDAO eventDAO;
    private RegistrationDAO registrationDAO;
    private AdminDAO adminDAO;
    private CourseDAO courseDAO;
    private FacultyDAO facultyDAO;
    private TimetableDAO timetableDAO;

    public PortalData() {

        studentDAO = new StudentDAO();
        eventDAO = new EventDAO();
        registrationDAO = new RegistrationDAO();
        adminDAO = new AdminDAO();
        courseDAO = new CourseDAO();
        facultyDAO = new FacultyDAO();
        timetableDAO = new TimetableDAO();

    }

    public StudentDAO getStudentDAO() {
        return studentDAO;
    }

    public EventDAO getEventDAO() {
        return eventDAO;
    }

    public RegistrationDAO getRegistrationDAO() {
        return registrationDAO;
    }

    public AdminDAO getAdminDAO() {
        return adminDAO;
    }

    public CourseDAO getCourseDAO() {
    return courseDAO;
}

public FacultyDAO getFacultyDAO() {
    return facultyDAO;
}

public TimetableDAO getTimetableDAO() {
    return timetableDAO;
}

}