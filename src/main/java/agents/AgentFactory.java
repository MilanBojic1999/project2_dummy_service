package agents;

import java.util.Random;

public class AgentFactory {

    private static AgentFactory factory;
    private Random random;

    public AgentFactory() {
        random = new Random();
    }

    public IAgent randomGenerateAgent(String name) {
        int agent_index = random.nextInt(AgentEnum.values().length);

        switch (agent_index) {
            case 0:
                return new DiscreteAgent(name);
            case 1:
                return new ContinualAgent(name);
            case 2:
                return new RandomSentenceGenerator(name);
            case 3:
                return new WarningAgent();
            case 4:
                return new ErrorAgent();
        }

        return null;
    }

    public static AgentFactory getFactory() {
        if(factory==null)
            factory = new AgentFactory();
        return factory;
    }
}
