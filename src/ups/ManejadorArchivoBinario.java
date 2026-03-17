package ups;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.RandomAccess;

public class ManejadorArchivoBinario {
	public ManejadorArchivoBinario(){
		guardarAleatorio();
		
	}
	public void guardarAleatorio() {
		try {
			String ruta="C:\\Users\\LENOVO\\Documents\\archivoRandomC.dat";
			RandomAccessFile archivoEscritura;
			archivoEscritura=new RandomAccessFile(ruta, "rw");
			archivoEscritura.writeInt(80);     //4 bytes:0 al 3 
			archivoEscritura.writeDouble(90.1);     //8 bytes:4 al 11
			archivoEscritura.writeDouble(100.2);   //8 bytes: 12 al 19
			archivoEscritura.writeInt(120);     //4 bytes: 20 al 23
			
			//Añadir String al archivo binario
			archivoEscritura.writeUTF("Hola Mundo");	
			archivoEscritura.writeUTF("Me llamo vivi");
			archivoEscritura.writeUTF("Me llamo vivì");
			archivoEscritura.writeUTF("Me llamo vivì*");
			archivoEscritura.writeUTF("Me llamo vivi*");
			    
			archivoEscritura.writeInt(84);   //4 bytes
			
			archivoEscritura.close();			
		}
		catch(FileNotFoundException e) {
			System.out.println("Ruta de acceso al archivo no encontrada");			
		}
		catch(IOException e1) {
			System.out.println("Error I/O");
		}
		catch(Exception e) {
			System.out.println("Error general");
		}
	}
}
