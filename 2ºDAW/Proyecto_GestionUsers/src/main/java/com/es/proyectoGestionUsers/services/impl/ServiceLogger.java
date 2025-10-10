package com.es.proyectoGestionUsers.services.impl;

import com.es.proyectoGestionUsers.model.User;

import java.time.LocalDateTime;

public class ServiceLogger {
    private GestionFicheroLogger gestion;
    private String ruta = "src/main/resources/loggers/logs.txt";



    public ServiceLogger() {
        this.gestion = new GestionFicheroLogger();
    }

    public void loggerLogin(User user, Boolean truefalse) {
        String mensaje;
        user = new User(user.getId(), user.getName(), user.getPass(), user.isAdmin());
        LocalDateTime time = LocalDateTime.now();

        if (truefalse) {
            mensaje = "LOGIN - OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        } else {
            mensaje = "LOGIN - NO_OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        }
        anadirFicheroLogger(mensaje);
    }
    public void loggerAlta(User user, Boolean truefalse) {
        String mensaje;
        user = new User(user.getId(), user.getName(), user.getPass(), user.isAdmin());
        LocalDateTime time = LocalDateTime.now();

        if (truefalse) {
            mensaje = "ALTA - OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        } else {
            mensaje = "ALTA - NO_OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        }
        anadirFicheroLogger(mensaje);
    }

    public void loggerModificar(User user, Boolean truefalse) {
        String mensaje;
        user = new User(user.getId(), user.getName(), user.getPass(), user.isAdmin());
        LocalDateTime time = LocalDateTime.now();

        if (truefalse) {
            mensaje = "MODIFICAR - OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        } else {
            mensaje = "MODIFICAR - NO_OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        }
        anadirFicheroLogger(mensaje);
    }

    public void loggerBaja(User user, Boolean truefalse) {
        String mensaje;
        user = new User(user.getId(), user.getName(), user.getPass(), user.isAdmin());
        LocalDateTime time = LocalDateTime.now();

        if (truefalse) {
            mensaje = "BAJA - OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        } else {
            mensaje = "BAJA - NO_OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        }
        anadirFicheroLogger(mensaje);
    }

    public void loggerConsultar(User user, Boolean truefalse) {
        String mensaje;
        user = new User(user.getId(), user.getName(), user.getPass(), user.isAdmin());
        LocalDateTime time = LocalDateTime.now();

        if (truefalse) {
            mensaje = "CONSULTAR - OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        } else {
            mensaje = "CONSULTAR - NO_OK"+user.getName()+user.getId()+user.getPass()+user.isAdmin()+time.toString();
        }
        anadirFicheroLogger(mensaje);
    }
    public void anadirFicheroLogger(String mensaje) {
        this.gestion.anadirFichero(mensaje, this.ruta);
    }

}
