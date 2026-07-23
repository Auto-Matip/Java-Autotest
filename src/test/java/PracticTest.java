import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class PracticTest {
    @Test
    @Tag("Smoke")



    void testisEven () {

        System.out.println(Practic.isEven(10));
        assertTrue(Practic.isEven(10) == true, "Все ок");
    }
    @Test
    public void testcheckAccess () {

        System.out.println(Practic.checkAccess(10));

    }
    @Test
    public void testgetGrade () {

        System.out.println(Practic.getGrade(10));

    }

}
