package principal;

import dao.MultimediaDAO;
import modelo.Multimedia;

public class Principal {

    public static void main(String[] args) {

        Multimedia multimedia = new Multimedia();

        multimedia.setNombreMultimedia("Evento SRAAV");
        multimedia.setTipoMultimedia("Video");
        multimedia.setDuracion("05:20");
        multimedia.setFechaRegistro("2026-06-02");

        MultimediaDAO multimediaDAO = new MultimediaDAO();

        multimediaDAO.insertarMultimedia(multimedia);
    }
}