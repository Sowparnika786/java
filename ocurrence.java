import java.util.Scanner;

public class ocurrence {
   public ocurrence() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      System.out.print("Enter a string: ");
      String var2 = var1.nextLine();

      for(int var3 = 0; var3 < var2.length(); ++var3) {
         char var4 = var2.charAt(var3);
         int var5 = 0;

         for(int var6 = 0; var6 < var2.length(); ++var6) {
            if (var4 == var2.charAt(var6)) {
               ++var5;
            }
         }

         boolean var8 = false;

         for(int var7 = 0; var7 < var3; ++var7) {
            if (var2.charAt(var7) == var4) {
               var8 = true;
               break;
            }
         }

         if (!var8) {
            System.out.println(var4 + "-" + var5);
         }
      }

   }
}
