sealed interface Coffee permits SimpleCoffee, CoffeeDecorator {
    double cost();
    String description();
}

final class SimpleCoffee implements Coffee {
    public double cost() { return 5.0; }
    public String description() { return "Simple coffee"; }
}

// Decorator abstract
abstract non-sealed class CoffeeDecorator implements Coffee {
    protected final Coffee inner;
    protected CoffeeDecorator(Coffee inner) { this.inner = inner; }
}

final class Milk extends CoffeeDecorator {
    Milk(Coffee inner) { super(inner); }
    public double cost() { return inner.cost() + 1.5; }
    public String description() { return inner.description() + ", milk"; }
}

final class Whip extends CoffeeDecorator {
    Whip(Coffee inner) { super(inner); }
    public double cost() { return inner.cost() + 2.0; }
    public String description() { return inner.description() + ", whipped cream"; }
}

public class Demo {
    public static void main(String[] args) {
        Coffee c = new Milk(new Whip(new SimpleCoffee()));
        System.out.println(c.description() + " -> " + c.cost() + " RON");
    }
}
























