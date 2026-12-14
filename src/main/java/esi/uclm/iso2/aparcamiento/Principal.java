package esi.uclm.iso2.aparcamiento;

import java.time.LocalDateTime;

import esi.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import esi.uclm.iso2.aparcamiento.ui.IUConsola;
import esi.uclm.iso2.aparcamiento.excepciones.FormatoFechaException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;

public class Principal {
    public static void main(String[] args) {
        IUConsola consola = new IUConsola();
        CalculadoraTarifa calculadora = new CalculadoraTarifa();

        try {
            LocalDateTime entrada = consola.leerFechaHora("Entrada");
            LocalDateTime salida = consola.leerFechaHora("Salida");
            consola.mostrarCoste(calculadora.calcularTarifa(entrada, salida));
        } catch (FormatoFechaException | ValorNuloException | HorasIncoherentesException e) {
            consola.mostrarError(e.getMessage());
        }
    }
}