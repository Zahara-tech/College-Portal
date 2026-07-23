package ui;

import model.Student;
import util.PortalData;

import javax.swing.*;
import java.awt.*;

public class LoginWindow extends JFrame {

    private PortalData data;

    public LoginWindow(PortalData data) {

        this.data = data;

        setTitle("Event Management Portal");
        setSize(600, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Theme.applyBackground(getContentPane());

        JLabel title = new JLabel(
                "College Event Management Portal",
                SwingConstants.CENTER);

        title.setFont(Theme.TITLE_FONT);
        title.setForeground(Theme.DARK_BLUE);

        add(title, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(2,1,15,15));

        Theme.applyBackground(center);

        JButton adminButton = new JButton("Admin Login");
        JButton studentButton = new JButton("Student Login");

        Theme.styleButton(adminButton, Theme.PRIMARY_BLUE);
        Theme.styleButton(studentButton, Theme.DARK_BLUE);

        center.add(adminButton);
        center.add(studentButton);

        add(center, BorderLayout.CENTER);

        // ---------------- ADMIN LOGIN ----------------

        adminButton.addActionListener(e -> {

            JTextField usernameField = new JTextField();

            JPasswordField passwordField = new JPasswordField();

            Object[] message = {

                    "Username :", usernameField,

                    "Password :", passwordField

            };

            int option = JOptionPane.showConfirmDialog(

                    this,

                    message,

                    "Admin Login",

                    JOptionPane.OK_CANCEL_OPTION

            );

            if(option==JOptionPane.OK_OPTION){

                String username = usernameField.getText();

                String password = String.valueOf(passwordField.getPassword());

                boolean login = data.getAdminDAO().login(username,password);

                if(login){

                    JOptionPane.showMessageDialog(this,

                            "Login Successful");

                    dispose();

                    new AdminPortal(data).setVisible(true);

                }

                else{

                    JOptionPane.showMessageDialog(this,

                            "Invalid Username or Password");

                }

            }

        });

        // ---------------- STUDENT LOGIN ----------------

        studentButton.addActionListener(e->{

            String rollNo = JOptionPane.showInputDialog(

                    this,

                    "Enter Roll Number"

            );

            if(rollNo==null || rollNo.trim().isEmpty()){

                return;

            }

            Student student = data.getStudentDAO()

                    .getStudentByRoll(rollNo);

            if(student!=null){

                JOptionPane.showMessageDialog(

                        this,

                        "Welcome "+student.getName()

                );

                dispose();

                new StudentPortal(data,student)

                        .setVisible(true);

            }

            else{

                JOptionPane.showMessageDialog(

                        this,

                        "Student Not Found"

                );

            }

        });

    }

}