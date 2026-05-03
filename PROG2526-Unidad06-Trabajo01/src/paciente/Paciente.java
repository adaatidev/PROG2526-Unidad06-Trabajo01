package paciente;

import java.util.Objects;

/**
 * Representa un paciente del centro de salud. Implementa Comparable para
 * mantener el orden por nombre y teléfono.
 */
public class Paciente implements Comparable<Paciente> {
	private String nombre;
	private String direccion;
	private String telefono;
	private boolean enBaja;

	/**
	 * Constructor de Paciente.
	 * 
	 * @param nombre    Nombre completo
	 * @param direccion Dirección de residencia
	 * @param telefono  Número de 9 dígitos
	 * @param enBaja    Estado de baja médica
	 * @throws TelefonoInvalidoException Si el teléfono no tiene 9 dígitos numéricos
	 */
	public Paciente(String nombre, String direccion, String telefono, boolean enBaja) throws TelefonoInvalidoException {
		this.nombre = nombre;
		this.direccion = direccion;
		setTelefono(telefono);
		this.enBaja = enBaja;
	}

	public String getNombre() {
		return nombre;
	}

	public String getTelefono() {
		return telefono;
	}

	public String getDireccion() {
		return direccion;
	}

	public boolean isEnBaja() {
		return enBaja;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public void setEnBaja(boolean enBaja) {
		this.enBaja = enBaja;
	}

	public void setTelefono(String telefono) throws TelefonoInvalidoException {
		if (telefono == null || !telefono.matches("\\d{9}")) {
			throw new TelefonoInvalidoException("El teléfono debe tener exactamente 9 dígitos.");
		}
		this.telefono = telefono;
	}

	@Override
	public String toString() {
		return "Nombre: " + nombre + "\n" + "Dirección: " + direccion + "\n" + "Teléfono: " + telefono + "\n" + "Baja: "
				+ (enBaja ? "Sí" : "No");
	}

	/**
	 * Formato para persistencia en fichero
	 */
	public String toFileLine() {
		return nombre + ";" + direccion + ";" + telefono + ";" + enBaja;
	}

	@Override
	public int compareTo(Paciente otro) {
		int res = this.nombre.compareToIgnoreCase(otro.nombre);
		if (res == 0) {
			res = this.telefono.compareTo(otro.telefono);
		}
		return res;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Paciente paciente = (Paciente) o;
		return Objects.equals(nombre, paciente.nombre) && Objects.equals(telefono, paciente.telefono);
	}

}
