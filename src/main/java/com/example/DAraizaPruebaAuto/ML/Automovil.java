
package com.example.DAraizaPruebaAuto.ML;


public class Automovil {
    private String NombreModelo;
    private String Marca;
    private float Precio;
    private int idAuto;

    public Automovil(String NombreModelo, String Marca, float Precio, int idAuto) {
        this.NombreModelo = NombreModelo;
        this.Marca = Marca;
        this.Precio = Precio;
        this.idAuto = idAuto;
    }
    
    public Automovil(){
        
    }

    public String getNombreModelo() {
        return NombreModelo;
    }

    public void setNombreModelo(String NombreModelo) {
        this.NombreModelo = NombreModelo;
    }

    public String getMarca() {
        return Marca;
    }

    public void setMarca(String Marca) {
        this.Marca = Marca;
    }

    public float getPrecio() {
        return Precio;
    }

    public void setPrecio(float Precio) {
        this.Precio = Precio;
    }

    public int getIdAuto() {
        return idAuto;
    }

    public void setIdAuto(int idAuto) {
        this.idAuto = idAuto;
    }

 
    
}
