package com.es.proyectoGestionUsers.model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConectarBD{
        private  String user, pass, dbname, url;
        private Connection connection;

        public ConectarBD(String user, String pass, String dbname) {
            this.user = user;
            this.pass = pass;
            this.dbname = dbname;
            this.url = "jdbc:mysql://localhost:3306/"+this.dbname+"?user="+this.user+"&password="+this.pass;

        }

        public void realizarConexion(){
            try{
                if(this.connection == null) {
                    this.connection = DriverManager.getConnection(this.url);
                }
            }catch (SQLException e) {
                e.printStackTrace();
            }
        }

        public void realizarDesconexion() {
            try{
                if(this.connection != null) {
                    this.connection.close();
                }
            }catch (SQLException e) {
                e.printStackTrace();
            }
        }

        public Connection obtenerConexion() {
            return this.connection;
        }
    }
    
