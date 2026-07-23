import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Random;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class PracticTest {


    @Tag("Smoke")

    @BeforeEach
    void begin() {
        System.out.println("==============================" + "\nTest method start");
    }


    @AfterEach
    void end() {
        System.out.println("Test method end" + "\n==============================");
    }


    @Test
    void testisEven() {
        Random random = new Random();
        int s = random.nextInt(1, 100);
        System.out.println(s);
        System.out.println(Practic.isEven(s));
        //assertTrue(Practic.isEven(s) == true, "Нечетное");
    }

    @RepeatedTest(20)
    public void testcheckAccess() {
        Random random = new Random();
        int t = random.nextInt(0, 99);
        System.out.println(t);
        System.out.println(Practic.checkAccess(t));

    }



    @ParameterizedTest
    @MethodSource("generateRandomArray")
    void testWithMethodSource(int score) {
        System.out.println(score);
        if (score >= 0 && score <= 20) {
            System.out.println("E");
        } else if (score >= 21 && score <= 40) {
            System.out.println("D");
        } else if (score >= 41 && score <= 60) {
            System.out.println("C");
        } else if (score >= 61 && score <= 80) {
            System.out.println("B");
        } else if (score >= 81 && score <= 100) {
            System.out.println("A");
        }
    }




    public static int[] generateRandomArray() {

        Random random = new Random();
        int z = random.nextInt(3, 10);
        int[] array = new int[z];
        for (int i = 0; i < z; i++) {
            array[i] = random.nextInt(0,100);
        }

        return array;
    }


}
