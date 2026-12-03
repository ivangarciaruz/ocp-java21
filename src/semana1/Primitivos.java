package semana1;

public class Primitivos {
    public static void main(String[] args) {

        // 1. Literales y tipos por defecto
        byte b = 127;
        long grande = 3_000_000_000L;   // sin la L no compila
        float f = 3.14f;                // sin la f no compila
        System.out.println("1) " + b + " | " + grande + " | " + f);

        // 2. Promoción numérica
        short s = 10;
        s += 5;                         // ✅ el += hace cast oculto
        char c = 'A' + 2;
        System.out.println("2) " + s + " | " + c + " | " + ('a' + 1));

        // 3. Casting y desbordamiento
        System.out.println("3) " + (byte) 130 + " | " + (int) 3.99);

        // 4. División y residuo
        int a = 7, d = 2;
        double res = a / d;
        System.out.println("4) " + res + " | " + (7 / 2.0) + " | " + (-7 % 3) + " | " + (10 / 0.0));

        // 5. Incrementos
        int x = 5;
        int y = x++ + ++x;
        System.out.println("5) x=" + x + " y=" + y);

        // 6. Cortocircuito
        int count = 0;
        boolean falso = false;
        if (falso && ++count > 0) { }
        if (falso & ++count > 0) { }
        System.out.println("6) count=" + count);

        // 7. Wrappers
        Integer i1 = 127, i2 = 127, i3 = 1000, i4 = 1000;
        System.out.println("7) " + (i1 == i2) + " | " + (i3 == i4) + " | " + i3.equals(i4));

        // 8. Math
        System.out.println("8) " + Math.round(2.5) + " | " + Math.round(-2.5) + " | " + Math.floor(3.7) + " | " + Math.pow(2, 3));
    }
}