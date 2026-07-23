package model;

public class Course {

    private String courseName;
    private String code;
    private String type;
    private int credits;
    private String faculty;

    public Course() {
    }

    public Course(String courseName, String code, String type, int credits, String faculty) {
        this.courseName = courseName;
        this.code = code;
        this.type = type;
        this.credits = credits;
        this.faculty = faculty;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCredits() {
        return credits;
    }

    public void setCredits(int credits) {
        this.credits = credits;
    }

    public String getFaculty() {
        return faculty;
    }

    public void setFaculty(String faculty) {
        this.faculty = faculty;
    }
}