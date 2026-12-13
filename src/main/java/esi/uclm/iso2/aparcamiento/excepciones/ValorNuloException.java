package esi.uclm.iso2.aparcamiento.excepciones;

public class ValorNuloException extends Exception{

    public ValorNuloException() {
        super("La entrada y salida no aceptan valores nulos");
    }

}