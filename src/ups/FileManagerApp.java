package ups;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileManagerApp extends JFrame {

    private JTextArea Area;
    private JFileChooser selectorArchivos;

    public FileManagerApp() {
        setTitle("Gestor de Archivos Binarios");
        setSize(500, 400);
        this.addWindowListener(new WindowAdapter() {
        	@Override
        	public void windowClosing(WindowEvent e) {
        		System.exit(0);
        		
        	}
		});
        setLayout(new BorderLayout());

        // Crear componentes
        selectorArchivos = new JFileChooser();
        Area = new JTextArea();
        Area.setEditable(false);

        // Crear panel para botones
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton createButton = new JButton("Crear Archivo");
        JButton deleteButton = new JButton("Eliminar Archivo");
        JButton readButton = new JButton("Leer Archivo");

        buttonPanel.add(createButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(readButton);

        // Añadir botones y área de texto a la ventana
        add(buttonPanel, BorderLayout.NORTH);
        add(new JScrollPane(Area), BorderLayout.CENTER);

        // Manejar eventos de botones
        createButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                createFile();
            }
        });

        deleteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteFile();
            }
        });

        readButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                readFile();
            }
        });
    }

    private void createFile() {
        int result = selectorArchivos.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = selectorArchivos.getSelectedFile();
            try (FileOutputStream fos = new FileOutputStream(file)) {
                byte[] data = "Datos binarios de ejemplo".getBytes();
                fos.write(data);
                JOptionPane.showMessageDialog(this, "Archivo creado: " + file.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error al crear el archivo: " + e.getMessage(),
                		"Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void deleteFile() {
        int result =selectorArchivos.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = selectorArchivos.getSelectedFile();
            if (file.delete()) {
                JOptionPane.showMessageDialog(this, "Archivo eliminado: " + file.getAbsolutePath());
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar el archivo",
                		"Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void readFile() {
        int result = selectorArchivos.showOpenDialog(this);
        if (result == selectorArchivos.APPROVE_OPTION) {
            File file = selectorArchivos.getSelectedFile();
            try {
                byte[] data = Files.readAllBytes(Paths.get(file.getAbsolutePath()));
                Area.setText(new String(data));
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error al leer el archivo: " + e.getMessage(), "Error",
                		JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FileManagerApp app = new FileManagerApp();
            app.setVisible(true);
        });
    }
}

