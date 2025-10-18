package problematique;

public class Client {
    public void applyStrategy(int type) {
        switch (type) {
           case 1 -> System.out.println("I'm 1st Strategy");
           case 2 -> System.out.println("I'm 2nd Strategy");
           case 3 -> System.out.println("I'm 3rd Strategy");
           case 4 -> System.out.println("I'm 4th Strategy");
           default -> System.out.println("I'm default Strategy");
        }
    }
}
