package repository;

import model.Tenis;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TenisRepository {

    // 1. Usamos la ruta del usuario del sistema (Ej: C:\Users\TuUsuario)
    private static final String USER_HOME = System.getProperty("user.home");

    // 2. Creamos una carpeta específica para tu app (el punto la hace oculta en algunos sistemas)
    private static final String APP_DIR = USER_HOME + File.separator + ".inventarioApp";

    // 3. Definimos la ruta absoluta del archivo
    private static final String FILE_PATH = APP_DIR + File.separator + "inventario_tenis.dat";

    private List<Tenis> inventario;

    public TenisRepository() {
        this.inventario = new ArrayList<>();
        crearDirectorioSiNoExiste(); // Nos aseguramos de que exista la carpeta
        cargarDatos(); // Lee el archivo al iniciar
    }

    public void agregar(Tenis tenis) {
        inventario.add(tenis);
        guardarDatos();
    }

    public List<Tenis> leerTodos() {
        return new ArrayList<>(inventario);
    }

    public Tenis buscarPorClave(int clave) {
        for (int i = 0; i < inventario.size(); i++) {
            Tenis t = inventario.get(i);
            if (t.getClave() == clave) {
                return t;
            }
        }
        return null;
    }

    public void actualizar(Tenis tenisActualizado) {
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getClave() == tenisActualizado.getClave()) {
                inventario.set(i, tenisActualizado);
                guardarDatos();
                return;
            }
        }
    }

    public boolean eliminar(int clave) {
        for (int i = 0; i < inventario.size(); i++) {
            if (inventario.get(i).getClave() == clave) {
                inventario.remove(i);
                guardarDatos();
                return true;
            }
        }
        return false;
    }

    // --- Métodos Privados para el Manejo del Archivo ---

    // NUEVO MÉTODO: Crea la carpeta si no existe
    private void crearDirectorioSiNoExiste() {
        File directorio = new File(APP_DIR);
        if (!directorio.exists()) {
            directorio.mkdirs(); // Crea la carpeta y subcarpetas necesarias
        }
    }

    private void guardarDatos() {
        try {
            crearDirectorioSiNoExiste(); // Precaución extra antes de guardar
            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(inventario);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.err.println("Error al guardar el inventario en el archivo: " + e.getMessage());
            // Opcional: imprimir el stacktrace para depurar si falla en el JAR
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void cargarDatos() {
        File archivo = new File(FILE_PATH);
        if (archivo.exists()) {
            try {
                FileInputStream fis = new FileInputStream(archivo);
                ObjectInputStream ois = new ObjectInputStream(fis);
                inventario = (List<Tenis>) ois.readObject();
                ois.close();
                fis.close();
            } catch (IOException | ClassNotFoundException e) {
                System.err.println("Error al cargar el inventario del archivo: " + e.getMessage());
                inventario = new ArrayList<>();
            }
        }
    }
}