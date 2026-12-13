package esi.uclm.iso2.aparcamiento.excepciones;

public class FormatoFechaException extends Exception{

    public FormatoFechaException() {
        super("El formato de fecha y hora no es válido");
    }

}