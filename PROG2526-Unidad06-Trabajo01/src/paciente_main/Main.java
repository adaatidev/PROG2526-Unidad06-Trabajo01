package paciente_main;

import paciente.*;
import java.io.*;
import java.util.*;

public class Main {
	private static Scanner sc = new Scanner(System.in);

	// Constante para el fichero
	private static final String FICHERO = "pacientes.txt";

	// Creación de la lista de los pacientes
	private static TreeSet<Paciente> listaPacientes = new TreeSet<>();

	public static void main(String[] args) {
		int opcion = 0;

		cargarFichero();

		do {
			mostrarMenu();
			try {
				opcion = Integer.parseInt(sc.nextLine());
				switch (opcion) {
				case 1 -> añadirPaciente();
				case 2 -> buscarPaciente();
				case 3 -> listarPacientes();
				case 4 -> modificarPaciente();
				case 5 -> eliminarPaciente();
				case 6 -> guardarFichero();
				case 7 -> System.out.println("Saliendo del sistema...");
				default -> System.out.println("Opción no válida.");
				}
			} catch (NumberFormatException e) {
				System.out.println("Error: Introduce un número para el menú.");
			}
		} while (opcion != 7);

		System.out.println("Ha salido del sistema.");

	}

	/**
	 * Función que imprime las funciones del menú
	 */
	private static void mostrarMenu() {
		System.out.println("--- GESTIÓN CENTRO DE SALUD ---");
		System.out.println("1. Añadir paciente");
		System.out.println("2. Buscar paciente");
		System.out.println("3. Listar pacientes");
		System.out.println("4. Modificar paciente");
		System.out.println("5. Eliminar paciente");
		System.out.println("6. Guardar");
		System.out.println("7. Salir");
		System.out.print("> ");
	}

	/**
	 * Función que añade un paciente a la lista
	 */
	private static void añadirPaciente() {
		try {
			System.out.print("Nombre: ");
			String nom = sc.nextLine();
			System.out.print("Dirección: ");
			String dir = sc.nextLine();
			System.out.print("Teléfono (9 dígitos): ");
			String tel = sc.nextLine();
			System.out.print("¿Está de baja? (s/n): ");
			boolean baja = sc.nextLine().equalsIgnoreCase("s");

			Paciente p = new Paciente(nom, dir, tel, baja);
			if (listaPacientes.add(p)) {
				System.out.println("Paciente añadido.");
			} else {
				System.out.println("Error: Ya existe un paciente con ese nombre y teléfono.");
			}
		} catch (TelefonoInvalidoException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}

	/**
	 * Función que busca un paciente en la lista y muestra su información
	 */
	private static void buscarPaciente() {
		System.out.print("Nombre: ");
		String nom = sc.nextLine();
		System.out.print("Teléfono: ");
		String tel = sc.nextLine();

		Paciente auxiliar = encontrarPaciente(nom, tel);
		if (auxiliar != null) {
			System.out.println("\n" + auxiliar);
		} else {
			System.out.println("Paciente no encontrado.");
		}
	}

	/**
	 * Función que imprime por consola todos los pacientes
	 */
	private static void listarPacientes() {
		if (listaPacientes.isEmpty()) {
			System.out.println("No hay pacientes.");
			return;
		}
		for (Paciente p : listaPacientes) {
			System.out.println("---------------------------------------------------");
			System.out.println(p);
		}
		System.out.println("---------------------------------------------------");
	}

	/**
	 * Función que modifica un paciente introduciendo su nombre y su teléfono,
	 * utiliza la función de encontrarPaciente
	 */
	private static void modificarPaciente() {
		System.out.print("Nombre: ");
		String nom = sc.nextLine();
		System.out.print("Teléfono: ");
		String tel = sc.nextLine();

		Paciente p = encontrarPaciente(nom, tel);
		if (p == null) {
			System.out.println("El paciente indicado no existe.");
			return;
		}

		System.out.println("¿Qué desea modificar? (1. Dirección / 2. Estado Baja)");
		String sub = sc.nextLine();
		if (sub.equals("1")) {
			System.out.print("Nueva dirección: ");
			p.setDireccion(sc.nextLine());
			System.out.println("Modificado.");
		} else if (sub.equals("2")) {
			System.out.print("¿Está de baja? (s/n): ");
			p.setEnBaja(sc.nextLine().equalsIgnoreCase("s"));
			System.out.println("Modificado.");
		}
	}

	/**
	 * Función que elimina un paciente por su nombre y teléfono, usa la función
	 * encontrarPaciente
	 */
	private static void eliminarPaciente() {
		System.out.print("Nombre: ");
		String nom = sc.nextLine();
		System.out.print("Teléfono: ");
		String tel = sc.nextLine();

		Paciente p = encontrarPaciente(nom, tel);
		if (p != null && listaPacientes.remove(p)) {
			System.out.println("Paciente eliminado.");
		} else {
			System.out.println("No se encontró el paciente.");
		}
	}

	// Método auxiliar para buscar en el TreeSet
	private static Paciente encontrarPaciente(String nombre, String telefono) {
		for (Paciente p : listaPacientes) {
			if (p.getNombre().equalsIgnoreCase(nombre) && p.getTelefono().equals(telefono)) {
				return p;
			}
		}
		return null;
	}

	/**
	 * Función para cargar el fichero
	 */
	private static void cargarFichero() {
		File f = new File(FICHERO);
		if (!f.exists())
			return;

		try (BufferedReader br = new BufferedReader(new FileReader(f))) {
			String linea;
			while ((linea = br.readLine()) != null) {
				String[] partes = linea.split(";");
				if (partes.length == 4) {
					try {
						Paciente p = new Paciente(partes[0], partes[1], partes[2], Boolean.parseBoolean(partes[3]));
						listaPacientes.add(p);
					} catch (TelefonoInvalidoException ignored) {
					}
				}
			}
		} catch (IOException e) {
			System.out.println("Error al cargar datos.");
		}
	}

	/**
	 * Función para guardar el fichero
	 */
	private static void guardarFichero() {
		try (BufferedWriter bw = new BufferedWriter(new FileWriter(FICHERO))) {
			for (Paciente p : listaPacientes) {
				bw.write(p.toFileLine());
				bw.newLine();
			}
			System.out.println("Datos guardados con éxito.");
		} catch (IOException e) {
			System.out.println("Error al guardar en fichero.");
		}
	}
}
