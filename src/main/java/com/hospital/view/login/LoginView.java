package com.hospital.view.login;

import com.hospital.app.AppContext;
import com.hospital.exception.HospitalException;
import com.hospital.model.Usuario;
import com.hospital.util.AlertUtil;
import com.hospital.util.Constants;
import com.hospital.view.dashboard.DashboardView;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {

    private final AppContext ctx;
    private final JTextField txtUsername = new JTextField(18);
    private final JPasswordField txtPassword = new JPasswordField(18);

    public LoginView(AppContext ctx) {
        super(Constants.APP_TITLE + " - Iniciar Sesion");
        this.ctx = ctx;
        construirUI();
    }

    private void construirUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(420, 260);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblTitulo = new JLabel(Constants.APP_TITLE, SwingConstants.CENTER);
        lblTitulo.setFont(Constants.FUENTE_TITULO);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        panel.add(lblTitulo, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = 1;
        gbc.gridx = 0;
        panel.add(new JLabel("Usuario:"), gbc);
        gbc.gridx = 1;
        panel.add(txtUsername, gbc);

        gbc.gridy = 2;
        gbc.gridx = 0;
        panel.add(new JLabel("Contrasena:"), gbc);
        gbc.gridx = 1;
        panel.add(txtPassword, gbc);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> intentarLogin());
        gbc.gridy = 3;
        gbc.gridx = 0;
        gbc.gridwidth = 2;
        panel.add(btnIngresar, gbc);

        getRootPane().setDefaultButton(btnIngresar);
        setContentPane(panel);
    }

    private void intentarLogin() {
        try {
            Usuario usuario = ctx.loginController().login(txtUsername.getText(), new String(txtPassword.getPassword()));
            new DashboardView(ctx, usuario).setVisible(true);
            dispose();
        } catch (HospitalException e) {
            AlertUtil.mostrarError(this, e.getMessage());
        }
    }
}
