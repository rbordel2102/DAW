package com.es.proyectoGestionUsers.ui.panels;
import com.es.proyectoGestionUsers.model.User;
import com.es.proyectoGestionUsers.services.impl.ServiceLogger;
import com.es.proyectoGestionUsers.services.impl.ServiceUser;
import com.es.proyectoGestionUsers.ui.frames.FrameLogin;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;

public class PanelConsulta extends JPanel {
    private FrameLogin framePadre;
    PanelLogin p = new PanelLogin(framePadre);
    private JTextField usuario;
    private JLabel botonUsuario, labelError;
    private JButton botonConsultar, botonAtras;
    private JTextArea resultadoArea;
    private ServiceUser serviceUser = new ServiceUser();
    private ServiceLogger serviceLogger = new ServiceLogger();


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
            User user = new User(usuario.getText(),"","",false);
            if(serviceUser.checkUser(user)) {
                serviceLogger.loggerConsultar(user,true);
                String resultado = serviceUser.consultaUsuario(user);
                resultadoArea.setText(resultado);

            } else {
                labelError.setVisible(true);
                serviceLogger.loggerConsultar(user,false);
            }
        }
    };


        public PanelConsulta(FrameLogin framePadre) {

            this.framePadre = framePadre;
            this.setBackground(new Color(0xDFDCDC));
            this.setLayout(null);

            botonUsuario = new JLabel("id usuario: ");
            botonUsuario.setBounds(200,100,100,25);
            add(botonUsuario);


            usuario = new JTextField();
            usuario.setBounds(280, 100, 100, 25);
            add(usuario);

            botonConsultar = new JButton("CONSULTAR");
            botonConsultar.setBounds(240, 150, 100, 25);
            botonConsultar.setBackground(new Color(0xADA590));
            botonConsultar.setBorder(new LineBorder(new Color(173, 165, 144), 2));
            botonConsultar.addMouseListener(listenerMouse2);
            add(botonConsultar);

            resultadoArea = new JTextArea(20, 20);
            resultadoArea.setBounds(175, 200, 240, 240);
            resultadoArea.setBorder(new LineBorder(new Color(0, 0, 0), 2));
            add(resultadoArea);

            botonAtras = new JButton("ATRAS");
            botonAtras.setBackground(new Color(0xFDFDFD));
            botonAtras.setBounds(30, 500, 130, 32);
            botonAtras.addMouseListener(listenerMouse);
            add(botonAtras);

            labelError = new JLabel("Usuario inexistente");
            labelError.setFont(new Font("Consolas", Font.ITALIC, 10));
            labelError.setForeground(new Color(255,0,0));
            labelError.setBounds(230, 450, 200,32);
            labelError.setVisible(false);
            this.add(labelError);


        }


    public void volver(MouseEvent e) {
        // ELIMINAMOS THIS PanelBaja
        framePadre.remove(PanelConsulta.this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelOpciones panelOpciones = new PanelOpciones(framePadre);
        framePadre.add(panelOpciones);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }

}
