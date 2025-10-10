package com.es.proyectoGestionUsers.ui.panels;

import com.es.proyectoGestionUsers.model.User;
import com.es.proyectoGestionUsers.services.impl.ServiceLogger;
import com.es.proyectoGestionUsers.services.impl.ServiceUser;
import com.es.proyectoGestionUsers.ui.frames.FrameLogin;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.border.LineBorder;

public class PanelBaja extends JPanel {
    private FrameLogin framePadre;
    private JButton botonConsultar, botonBaja, botonAtras;
    private JLabel botonIdUsuario, datos, botonIdUsuario2, botonNombre, botonPassword, botonIsAdmin, labelError;
    private JTextField IdUsuario, idUsuario2, nombre, password;
    private JComboBox isAdmin;
    private ServiceUser serviceUser = new ServiceUser();
    private ServiceLogger serviceLogger = new ServiceLogger();


    MouseListener listenerMouse3 = new MouseAdapter() {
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
            User user = new User(IdUsuario.getText(), "", "", false);
            if (idUsuario2.getText().isEmpty() && password.getText().isEmpty() && isAdmin.getAutoscrolls()) {
                serviceLogger.loggerBaja(user,false);
            } else {
                serviceLogger.loggerBaja(user,true);
                serviceUser.bajaUser(user);
            }
        }
    };
    private MouseListener listenerMouse2 = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {

            User user2 = new User(IdUsuario.getText(), "", "", false);

            if (serviceUser.checkUser(user2)) {
                String resultado = serviceUser.consultaUsuario(user2);
                String[] datosUsuario = resultado.split("\n");
                idUsuario2.setText(datosUsuario[0]);
                nombre.setText(datosUsuario[1]);
                password.setText(datosUsuario[2]);
                isAdmin.setSelectedItem(datosUsuario[3]);

            } else {
                labelError.setVisible(true);
            }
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
            volver(e);
        }
    };



    public PanelBaja(FrameLogin framePadre) {

        this.framePadre = framePadre;
        this.setBackground(new Color(0xDFDCDC));
        this.setLayout(null);



        botonIdUsuario = new JLabel("id usuario");
        botonIdUsuario.setLocation(new Point(175, 50));
        botonIdUsuario.setSize(new Dimension(152, 32));
        
        IdUsuario = new JTextField();
        IdUsuario.setLocation(new Point(280, 50));
        IdUsuario.setSize(new Dimension(152, 32));

        botonConsultar = new JButton("CONSULTAR");
        botonConsultar.setLocation(new Point(215, 100));
        botonConsultar.setSize(new Dimension(152, 32));
        botonConsultar.setBackground(new Color(0xADA590));
        botonConsultar.setBorder(new LineBorder(new Color(173, 165, 144), 2));
        botonConsultar.addMouseListener(listenerMouse2);

        datos = new JLabel("DATOS USER");
        datos.setFont(new Font("Arial", Font.BOLD, 16));
        datos.setSize(152,32);
        datos.setLocation(new Point(250,160));

        botonIdUsuario2 = new JLabel("id usuario");
        botonIdUsuario2.setLocation(new Point(175, 200));
        botonIdUsuario2.setSize(new Dimension(152, 32));

        idUsuario2 = new JTextField();
        idUsuario2.setLocation(new Point(280, 200));
        idUsuario2.setSize(new Dimension(152, 32));

        botonNombre = new JLabel("nombre usuario");
        botonNombre.setLocation(new Point(175, 250));
        botonNombre.setSize(new Dimension(152, 32));

        nombre = new JTextField();
        nombre.setLocation(new Point(280, 250));
        nombre.setSize(new Dimension(152, 32));

        botonPassword = new JLabel("password");
        botonPassword.setLocation(new Point(175, 300));
        botonPassword.setSize(new Dimension(152, 32));

        password = new JTextField();
        password.setLocation(new Point(280, 300));
        password.setSize(new Dimension(152, 32));

        botonIsAdmin = new JLabel("is Admin");
        botonIsAdmin.setLocation(new Point(175, 350));
        botonIsAdmin.setSize(new Dimension(152, 32));

        isAdmin = new JComboBox<String>();
        isAdmin.addItem("Si");
        isAdmin.addItem("No");
        isAdmin.setBounds(280, 350, 152, 32);

        botonBaja = new JButton("BAJA");
        botonBaja.setLocation(new Point(215, 400));
        botonBaja.setSize(new Dimension(152, 32));
        botonBaja.setBackground(new Color(0xAD9090));
        botonBaja.setBorder(new LineBorder(new Color(173, 144, 144), 2));
        botonBaja.addMouseListener(listenerMouse3);

        botonAtras = new JButton("ATRAS");
        botonAtras.setBackground(new Color(0xFDFDFD));
        botonAtras.setBounds(30, 500, 130, 32);
        botonAtras.addMouseListener(listenerMouse);

        labelError = new JLabel("El usuario introduccido no existe");
        labelError.setFont(new Font("Consolas", Font.ITALIC, 10));
        labelError.setForeground(new Color(255,0,0));
        labelError.setBounds(200, 450, 200,32);
        labelError.setVisible(false);

        add(botonIdUsuario);
        add(IdUsuario);
        add(botonConsultar);
        add(datos);
        add(botonIdUsuario2);
        add(idUsuario2);
        add(botonNombre);
        add(nombre);
        add(botonPassword);
        add(password);
        add(botonIsAdmin);
        add(isAdmin);
        add(botonBaja);
        add(botonAtras);
        add(labelError);

    }

        public void volver(MouseEvent e) {
            // ELIMINAMOS THIS PanelBaja
            framePadre.remove(PanelBaja.this);

            // AÑADIMOS UN PANEL LOGIN AL FRAME
            PanelOpciones panelOpciones = new PanelOpciones(framePadre);
            framePadre.add(panelOpciones);

            // ULTIMO: REPINTAR EL FRAME
            framePadre.repaint();
            framePadre.revalidate();
        }
}