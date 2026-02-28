import java.util.Random;

class NumberGenerator extends Thread {
    public void run() {
        Random r = new Random();
        while (true) {
            int num = r.nextInt(100);
            System.out.println("\nGenerated Number: " + num);
            if (num % 2 == 0)
                new Square(num).start();
            else
                new Cube(num).start();
            try { Thread.sleep(1000); } 
            catch (Exception e) { }
        }
    }
}

class Square extends Thread {
    int n;
    Square(int n) { this.n = n; }
    public void run() { System.out.println("Square of " + n + " = " + (n * n)); }
}

class Cube extends Thread {
    int n;
    Cube(int n) { this.n = n; }
    public void run() { System.out.println("Cube of " + n + " = " + (n * n * n)); }
}

public class MultiThread {
    public static void main(String[] args) {
        new NumberGenerator().start();
    }
}