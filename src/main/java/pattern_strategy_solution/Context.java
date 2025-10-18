package pattern_strategy_solution;

public class Context {
    private Strategy strategy = new DefaultStrategy(); // default strategy as default value


    public void applyStrategy() {
        strategy.performStrategy();
    }

    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

}
