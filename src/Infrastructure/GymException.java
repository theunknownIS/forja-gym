package Infrastructure;

/** Error con un mensaje que el usuario sí puede entender. La causa técnica va adentro. */
public class GymException extends Exception {

    public GymException(String mensaje) {
        super(mensaje);
    }

    public GymException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}