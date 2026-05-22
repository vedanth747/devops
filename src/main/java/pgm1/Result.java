package pgm1;

public class Result {
    public static String display(int m) {
        if (m < 0 || m > 100) return "invalid";
        return m < 40 ? "fail" : "pass";
    }

    public static void main(String[] args) {
        System.out.println(display(55)); // pass
    }
}
