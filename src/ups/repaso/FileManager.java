package ups.repaso;

import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Frame;
import java.awt.Panel;
import java.awt.TextArea;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;

public class FileManager {
    public static void main(String[] args) {
        Frame ventana = new Frame("Selector Archivos Binarios");
        ventana.setSize(800, 800);
        ventana.setVisible(true);
        ventana.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        Panel botonPanel = new Panel();
        Button btnCrear = new Button("Crear Archivo");
        Button btnEliminar = new Button("Eliminar Archivo");
        Button btnLeer = new Button("Leer Archivo");
        botonPanel.add(btnCrear);
        botonPanel.add(btnEliminar);
        botonPanel.add(btnLeer);

        TextArea area = new TextArea();
        JFileChooser archivoSelec = new JFileChooser();

        ventana.add(botonPanel, BorderLayout.NORTH);
        ventana.add(new JScrollPane(area), BorderLayout.CENTER);

        btnCrear.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resulta = archivoSelec.showSaveDialog(area);
                if (resulta == JFileChooser.APPROVE_OPTION) {
                    File archiv = archivoSelec.getSelectedFile();
                    try (FileOutputStream fos = new FileOutputStream(archiv)) {
                        byte[] data = "Datos Binarios Ejemplo".getBytes();
                        fos.write(data);
                        JOptionPane.showMessageDialog(area, "Archivo creado... " + archiv.getAbsolutePath());
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(area, "Error al crear el archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnEliminar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resulta = archivoSelec.showOpenDialog(area);
                if (resulta == JFileChooser.APPROVE_OPTION) {
                    File archiv = archivoSelec.getSelectedFile();
                    if (archiv.delete()) {
                        JOptionPane.showMessageDialog(area, "Archivo Eliminado... " + archiv.getAbsolutePath());
                    } else {
                        JOptionPane.showMessageDialog(area, "Error al eliminar el archivo", "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });

        btnLeer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int resulta = archivoSelec.showOpenDialog(area);
                if (resulta == JFileChooser.APPROVE_OPTION) {
                    File archiv = archivoSelec.getSelectedFile();
                    try {
                        byte[] data = Files.readAllBytes(Paths.get(archiv.getAbsolutePath()));
                        area.setText(new String(data));
                    } catch (IOException ex) {
                        JOptionPane.showMessageDialog(area, "No se puede leer el archivo: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                    }
                }
            }
        });
    }
}
