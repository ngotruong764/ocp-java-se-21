package lambda;

public class Main {
    public static void main(String[] args) {
        // Anonymous class
        Animals animal = new Animals() {
            @Override
            public void show(String animal, int speed) {
                System.out.println("Animal: " + animal + ", Speed: " + speed);
            }
        };

        animal.show("Dog", 5);

        // Lambda expression
        Animals animal2 = (a, s) -> {
            System.out.println("Animal: " + a + ", Speed: " + s);
        };
        animal2.show("Cat", 10);
    }
}
