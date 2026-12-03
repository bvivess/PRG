package ACT4_4;

import java.util.ArrayList;

public class ACT4_4_01 {

    public static void main(String[] args) {
        ArrayList<Integer> arrayL1 = new ArrayList<>();
        arrayL1.add(11); arrayL1.add(17); arrayL1.add(22); arrayL1.add(44); arrayL1.add(41);
        long inici, fi;

        // SOLUCIÓ1
        inici = System.nanoTime();

        System.out.println(arrayL1.toString());
        for (int i = 0; i < arrayL1.size(); i++)
            if (arrayL1.get(i) % 2 == 0)
                arrayL1.remove(i);
        System.out.println(arrayL1.toString());

        fi = System.nanoTime();
        System.out.println("Temps SOLUCIÓ1: " + (fi - inici) / 1_000.0 + " ns");


        // SOLUCIÓ2
        ArrayList<Integer> arrayL2 = new ArrayList<>();
        arrayL2.add(11); arrayL2.add(17); arrayL2.add(22); arrayL2.add(44); arrayL2.add(41);

        inici = System.nanoTime();

        System.out.println(arrayL2.toString());
        for (Integer num : new ArrayList<>(arrayL2))
            if (num % 2 == 0)
                arrayL2.remove(num);
        System.out.println(arrayL2.toString());

        fi = System.nanoTime();
        System.out.println("Temps SOLUCIÓ2: " + (fi - inici) / 1_000.0 + " ns");


        // SOLUCIÓ3
        ArrayList<Integer> arrayL3 = new ArrayList<>();
        arrayL3.add(11); arrayL3.add(17); arrayL3.add(22); arrayL3.add(44); arrayL3.add(41);

        inici = System.nanoTime();

        System.out.println(arrayL3.toString());
        for (int i = arrayL3.size()-1; i >= 0; i--)
            if (arrayL3.get(i) % 2 == 0)
                arrayL3.remove(i);
        System.out.println(arrayL3.toString());

        fi = System.nanoTime();
        System.out.println("Temps SOLUCIÓ3: " + (fi - inici) / 1_000.0 + " ns");
    }
    
}
