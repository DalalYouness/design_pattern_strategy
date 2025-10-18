package pattern_strategy_solution;

public class TestStrategy {
    public static void main(String[] args) {
        Context context = new Context();
        context.applyStrategy();
        System.out.println("*".repeat(10));
        context.setStrategy(new StrategyImpl1()); // switch to another strategy
        context.applyStrategy();
        System.out.println("*".repeat(10));
    }
}
