

public class WideningCastingExp {
    public static void main(String[] args) {
        byte Num = 100;
        short S = Num;
        int I = Num;
        long L = Num;
        float F = Num;
        double D = Num;
        System.out.println("Byte Num: "+ Num);
        System.out.println("Short S: "+ S);
        System.out.println("Integer I: "+I);
        System.out.println("Lonag L: "+L);
        System.out.println("Float F: "+F);
        System.out.println("Double D: "+D);

        System.out.println();

        short So = 200;
        int I1 = So;
        long L1 = So;
        float F1 = So;
        double D1 = So;
        System.out.println("Short So: "+So);
        System.out.println("Integer I1: "+I1);
        System.out.println("Lonag L1: "+L1);
        System.out.println("Float F1: "+F1);
        System.out.println("Double D1: "+D1);

        System.out.println();

        char Ch = 'A';
        int I2 = Ch;
        long L2 = Ch;
        float F2 = Ch;
        double D2 = Ch;
        System.out.println("Char Ch: "+Ch);
        System.out.println("Integer I2: "+I2);
        System.out.println("Long L2: "+L2);
        System.out.println("Floar F2: "+F2);
        System.out.println("Double D2: "+D2);

        System.out.println();

        int Integer = 400;
        long L3 = Integer;
        float F3 = Integer;
        double D3 = Integer;
        System.out.println("Integer Number: "+Integer);
        System.out.println("Long L: "+L3);
        System.out.println("Float F: "+ F3);
        System.out.println("Double D: "+D3);

        System.out.println();

        long Lo = 500;
        float F4 = Lo;
        double D4 = Lo;
        System.out.println("Long Lo: "+ Lo);
        System.out.println("Float F4: "+F4);
        System.out.println("Double D4: "+D4);

        System.out.println();

        float Fo = 600;
        double D5 = Fo;
        System.out.println("Float Fo: "+ Fo);
        System.out.println("Double D5: "+D5);
        
    }
}
