package run;

import java.sql.SQLException;

import dao.VisitDao;
import models.Visit;
import util.Conexion;
import util.Conexion;

import java.sql.Connection;

public class Main {
     public static void main(String[] args) {

         Visit visita = new Visit("Anthony lacayo", "123", "lacayogmail.com", "DGarcia", "Consulta");

         VisitDao dao = new VisitDao();

         dao.agregar(visita);

         for(Visit v : dao.obtenerVisitas()){
             System.out.println("Nombre: " + v.getVisitorName());
             System.out.println("Documento: " + v.getVisitorDocument());
             System.out.println("Email: " + v.getVisitorEmail());
             System.out.println("Anfitrion: " + v.getHostname());
             System.out.println("Motivo: " + v.getReason());
             System.out.println("-------------------------");
         }
     }

}