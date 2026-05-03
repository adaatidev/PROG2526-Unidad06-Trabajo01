package paciente;

/**
 * Excepción personalizada para validar que el teléfono tenga exactamente 9
 * dígitos.
 */
public class TelefonoInvalidoException extends Exception {
	private static final long serialVersionUID = 1L;

	public TelefonoInvalidoException(String mensaje) {
		super(mensaje);
	}
}
