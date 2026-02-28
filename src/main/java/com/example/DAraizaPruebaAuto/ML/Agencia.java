
package com.example.DAraizaPruebaAuto.ML;

import java.util.List;


public class Agencia {
    private int idAgencia;
    private String NombreAgencia;
    private String Ubicacion;
    private String Correo;
    private String NumeroTelefonico;
    
    public List<com.example.DAraizaPruebaAuto.ML.Automovil> Automoviles;
    public Automovil automovil;


    public Agencia(int idAgencia, String NombreAgencia, String Ubicacion, String Correo, String NumeroTelefonico) {
        this.idAgencia = idAgencia;
        this.NombreAgencia = NombreAgencia;
        this.Ubicacion = Ubicacion;
        this.Correo = Correo;
        this.NumeroTelefonico = NumeroTelefonico;
    }
    
    public Agencia(){
        
    }

    public int getIdAgencia() {
        return idAgencia;
    }

    public void setIdAgencia(int idAgencia) {
        this.idAgencia = idAgencia;
    }

    public String getNombreAgencia() {
        return NombreAgencia;
    }

    public void setNombreAgencia(String NombreAgencia) {
        this.NombreAgencia = NombreAgencia;
    }

    public String getUbicacion() {
        return Ubicacion;
    }

    public void setUbicacion(String Ubicacion) {
        this.Ubicacion = Ubicacion;
    }

    public String getCorreo() {
        return Correo;
    }

    public void setCorreo(String Correo) {
        this.Correo = Correo;
    }

    public String getNumeroTelefonico() {
        return NumeroTelefonico;
    }

    public void setNumeroTelefonico(String NumeroTelefonico) {
        this.NumeroTelefonico = NumeroTelefonico;
    }


    
    
}
