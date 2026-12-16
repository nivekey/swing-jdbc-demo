package com.robby.swingjdbc.view;

import com.robby.swingjdbc.service.AuthService;

import javax.swing.*;
import java.util.function.Consumer;

public class LoginPanel {
    private JPanel container;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton loginButton;
    private final AuthService authService;
    private final Consumer<Boolean> onLoginSuccess;


    public LoginPanel(AuthService authService, Consumer<Boolean> onLoginSuccess) {
        this.authService = authService;
        this.onLoginSuccess = onLoginSuccess;

        loginButton.addActionListener(e -> {
            String username = txtUsername.getText().trim();
            String password = new String(txtPassword.getPassword());
            authService.authenticate(username, password);

            // callback
            boolean result = authService.authenticate(username, password);
            if (result) {
                onLoginSuccess.accept(true);
                SwingUtilities.getWindowAncestor(container).dispose(); // Close the login window
            }

        });
    }

    public JPanel getContainer() {
        return container;
    }

}
