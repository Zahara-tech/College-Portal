package model;

public class Student {

    private String rollNo;
    private String name;
    private String branch;
    private String year;

    private double attendanceDSA;
    private double attendanceDMS;
    private double attendanceDSCO;
    private double attendanceDBMS;

    private double sgpa1;
    private double sgpa2;
    private double cgpa;

    public Student() {
    }

    public Student(String rollNo,
                   String name,
                   String branch,
                   String year,
                   double attendanceDSA,
                   double attendanceDMS,
                   double attendanceDSCO,
                   double attendanceDBMS,
                   double sgpa1,
                   double sgpa2,
                   double cgpa) {

        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
        this.year = year;

        this.attendanceDSA = attendanceDSA;
        this.attendanceDMS = attendanceDMS;
        this.attendanceDSCO = attendanceDSCO;
        this.attendanceDBMS = attendanceDBMS;

        this.sgpa1 = sgpa1;
        this.sgpa2 = sgpa2;
        this.cgpa = cgpa;
    }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public double getAttendanceDSA() { return attendanceDSA; }
    public double getAttendanceDMS() { return attendanceDMS; }
    public double getAttendanceDSCO() { return attendanceDSCO; }
    public double getAttendanceDBMS() { return attendanceDBMS; }

    public double getSgpa1() { return sgpa1; }
    public double getSgpa2() { return sgpa2; }
    public double getCgpa() { return cgpa; }
}