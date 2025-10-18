package pattern_strategy_solution;

public class DefaultStrategy implements Strategy{
    @Override
    public void performStrategy() {
        System.out.println("hi im the default strategy");
    }
}
