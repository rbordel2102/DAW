package com.es.proyectoGestionUsers.ui.panels;

import com.es.proyectoGestionUsers.ui.frames.FrameLogin;

import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;
import java.awt.event.*;

public class PanelOpciones extends JPanel {

    private FrameLogin framePadre;
    private JButton botonAlta, botonBaja, botonModificar, botonConsultar, botonAtras;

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
            panelOpciones(e);
        }
    };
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
            panelBaja(e);
        }
    };

    MouseListener listenerMouse4 = new MouseAdapter() {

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
            panelAlta(e);
        }
    };

    MouseListener listenerMouse5 = new MouseAdapter() {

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
            panelModificar(e);
        }
    };


    public PanelOpciones(FrameLogin framePadre) {

        this.framePadre = framePadre;
        this.setBackground(new Color(0xDFDCDC));
        this.setLayout(null);

        setBackground(new Color(0xDFDCDC));

        botonAlta = new JButton("ALTA");
        botonAlta.setBackground(new Color(0xC0DDB8));
        botonAlta.setBounds(200, 100, 130, 32);
        botonAlta.addMouseListener(listenerMouse4);
        add(botonAlta);

        botonBaja = new JButton("BAJA");
        botonBaja.setBackground(new Color(0xEA8484));
        botonBaja.setBounds(200, 200, 130, 32);
        botonBaja.addMouseListener(listenerMouse3);
        add(botonBaja);

        botonModificar = new JButton("MODIFICAR");
        botonModificar.setBackground(new Color(0xD8B969));
        botonModificar.setBounds(200, 300, 130, 32);
        botonModificar.addMouseListener(listenerMouse5);
        add(botonModificar);

        botonConsultar = new JButton("CONSULTAR");
        botonConsultar.setBackground(new Color(0x69B0D8));
        botonConsultar.setBounds(200, 400, 130, 32);
        botonConsultar.addMouseListener(listenerMouse2);
        add(botonConsultar);

        botonAtras = new JButton("ATRAS");
        botonAtras.setBackground(new Color(0xFDFDFD));
        botonAtras.setBounds(30, 500, 130, 32);
        botonAtras.addMouseListener(listenerMouse);
        add(botonAtras);

    }


        public void volver(MouseEvent e) {
            // ELIMINAMOS THIS PanelOpciones
            framePadre.remove(PanelOpciones.this);

            // AÑADIMOS UN PANEL LOGIN AL FRAME
            PanelLogin panelLogin = new PanelLogin(framePadre);
            framePadre.add(panelLogin);

            // ULTIMO: REPINTAR EL FRAME
            framePadre.repaint();
            framePadre.revalidate();
        }
    public void panelOpciones(MouseEvent e) {
        // ELIMINAMOS THIS PanelOpciones
        framePadre.remove(this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelConsulta panelConsulta = new PanelConsulta(framePadre);
        framePadre.add(panelConsulta);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }

    public void panelBaja(MouseEvent e) {
        // ELIMINAMOS THIS PanelOpciones
        framePadre.remove(this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelBaja panelBaja = new PanelBaja(framePadre);
        framePadre.add(panelBaja);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }

    public void panelAlta(MouseEvent e) {
        // ELIMINAMOS THIS PanelOpciones
        framePadre.remove(this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelAlta panelAlta = new PanelAlta(framePadre);
        framePadre.add(panelAlta);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }

    public void panelModificar(MouseEvent e) {
        // ELIMINAMOS THIS PanelOpciones
        framePadre.remove(this);

        // AÑADIMOS UN PANEL LOGIN AL FRAME
        PanelModificar panelModificar = new PanelModificar(framePadre);
        framePadre.add(panelModificar);

        // ULTIMO: REPINTAR EL FRAME
        framePadre.repaint();
        framePadre.revalidate();
    }


}
