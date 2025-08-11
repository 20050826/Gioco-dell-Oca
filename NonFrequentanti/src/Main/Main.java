package Main;

import java.util.Arrays;

// Press Shift twice to open the Search Everywhere dialog and type `show whitespaces`,
// then press Enter. You can now see whitespace characters in your code.
public class Main {
    public static void main(String[] args) {
        Giocatore g1 = new Giocatore("Alica");
        Giocatore g2 = new Giocatore("Bob");

        Tabellone tabellone = new Tabellone();
        GiocoView view = new GiocoView();

        GiocoController controller = new GiocoController(
                Arrays.asList(g1,g2),
                tabellone,
                view
        );

        controller.avviaGioco();
    }
}