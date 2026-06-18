package service;

import model.Tenis;
import repository.TenisRepository;

import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class TenisService {

    private TenisRepository repository;

    public TenisService() {
        this.repository = new TenisRepository();
    }

    public boolean registrarTenis(Tenis nuevoTenis) {

        Tenis existente = repository.buscarPorClave(nuevoTenis.getClave());

        if (existente != null) {
            System.out.println("Error: Ya existe un par de tenis registrado con la clave " + nuevoTenis.getClave());
            return false;
        }

        // Si es null, lo podemos crear
        repository.agregar(nuevoTenis);
        return true;
    }

    public List<Tenis> obtenerInventario() {
        return repository.leerTodos();
    }

    public Tenis buscarTenisPorClave(int clave) {
        return repository.buscarPorClave(clave);
    }

    public boolean actualizarTenis(Tenis tenisActualizado) {
        Tenis existente = repository.buscarPorClave(tenisActualizado.getClave());

        if (existente != null) {
            repository.actualizar(tenisActualizado);
            return true;
        }

        System.out.println("Error: No se encontró la clave en el inventario para actualizar.");
        return false;
    }

    public boolean darDeBajaTenis(int clave) {
        return repository.eliminar(clave);
    }

    public boolean generarReporteEnTexto() {
        List<Tenis> lista = repository.leerTodos();

        try {

            FileWriter archivo = new FileWriter("Reporte_Inventario.txt");
            PrintWriter escritor = new PrintWriter(archivo);

            escritor.println("==================================================");
            escritor.println("          REPORTE DE INVENTARIO DE TENIS          ");
            escritor.println("==================================================");
            escritor.println();

            for (int i = 0; i < lista.size(); i++) {
                Tenis t = lista.get(i);
                escritor.println("Clave: " + t.getClave());
                escritor.println("Marca y Modelo: " + t.getMarca() + " " + t.getModelo());
                escritor.println("Talla: " + t.getTalla() + " | Costo: $" + t.getCosto());
                escritor.println("Existencias: " + t.getExistencias() + " | Reorden: " + t.getReorden());
                escritor.println("--------------------------------------------------");
            }

            escritor.close();
            return true;

        } catch (Exception e) {
            System.out.println("Error al generar el reporte: " + e.getMessage());
            return false;
        }
    }
}