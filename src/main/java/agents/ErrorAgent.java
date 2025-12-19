package agents;

public class ErrorAgent implements IAgent{



    @Override
    public String action(int number) throws Exception {
        return "This is an Error agent";
    }

    @Override
    public String toString() {
        return "ErrorAgent";
    }
}
