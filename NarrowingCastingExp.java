public class NarrowingCastingExp {
    public static void main(String[] args) {
        double D = 100.75;
        float F = (float) D;
        int I = (int) D;
        short S = (short) D;
        byte B = (byte) D;
        System.out.println("Double D: "+D);
        System.out.println("Float F:"+F);
        System.out.println("Integer I: "+I);
        System.out.println("Short S: "+S);
        System.out.println("Byte B: "+B);

        int number = 65;
        char value = (char) number;
        System.out.println("Integer: "+number);
        System.out.println("Char C:"+value);

        


    }
}
