package com.es.proyectoGestionUsers.ui.panels;

import com.es.proyectoGestionUsers.model.User;
import com.es.proyectoGestionUsers.services.impl.ServiceLogger;
import com.es.proyectoGestionUsers.services.impl.ServiceUser;
import com.es.proyectoGestionUsers.ui.frames.FrameLogin;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class PanelAlta extends JPanel {

    // VINCULAMOS EL PANEL AL FRAME
        private FrameLogin framePadre;
        private JTextField idUsuario;
        private JTextField nombre;
        private JPasswordField password;
        private JPasswordField RepetirPassword;
        private JButton botonAlta;
        private JComboBox isAdmin;
        private JButton botonAtras;
        private  JLabel labelError;
        private ServiceUser serviceUser = new ServiceUser();
    private ServiceLogger serviceLogger = new ServiceLogger();



    MouseListener listenerMouse2 = new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBackground(new Color(135, 206, 250)); // Fondo azul claro
            b.setBorder(new LineBorder(new Color(0, 115, 183), 3)); // Borde azul oscuro
        }

        @Override
        public void mouseExited(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBackground(new Color(102, 153, 204)); // Fondo azul medio
            b.setBorder(new LineBorder(new Color(135, 206, 250), 3)); // Borde azul claro
        }
        @Override
        public void mouseClicked(MouseEvent e) {
            volver(e);
        }
    };

        MouseListener listenerMouse = new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                JButton b = (JButton) e.getSource();
                b.setBackground(new Color(135, 206, 250)); // Fondo azul claro
                b.setBorder(new LineBorder(new Color(0, 115, 183), 3)); // Borde azul oscuro
            }

            @Override
            public void mouseExited(MouseEvent e) {
                JButton b = (JButton) e.getSource();
                b.setBackground(new Color(102, 153, 204)); // Fondo azul medio
                b.setBorder(new LineBorder(new Color(135, 206, 250), 3)); // Borde azul claro
            }


            @Override
            public void mouseClicked(MouseEvent e) {

                String password1 = new String(password.getPassword());
                String password2 = new String(RepetirPassword.getPassword());
                User user2 = new User(idUsuario.getText(),nombre.getText(),password.getText(),isAdmin.getAutoscrolls());
                if (!serviceUser.checkUser(user2)) {
                    if (!password1.equals(password2)) {
                        serviceLogger.loggerAlta(user2,false);
                        labelError.setVisible(true);
                    } else {
                        // Si se han introducido correctamente los datos, se agrega un nuevo usuario
                        serviceLogger.loggerAlta(user2, true);
                        serviceUser.insertarUsuario(user2);
                    }
                }
            }
        };

    public PanelAlta(FrameLogin framePadre) {
        this.framePadre = framePadre;
        setBackground(new Color(0xDFDCDC));
        this.setLayout(null);

            JLabel botonIdUsuario = new JLabel("id usuario");
            botonIdUsuario.setBounds(180, 100, 100, 25);
            add(botonIdUsuario);

            idUsuario = new JTextField(20);
            idUsuario.setBounds(300, 100, 100, 25);
            add(idUsuario);

            JLabel botonNombre = new JLabel("nombre usuario");
            botonNombre.setBounds(180, 150, 100, 25);
            add(botonNombre);

            nombre = new JTextField(20);
            nombre.setBounds(300, 150, 100, 25);
            add(nombre);

            JLabel botonPassword = new JLabel("password");
            botonPassword.setBounds(180, 200, 100, 25);
            add(botonPassword);

            password = new JPasswordField(20);
            password.setBounds(300, 200, 100, 25);
            add(password);

            JLabel BotonRepetirPassword = new JLabel("repita password");
            BotonRepetirPassword.setBounds(180, 250, 150, 25);
            add(BotonRepetirPassword);

            RepetirPassword = new JPasswordField(20);
            RepetirPassword.setBounds(300, 250, 100, 25);
            add(RepetirPassword);

            JLabel botonIsAdmin = new JLabel("is Admin");
            botonIsAdmin.setBounds(180, 300, 150, 25);
            add(botonIsAdmin);

            isAdmin = new JComboBox<String>();
            isAdmin.addItem("Si");
            isAdmin.addItem("No");
            isAdmin.setBounds(300, 300, 100, 25);
            add(isAdmin);

            botonAlta = new JButton("ALTA");
            botonAlta.setBackground(new Color(0xC0DDB8));
            botonAlta.setBounds(200, 370, 130, 32);
            botonAlta.setBorder(new LineBorder(new Color(150, 173, 144), 2));
            botonAlta.addMouseListener(listenerMouse);
            add(botonAlta);

            botonAtras = new JButton("ATRAS");
            botonAtras.setBackground(new Color(0xFDFDFD));
            botonAtras.setBounds(30, 500, 130, 32);
            botonAtras.addMouseListener(listenerMouse2);
            add(botonAtras);

            labelError = new JLabel("Contrasenas incorrectas");
            labelError.setFont(new Font("Consolas", Font.ITALIC, 10));
            labelError.setForeground(new Color(255,0,0));
            labelError.setBounds(200, 450, 200,32);
            labelError.setVisible(false);
            this.add(labelError);
        }
    public void volver(MouseEvent e) {
        // ELIMINAMOS THIS PanelAlta
        framePadre.remove(PanelAlta.this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelOpciones panelOpciones = new PanelOpciones(framePadre);
        framePadre.add(panelOpciones);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }
}
