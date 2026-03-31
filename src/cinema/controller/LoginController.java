package cinema.controller;

import cinema.dao.UserDAO;
import cinema.model.User;
import cinema.session.UserSession;
import cinema.view.LoginFrame;
import cinema.view.MovieSelectionFrame;
import cinema.view.RegisterFrame;

import javax.swing.*;

public class LoginController {
    private final LoginFrame view;
    private final UserDAO userDAO;

    public LoginController(LoginFrame view) {
        this.view = view;
        this.userDAO = new UserDAO();
        initController();
    }

    private void initController() {
        view.getLoginButton().addActionListener(e -> login());
        view.getRegisterButton().addActionListener(e -> openRegister());
    }

    private void login() {
        String username = view.getUsernameField().getText().trim();
        String password = new String(view.getPasswordField().getPassword()).trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Please enter username and password.");
            return;
        }

        try {
            User user = userDAO.loginUser(username, password);
            if (user != null) {
                UserSession.setCurrentUser(user);
                JOptionPane.showMessageDialog(view, "Login successful.");
                MovieSelectionFrame movieSelectionFrame = new MovieSelectionFrame(user.getUsername());
                new MovieSelectionController(movieSelectionFrame);
                movieSelectionFrame.setVisible(true);
                view.dispose();
            } else {
                JOptionPane.showMessageDialog(view, "Invalid username or password.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Login failed: " + ex.getMessage());
        }
    }

    private void openRegister() {
        RegisterFrame registerFrame = new RegisterFrame();
        new RegisterController(registerFrame, view);
        registerFrame.setVisible(true);
        view.setVisible(false);
    }
}
