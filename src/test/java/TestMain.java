import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestMain {
    @Test
    public void test () {
        //String[] messages = {"Aye","No","ug"};
        //System.out.println(Practic.hasBug(messages));



        //System.out.println(Practic.getEvenInRange(1,10));

        //int[] arr = {1,-108,-12};
        //System.out.println(Practic.findMax(arr));

        //List <Integer> list = List.of(15, 67, 39);

        //System.out.println(Arrays.toString(Practic.reverse(arr)));

        List <String> list = List.of("A","Test","B");
        System.out.println(Practic.removeSpecificName(list,"Test"));
    }


}
