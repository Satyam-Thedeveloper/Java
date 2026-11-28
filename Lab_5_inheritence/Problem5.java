package Lab_5_inheritence;


class AccessDemo {
    public int publicValue = 10;
    protected int protectedValue = 20;
    int defaultValue = 30;
    private int privateValue = 40;

    public void displayPrivate() {
        System.out.println("Private Value: " + privateValue);
    }
}

class ChildAccess extends AccessDemo {
    void display() {
        System.out.println("Public: " + publicValue);
        System.out.println("Protected: " + protectedValue);
        System.out.println("Default: " + defaultValue);

        // privateValue cannot be accessed directly
        displayPrivate();
    }
}

public class Problem5 {
    public static void main(String[] args) {
        ChildAccess c = new ChildAccess();
        c.display();
    }
}
