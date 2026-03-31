package cinema.controller;

import cinema.dao.UserDAO;
import cinema.model.User;
import cinema.view.LoginFrame;
import cinema.view.RegisterFrame;

import javax.swing.*;

public class RegisterController {
    private final RegisterFrame view;
    private final LoginFrame loginFrame;
    private final UserDAO userDAO;

    public RegisterController(RegisterFrame view, LoginFrame loginFrame) {
        this.view = view;
        this.loginFrame = loginFrame;
        this.userDAO = new UserDAO();
        initController();
    }

    private void initController() {
        view.getCreateAccountButton().addActionListener(e -> register());
        view.getBackButton().addActionListener(e -> goBack());
    }

    private void register() {
        String username = view.getUsernameField().getText().trim();
        String password = new String(view.getPasswordField().getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Username and password cannot be empty.");
            return;
        }

        try {
            if (userDAO.usernameExists(username)) {
                JOptionPane.showMessageDialog(view, "Username already exists. Choose another one.");
                return;
            }

            boolean inserted = userDAO.registerUser(new User(username, password));
            if (inserted) {
                JOptionPane.showMessageDialog(view, "Registration successful. Please login.");
                goBack();
            } else {
                JOptionPane.showMessageDialog(view, "Registration failed.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Registration failed: " + ex.getMessage());
        }
    }

    private void goBack() {
        loginFrame.setVisible(true);
        view.dispose();
    }
}
