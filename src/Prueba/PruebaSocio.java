package Prueba;

import DataAccess.DAO.SocioDAO;
import DataAccess.DTO.SocioDTO;

/** Viernes: ¿SocioDAO lee y guarda? */
public class PruebaSocio {
    public static void main(String[] args) throws Exception {
        Revisar.empezarLimpio();
        SocioDAO socioDAO = new SocioDAO();

        Revisar.que("hay 4 socios iniciales", socioDAO.readAll().size() == 4);
        Revisar.que("la cédula 1700001017 es de Ana Torres",
                    socioDAO.readByCedula("1700001017").getNombreCompleto().equals("Ana Torres"));
        Revisar.que("una cédula que no existe devuelve null", socioDAO.readByCedula("0000000000") == null);

        SocioDTO eva = new SocioDTO();
        eva.setCedula("1700005059");
        eva.setNombre("Eva");
        eva.setApellido("Luna");
        socioDAO.add(eva);
        Revisar.que("se agregó Eva", socioDAO.readAll().size() == 5);
        Revisar.rechaza("cédula repetida", () -> socioDAO.add(eva));

        socioDAO.delete(1);
        Revisar.que("Ana ya no aparece en la lista", socioDAO.readAll().size() == 4);
        Revisar.que("pero sigue en la base con Estado X", socioDAO.read(1).getEstado().equals("X"));
    }
}