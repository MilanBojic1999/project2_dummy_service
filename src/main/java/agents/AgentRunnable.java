package agents;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import javax.imageio.ImageTranscoder;
import java.util.Random;

public class AgentRunnable implements Runnable{

    private IAgent agent;
    private Random r;
    private static final Logger agentLogger = LogManager.getLogger(AgentRunnable.class);

    public AgentRunnable(IAgent agent) {
        this.agent = agent;
        r = new Random();
    }

    private void makeOneIteration() {
        boolean check_type = r.nextBoolean();
        if (check_type) {
            if(agent instanceof INumericAgent) {
                float result = ((INumericAgent) agent).add(r.nextFloat(100), r.nextFloat(100));
                agentLogger.info("Task {} added {}", agent.toString(), result);
            } else if (agent instanceof WarningAgent) {
                System.out.println("War");
                agentLogger.warn("Task {} warning",agent.toString());
            } else if (agent instanceof ErrorAgent) {
                agentLogger.error("Task {} warning",agent.toString());
            }
        } else {
            try {
                agentLogger.info(agent.action(r.nextInt(3)));
            } catch (Exception e) {
                agentLogger.error("Task {} added {}",agent.toString(),e.getMessage());
            }
        }
    }

    @Override
    public void run() {
        int numberOfIteration = r.nextInt(1000);
        for(int i=0; i < numberOfIteration; i++) {
            makeOneIteration();
            try {
                Thread.sleep(r.nextInt(250)*100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public IAgent getAgent() {
        return agent;
    }

    public void setAgent(IAgent agent) {
        System.err.println("You can not set agent");
    }
}
