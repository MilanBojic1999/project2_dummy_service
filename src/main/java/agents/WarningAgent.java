package agents;

public class WarningAgent implements IAgent{


    @Override
    public String action(int number) throws Exception {
        return "This is a Warning agent";
    }

    @Override
    public String toString() {
        return "WarningAgent";
    }
}
