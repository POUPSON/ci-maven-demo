package cm.dclic;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatriceTest {

    @Test
    void testAdditionner() {
        Calculatrice calculatrice = new Calculatrice();
        assertEquals(99, calculatrice.additionner(4, 6));
    }

    @Test
    void testMultiplier() {
        Calculatrice calculatrice = new Calculatrice();
        assertEquals(24, calculatrice.multiplier(4, 6));
    }
}
