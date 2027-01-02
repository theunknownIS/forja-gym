package Prueba;

import BusinessLogic.PlanBL;
import DataAccess.DTO.PlanDTO;

/** Prueba el módulo sin ventanas: si esto funciona, el panel solo tiene que mostrarlo. */
public class PruebaPlan {
    public static void main(String[] args) throws Exception {
        Revisar.empezarLimpio();
        PlanBL planBL = new PlanBL();

        Revisar.que("hay 4 planes iniciales", planBL.listar().size() == 4);
        planBL.guardar(new PlanDTO(null, "Estudiante", 30, 22.50, "A"));
        Revisar.que("se agregó el plan Estudiante", planBL.listar().size() == 5);

        PlanDTO mensual = planBL.buscar(2);
        mensual.setPrecio(35);
        planBL.guardar(mensual);
        Revisar.que("cambió el precio del plan Mensual", planBL.buscar(2).getPrecio() == 35);

        planBL.eliminar(1);
        Revisar.que("el plan eliminado ya no aparece", planBL.listar().size() == 4);

        Revisar.rechaza("nombre vacío", () -> planBL.guardar(new PlanDTO(null, "  ", 30, 10, "A")));
        Revisar.rechaza("duración 0", () -> planBL.guardar(new PlanDTO(null, "Malo", 0, 10, "A")));
        Revisar.rechaza("nombre repetido", () -> planBL.guardar(new PlanDTO(null, "Anual", 30, 10, "A")));
    }
}