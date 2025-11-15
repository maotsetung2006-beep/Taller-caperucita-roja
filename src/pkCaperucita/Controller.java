import Elemento.Caperucita;
import Elemento.Lobo;
import Elemento.Uvas;

public class Controller{
    public Boolean validarReglas( Caperucita caperucita, Lobo lobo, Uvas uvas) {
        // Regla: Caperucita no puede estar sola con el Lobo
        if (caperucita.comer(lobo)) {
            return false;
        }
        // Regla: El Lobo no puede estar solo con las Uvas
        if (lobo.comer(uvas)) {
            return false;
        }
        return true;

    }
    public void iniciarJuegoCaperucita() {
        // Crear instancias de los elementos
        Caperucita caperucita = new Caperucita();
        Lobo lobo = new Lobo();
        Uvas uvas = new Uvas();

        // Validar reglas del juego
        if (validarReglas(caperucita, lobo, uvas)) {
            System.out.println("El juego ha comenzado.");
        } else {
            System.out.println("No se pueden iniciar las reglas del juego.");
        }
    }


}