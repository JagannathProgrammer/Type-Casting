// // 1. Convert byte into int using widening casting.
// public class PracticePrograms {
//     public static void main(String[] args) {
//         byte Number = 100;
//         int value = Number;
//         System.out.println("Byte: "+ Number);
//         System.out.println("Byte to Integer: "+value);
//     }
// }

// // 2. Convert int into long.
// public class PracticePrograms {
//     public static void main(String[] args) {
//         int Number = 100;
//         long value = Number;
//         System.out.println("Integer: "+ Number);
//         System.out.println("Integer to Long: "+value);
//     }
// }

// // 3. Convert int into double.
// public class PracticePrograms {
//     public static void main(String[] args) {
//         int Number = 1000;
//         double value = Number;
//         System.out.println("Integer: "+Number);
//         System.out.println("Integer to Double: "+value);
//     }
// }


// // 4. Convert float into double.
// public class PracticePrograms {
//     public static void main(String[] args) {
//         float Number = 1000;
//         double value = Number;
//         System.out.println("Float: "+Number);
//         System.out.println("Float to Double: "+value);
//     }
// }

// // 5. Convert char into int.
// public class PracticePrograms {
//     public static void main(String[] args) {
//         char Character = 'A';
//         int value = Character;
//         System.out.println("char: "+Character);
//         System.out.println("Char to Integer: "+value);
//     }
// }

// // 6. Convert double into int using narrowing casting.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         double Number = 99.99;
//         int value = (int)Number;
//         System.out.println("Double:"+Number);
//         System.out.println("Double to Integer: "+ value);
//     }
// }

// // 7. Convert int into byte.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         int Number = 100;
//         byte value = (byte)Number;
//         System.out.println("Integer:"+Number);
//         System.out.println("Integer to Byte: "+ value);
//     }
// }

// // 8. Convert int into short.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         int Number = 100;
//         short value = (short)Number;
//         System.out.println("Integer:"+Number);
//         System.out.println("Integer to short: "+ value);
//     }
// }

// // 9. Convert int into char.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         int Number = 68;
//         char value = (char)Number;
//         System.out.println("Integer:"+Number);
//         System.out.println("Integer to char: "+ value);
//     }
// }

// // 10. Write one complete program using both widening and narrowing casting.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         byte Num = 100;
//         int V = Num;
//         System.out.println("Byte: "+ Num);
//         System.out.println("Byte to Integer: "+V);

//         int Number = 100;
//         byte value = (byte)Number;
//         System.out.println("Integer:"+Number);
//         System.out.println("Integer to Byte: "+ value);
//     }
// }

// // 11. Demonstrate data loss using double to int.
// public  class PracticePrograms {
//     public static void main(String[] args) {
//         double Number = 99.99;
//         int value = (int)Number;
//         System.out.println("Double:"+Number);
//         System.out.println("Double to Integer: "+ value);
//         System.out.println("Demonstrate Data Loss");
//     }
// }

// // 12. Explain the difference between implicit and explicit casting.
public  class PracticePrograms {
    public static void main(String[] args) {
        System.out.println("Automatically converts int into double:"); 
        int a = 100;
        // Automatically converts int into double
        double b = a;
        System.out.println("Integer Value: " + a);
        System.out.println("Double Value: " + b);

        System.out.println("Manually converts double into int:");
        double d = 100.75;
        // Manually converts double into int
        int i = (int) d;
        System.out.println("Double Value: " + d);
        System.out.println("Integer Value: " + i);
    }
}