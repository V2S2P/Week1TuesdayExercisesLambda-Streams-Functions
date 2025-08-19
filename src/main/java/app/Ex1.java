package app;
public class Ex1 {
    public static void main(String[] args) {
        Runnable runnable = () -> System.out.println("Hello World, from lambda");
        runnable.run();


    }
}