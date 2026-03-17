package ups;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class FileManagerConsole {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("Gestor de Archivos Binarios");
            System.out.println("1. Crear Archivo");
            System.out.println("2. Eliminar Archivo");
            System.out.println("3. Leer Archivo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            int option = scanner.nextInt();
            scanner.nextLine();  // Consume la nueva línea después de la opción

            switch (option) {
                case 1 -> createFile();
                case 2 -> deleteFile();
                case 3 -> readFile();
                case 4 -> {
                    System.out.println("Saliendo...");
                    return;
                }
                default -> System.out.println("Opción no válida. Intente de nuevo.");
            }
        }
    }

    private static void createFile() {
        System.out.print("Ingrese el nombre del archivo (incluya la extensión .bin): ");
        String fileName = scanner.nextLine();

        try (FileOutputStream fos = new FileOutputStream(fileName)) {
            fos.write("Datos binarios de ejemplo".getBytes());
            System.out.println("Archivo creado: " + fileName);
        } catch (IOException e) {
            System.out.println("Error al crear el archivo: " + e.getMessage());
        }
    }

    private static void deleteFile() {
        System.out.print("Ingrese el nombre del archivo a eliminar (incluya la extensión .bin): ");
        String fileName = scanner.nextLine();

        if (new File(fileName).delete()) {
            System.out.println("Archivo eliminado: " + fileName);
        } else {
            System.out.println("Error al eliminar el archivo o el archivo no existe.");
        }
    }

    private static void readFile() {
        System.out.print("Ingrese el nombre del archivo a leer (incluya la extensión .bin): ");
        String fileName = scanner.nextLine();

        try {
            System.out.println("Contenido del archivo:");
            System.out.println(new String(Files.readAllBytes(Paths.get(fileName))));
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}
