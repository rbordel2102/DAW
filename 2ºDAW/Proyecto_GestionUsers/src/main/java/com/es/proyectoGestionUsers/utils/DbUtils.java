package com.es.proyectoGestionUsers.utils;

public class DbUtils {
        public static final String DB_NAME="dbapp";
        public static final String USER="root";
        public static final String PASS="";

        public static String QUERY_LOGIN = "SELECT * FROM usuarios WHERE id = ? AND pass = ?";
        public static String QUERY_CHECK_USER = "SELECT * FROM usuarios WHERE id = ?";
        public static String QUERY_INSERT_USER = "INSERT INTO usuarios VALUES (?,?,?,?)";
        public static String QUERY_UPDATE_USUARIOS = "UPDATE usuarios SET id = ?, nombre = ?, pass = ?, isAdmin = ? WHERE id = ?";
        public static String QUERY_DELETE_USER = "DELETE FROM usuarios WHERE id = ?";
    }
