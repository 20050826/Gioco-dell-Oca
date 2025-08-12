package Main;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.Assert.*;

public class PartitaTest {
    @Test
    public void testMovimentoBase() throws Exception{
        Giocatore g1 = new Giocatore("Alice");
        Giocatore g2 = new Giocatore("Bob");
        Tabellone t = new Tabellone();
        Partita partita = new Partita(Arrays.asList(g1,g2), t);

        g1.muovi(3);
        assertEquals(3, g1.getPosizione());
    }

    @Test
    public void testCasellaSalto() throws Exception{
        Giocatore g1 = new Giocatore("Alice");
        Giocatore g2 = new Giocatore("Bob");
        Tabellone t = new Tabellone();
        t.setCaselle(2, new CasellaSalto(2, 4));
        Partita partita = new Partita(Arrays.asList(g1,g2), t);

        g1.salta(2);
        t.getCasella(2).effetto(g1, partita);
        assertEquals(6, g1.getPosizione());
    }

    @Test
    public void testTurnoSaltato() {
        Giocatore g1 = new Giocatore("Alice");
        g1.setTurniDaSaltare(1);
        assertTrue(g1.saltaTurno());
        g1.decTurniDaSaltare();
        assertFalse(g1.saltaTurno());
    }
}
