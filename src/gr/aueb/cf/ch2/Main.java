package gr.aueb.cf.ch2;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        System.out.println("Meow!");
        int a = 5;
        int b = 10;
        int sum = a + b;
        System.out.println(sum);
        System.out.println("I am the worst programmer");
    }

    public static int sum(int a, int b) {
        return a + b;
    }
    public static int sub(int a, int b) {
        return a - b;
    }

    public static int mod(int a, int b) {
        if(b == 0) return 0;
        return a % b;
    }
}
