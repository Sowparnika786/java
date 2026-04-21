import java.util.*;
public class Aie {
 
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};

        try {
            System.out.println(arr[5]); // invalid index
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index is out of bounds");
        }

        System.out.println("Program continues...");
    }
}   
}
