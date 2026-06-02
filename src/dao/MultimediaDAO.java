package dao;

import conexion.ConexionBD;
import modelo.Multimedia;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class MultimediaDAO {

    ConexionBD conexionBD = new ConexionBD();

    public void insertarMultimedia(Multimedia multimedia) {

        String consulta = "INSERT INTO multimedia(nombreMultimedia, tipoMultimedia, duracion, fechaRegistro) VALUES (?, ?, ?, ?)";

        try {

            Connection conexion = conexionBD.conectar();

            PreparedStatement ps = conexion.prepareStatement(consulta);

            ps.setString(1, multimedia.getNombreMultimedia());
            ps.setString(2, multimedia.getTipoMultimedia());
            ps.setString(3, multimedia.getDuracion());
            ps.setString(4, multimedia.getFechaRegistro());

            ps.executeUpdate();

            System.out.println("Registro insertado correctamente");

        } catch (Exception e) {

            System.out.println("Error: " + e.getMessage());
        }
    }
}