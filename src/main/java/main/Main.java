package main;

import agents.*;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    private static Gson gson;
    private static Logger logger;

    public static String serializeObject(Object object) {
        if (gson==null) {
            System.out.println("Created gson object");
            gson = new GsonBuilder().setPrettyPrinting().create();
        }
        // Use GsonBuilder for "Pretty Printing" to make it readable
        return gson.toJson(object);
    }

    public static void test_main() {

        System.out.println("Hello World!!!");

        INumericAgent agent = new DiscreteAgent("Agentic");

        agent.add(1,2);

        System.out.println(agent);
        System.out.println(serializeObject(agent));

        INumericAgent agent2 = new ContinualAgent("Kontinurano");
        agent2.subtract(1, 4);
        agent2.multiply(1,3);

        System.out.println(agent2);
        System.out.println(serializeObject(agent2));

        System.out.println(agent2.action(3));
        System.out.println(agent2.action(3));
        System.out.println(agent.action(3));

        System.out.println(serializeObject(agent));
        System.out.println(serializeObject(agent2));
    }

    public static void project_main(String[] args) {

        String logFilePath = "app.log";
        int numberOfAgents = 500;

        // Parse command line arguments
        if (args.length > 1) {
            logFilePath = args[0];
            numberOfAgents = Integer.parseInt(args[1]);
        } else if (args.length > 0) {
            logFilePath = args[0];
        }

        // Set system property BEFORE initializing logger
        System.setProperty("log.file.path", logFilePath);

        logger = LogManager.getLogger(Main.class);

        logger.info("Starting thread pool application");
        logger.info("Log file location: {}", logFilePath);

        System.out.println("Log file location: "+logFilePath);

        Random r = new Random();

        List<IAgent> agents = new ArrayList<>(numberOfAgents);
        for (int i=0; i < numberOfAgents; i++) {
            String an = "agent"+(i+1);
            agents.add(AgentFactory.getFactory().randomGenerateAgent(an));
            logger.info("Agent {} created", an);
        }

        int cores = Runtime.getRuntime().availableProcessors();
        logger.info("Have {} CPU cores", cores);

        ExecutorService executer = Executors.newFixedThreadPool(cores);

        for (IAgent agent:agents) {
            logger.info(serializeObject(agent));
            executer.submit(new AgentRunnable(agent));
        }

        try {
            logger.info("Waiting for all tasks to complete...");
            executer.awaitTermination(10, TimeUnit.MINUTES);
        } catch (Exception e) {
            logger.error("Error in executor: {}",e.getMessage());
            executer.shutdownNow();
        }



        for (IAgent agent:agents) {
            logger.info(serializeObject(agent));
        }

    }

    public static void main(String[] args) {
        project_main(args);

    }
}
