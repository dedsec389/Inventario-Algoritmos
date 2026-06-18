package repository;

import model.Tenis;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class TenisRepository {


    private static final String USER_HOME = System.getProperty("user.home");

    private static final String APP_DIR = USER_HOME + File.separator + ".inventarioApp";


    private static final String FILE_PATH = APP_DIR + File.separator + "inventario_tenis.dat";

    private List<Tenis> inventario;

    public TenisRepository() {
        this.inventario = new ArrayList<>();
        crearDirectorioSiNoExiste();
        cargarDatos();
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

    private void crearDirectorioSiNoExiste() {
        File directorio = new File(APP_DIR);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }
    }

    private void guardarDatos() {
        try {
            crearDirectorioSiNoExiste();
            FileOutputStream fos = new FileOutputStream(FILE_PATH);
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(inventario);
            oos.close();
            fos.close();
        } catch (IOException e) {
            System.err.println("Error al guardar el inventario en el archivo: " + e.getMessage());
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