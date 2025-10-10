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


public class PanelLogin extends JPanel {
    private JTextField user;
    private JTextField pass;
    private  JLabel labelError;
    private JButton bLogin;
    private JButton bAlta;

    // Este es el FramePadre de este panel
    private FrameLogin framePadre;
    private ServiceLogger serviceLogger = new ServiceLogger();


    private ServiceUser serviceUser = new ServiceUser();

    private MouseListener listenerMouseCambiarAspecto = new MouseAdapter() {
        @Override
        public void mouseEntered(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBackground(new Color(135, 206, 250)); // Fondo azul claro
        }

        @Override
        public void mouseExited(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBackground(new Color(208, 223, 232)); // Fondo azul medio
        }

        @Override
        public void mousePressed(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBorder(new LineBorder(new Color(50, 50, 50), 3));
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            JButton b = (JButton) e.getSource();
            b.setBorder(new LineBorder(new Color(0,0,0), 2));
        }
    };

    private MouseListener listenerMouseLogin = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            User user2 = new User(user.getText(),"",pass.getText(),false);
            // Comprueba si el usuario ha introducido correctamente sus credenciales
            if (serviceUser.login(user2)) {
                // Si se han introducido correctamente, se procede a cargar el panelOpciones
                serviceLogger.loggerLogin(user2,true);
                cargarPanelOpciones();
            } else {
                labelError.setVisible(true);
                serviceLogger.loggerLogin(user2,false);
            }
        }
    };

    private MouseListener listenerMouseAlta = new MouseAdapter() {
        @Override
        public void mouseClicked(MouseEvent e) {
            cargarPanelAlta();
        }
    };


    public PanelLogin(FrameLogin framePadre) {

        // Vinculamos this.framePadre con el framePadre que viene por parámetros -> Este framePadre es la instancia de la clase FrameLogin
        this.framePadre = framePadre;
        this.setBackground(new Color(0xDFDCDC));
        this.setLayout(null);

        JLabel usuario = new JLabel("id usuario: ");
        usuario.setLocation(new Point(200, 135));
        usuario.setSize(new Dimension(152, 32));
        // usuario.setFont(new Font("Consolas", Font.BOLD, 22));
        this.add(usuario);

        user = new JTextField();
        user.setLocation(new Point(280, 135));
        user.setSize(new Dimension(152, 32));
        this.add(user);

        JLabel passwd = new JLabel("password: ");
        passwd.setLocation(new Point(200, 200));
        passwd.setSize(new Dimension(152, 32));
        this.add(passwd);

        pass = new JPasswordField();
        pass.setLocation(new Point(280, 200));
        pass.setSize(new Dimension(152, 32));
        this.add(pass);

        bLogin = new JButton("LOGIN");
        bLogin.setLocation(new Point(120, 321));
        bLogin.setSize(new Dimension(152, 32));
        bLogin.setBackground(new Color(202, 208, 238)); // Fondo azul medio
        bLogin.setBorder(new LineBorder(new Color(202, 208, 238), 2));
        bLogin.addMouseListener(listenerMouseLogin);
        bLogin.addMouseListener(listenerMouseCambiarAspecto);
        this.add(bLogin);


        bAlta = new JButton("ALTA");
        bAlta.setLocation(new Point(320, 321));
        bAlta.setSize(new Dimension(152, 32));
        bAlta.setBackground(new Color(150, 173, 144));
        bAlta.setBorder(new LineBorder(new Color(150, 173, 144), 2));
        // Añadimos el mouseListener
        bAlta.addMouseListener(listenerMouseAlta);
        this.add(bAlta);

        labelError = new JLabel("Usuario o contrasena incorrectos");
        labelError.setFont(new Font("Consolas", Font.ITALIC, 10));
        labelError.setForeground(new Color(255,0,0));
        labelError.setBounds(230, 250, 200,32);
        labelError.setVisible(false);
        this.add(labelError);

    }

    private void cargarPanelAlta() {
        // ELIMINAMOS THIS PanelLogin
        framePadre.remove(this);

        // AÑADIMOS UN PANEL ALTA AL ¡¡¡FRAME!!!
        PanelAltaLogin panelAltaLogin = new PanelAltaLogin(framePadre);
        framePadre.add(panelAltaLogin);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();

    }

    private void cargarPanelOpciones() {
        // ELIMINAMOS THIS PanelLogin
        framePadre.remove(this);

        // AÑADIMOS UN PANEL OPCIONES AL ¡¡¡FRAME!!!
        PanelOpciones panelOpciones = new PanelOpciones(framePadre);
        framePadre.add(panelOpciones);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }

}
