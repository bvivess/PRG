import java.util.ArrayList;

public class PROVA {

    public static void main(String[] args) {
        ArrayList<Integer> arrayL = new ArrayList<>();
        
        arrayL.add(17); arrayL.add(35); arrayL.add(22); arrayL.add(44); arrayL.add(57);
               
        System.out.println(arrayL.toString());
        for (Integer a : new ArrayList<>(arrayL))
            if (a % 2 == 0)
                arrayL.remove(a);
        
        System.out.println(arrayL.toString());
    }

}
