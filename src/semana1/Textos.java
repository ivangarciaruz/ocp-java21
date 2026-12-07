package semana1;

public class Textos {
    public static void main(String[] args) {
        String s = "java";
        s.toUpperCase();
        System.out.println("1) " + s);

        String a = "hi", b = "hi", c = new String("hi");
        System.out.println("2) " + (a == b) + " " + (a == c) + " " + a.equals(c));

        System.out.println("3) " + "abcdef".substring(2, 4) + " | " + "banana".indexOf("an"));

        StringBuilder sb = new StringBuilder("abc");
        sb.append("d").reverse();
        System.out.println("4) " + sb);
    
        sb.insert(0, "X").delete(1, 3);
        System.out.println("5) " + sb);

        System.out.println("6) " + " ".isEmpty() + " " + " ".isBlank() + " | " + "ab".repeat(3));

        String bloque = """
            Hola
              Mundo
            """;
        System.out.print("7)\n" + bloque);
        System.out.println("fin");
    }
}