package util;

import java.sql.SQLException;
import java.sql.Connection;
import java.sql.DriverManager;

     public class Conexion {

        private final static String URL = "jdbc:postgresql://localhost:5432/Registro de Ventas";
        private final static  String USER = "postgres";
        private final static  String PW = "12345678";


        public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PW);}
    }


