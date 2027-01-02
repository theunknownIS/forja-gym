package Prueba;

import java.time.LocalDate;

import DataAccess.DAO.MembresiaDAO;
import DataAccess.DTO.MembresiaDTO;
import DataAccess.DTO.PagoDTO;

/** Viernes: ¿MembresiaDAO guarda la venta completa o no guarda nada? */
public class PruebaMembresia {
    public static void main(String[] args) throws Exception {
        Revisar.empezarLimpio();
        MembresiaDAO membresiaDAO = new MembresiaDAO();
        LocalDate hoy = LocalDate.now();

        Revisar.que("la última de Ana vence en 79 días",
                    membresiaDAO.readUltima(1).getFechaFin().equals(hoy.plusDays(79)));
        Revisar.que("Diego nunca compró", membresiaDAO.readUltima(4) == null);

        MembresiaDTO m = new MembresiaDTO();
        m.setIdSocio(4);
        m.setIdPlan(2);
        m.setFechaInicio(hoy);
        m.setFechaFin(hoy.plusDays(29));
        PagoDTO pago = new PagoDTO();
        pago.setMonto(30);

        pago.setMetodo("Trueque");
        Revisar.rechaza("forma de pago inventada", () -> membresiaDAO.addConPago(m, pago));
        Revisar.que("y no quedó ninguna membresía a medias", membresiaDAO.readUltima(4) == null);

        pago.setMetodo("Efectivo");
        membresiaDAO.addConPago(m, pago);
        Revisar.que("con una forma válida sí se guarda", membresiaDAO.readUltima(4) != null);
        Revisar.que("la lista de vencimientos trae a los 4 socios", membresiaDAO.readVencimientos().size() == 4);
    }
}