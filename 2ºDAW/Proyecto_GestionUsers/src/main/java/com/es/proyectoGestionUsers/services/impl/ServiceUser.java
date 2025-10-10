package com.es.proyectoGestionUsers.services.impl;

import com.es.proyectoGestionUsers.model.ConectarBD;
import com.es.proyectoGestionUsers.model.User;
import com.es.proyectoGestionUsers.utils.DbUtils;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ServiceUser {

    // ATRIBUTOS
    private ArrayList<User> users; // Contiene todos los registros del fichero users.txt
    private GestionFicheroUser gestionUser; // gestion es un objeto para poder llamar a los métodos de GestionFicheroUser
    private ServiceLogger logger;

    private String ruta = "src/main/resources/users/users.txt";

    public ServiceUser() {
        this.users = new ArrayList<>();
        this.gestionUser = new GestionFicheroUser();
        leerFicheroUsers();
        this.logger = new ServiceLogger();
    }
    public String consultaUsuario (User user) {
        String resultado = "Usuario no encontrado";
        try {
            ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
            conectarBD.realizarConexion();
            try (PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_CHECK_USER)) {
                pst.setString(1, user.getId());
                ResultSet rs = pst.executeQuery();
                if (rs.next()) {
                    String id = rs.getString("id");
                    String nombre = rs.getString("nombre");
                    String pass = rs.getString("pass");
                    boolean isAdmin = rs.getBoolean("isAdmin");
                    resultado =  id + "\n"  + nombre + "\n" + pass + "\n" + isAdmin;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return resultado;
    }
public boolean login (User user) {
    ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
    conectarBD.realizarConexion();
    try {
        PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_LOGIN);
        pst.setString(1, user.getId());
        pst.setString(2, user.getPass());
        ResultSet rs = pst.executeQuery();

        if (rs.next()) {
            System.out.println("Has iniciado sesión correctamente");
            return true;

        } else {
            System.out.println("Error al iniciar sesión");
            return false;
        }

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
    }
}

    public boolean checkUser (User user) {
        ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
        conectarBD.realizarConexion();
        try {
            PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_CHECK_USER);
            pst.setString(1, user.getId());
            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                System.out.println("El usuario existe");
                return true;

            } else {
                System.out.println("El usuario no existe");
                return false;
            }



        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public void insertarUsuario(User user) {
        ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
        conectarBD.realizarConexion();

        try {
            PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_INSERT_USER);
            pst.setString(1, user.getId());
            pst.setString(2, user.getName());
            pst.setString(3, user.getPass());
            pst.setBoolean(4, user.isAdmin());
            pst.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void modificacionUsuario(User user) {
        ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
        conectarBD.realizarConexion();

        try {
            PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_UPDATE_USUARIOS);
            pst.setString(1, user.getId());
            pst.setString(2, user.getName());
            pst.setString(3, user.getPass());
            pst.setBoolean(4, user.isAdmin());
            pst.setString(5, user.getId());


            pst.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void bajaUser(User user) {
        ConectarBD conectarBD = new ConectarBD(DbUtils.USER, DbUtils.PASS, DbUtils.DB_NAME);
        conectarBD.realizarConexion();

        try {
            PreparedStatement pst = conectarBD.obtenerConexion().prepareStatement(DbUtils.QUERY_DELETE_USER);
            pst.setString(1, user.getId());
            pst.executeUpdate();


        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void leerFicheroUsers() {
        this.users = gestionUser.leerFichero(this.ruta);
    }



}
