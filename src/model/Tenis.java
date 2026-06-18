package model;

import java.io.Serializable;

public class Tenis implements Serializable {

    //atributos

    private static final long serialVersionUID = 1L;

    private String marca;
    private String modelo;
    private String talla;
    private int costo;
    private int clave;
    private String descripcion;
    private String existencias;
    private boolean estatus;
    private String reorden;

    //constructor

    public Tenis(){

    }

    //metodos

    public String getMarca(){

        return this.marca;
    }

    public String setMarca(String marca){

        return this.marca = marca;
    }

    public String getModelo() {

        return this.modelo;

    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getTalla(){

        return this.talla;

    }


    public String setTalla(String talla) {

        return this.talla = talla;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public int getClave() {
        return clave;
    }

    public void setClave(int clave) {
        this.clave = clave;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getExistencias() {
        return existencias;
    }

    public void setExistencias(String existencias) {
        this.existencias = existencias;
    }

    public boolean isEstatus() {
        return estatus;
    }

    public void setEstatus(boolean estatus) {
        this.estatus = estatus;
    }

    public String getReorden() {
        return reorden;
    }

    public void setReorden(String reorden) {
        this.reorden = reorden;
    }

}


