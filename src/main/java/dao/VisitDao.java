package dao;


import interfaces.IVisit;
import models.Visit;
import util.Conexion;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import static org.postgresql.jdbc.EscapedFunctions.INSERT;

public class VisitDao implements IVisit {
    @Override
    public void agregar(Visit visita) {
        try{
            String sql = "INSERT INTO visit (visitor_name, visitor_document, visitor_email, host_name, reason) VALUES  (?,?,?,?,?)";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            ps.setString(1, visita.getVisitorName());
            ps.setString(2, visita.getVisitorDocument());
            ps.setString(3, visita.getVisitorEmail());
            ps.setString(4, visita.getHostname());
            ps.setString(5, visita.getReason());
            ps.executeUpdate();
            ps.close();
            System.out.println("Visita registrada exitosamente.");

        }catch(SQLException e){
            System.out.println("Error al registrar la visita: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<Visit> obtenerVisitas() {
        ArrayList<Visit> visitas = new ArrayList<>();

        try{
            String sql = "SELECT * FROM visit";
            PreparedStatement ps = Conexion.getConnection().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Visit visita = new Visit();

                visita.setVisitorName(rs.getString("visitor_name"));
                visita.setVisitorDocument(rs.getString("visitor_document"));
                visita.setVisitorEmail(rs.getString("visitor_email"));
                visita.setHostname(rs.getString("host_name"));
                visita.setReason(rs.getString("reason"));

                visitas.add(visita);
            }
        }catch (SQLException e){
            System.out.println("Error al obtener las visitas: " + e.getMessage());
        }
        return visitas;
    }
}
