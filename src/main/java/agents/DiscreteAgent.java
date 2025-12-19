package agents;

import java.util.Random;

public class DiscreteAgent extends INumericAgent {

    private String name;

    private float last_a, last_b;
    private int last_results;
    private String last_call;
    private int counter;



    public DiscreteAgent(String name) {
        this.name = name;
        this.counter = 0;
    }

    private void save_last_call(float a, float b, int result, String action) {
        this.last_a = a;
        this.last_b = b;
        this.last_results = result;
        this.last_call = action;
        this.counter += 1;
    }

    @Override
    public float add(float a, float b) {
        int result = (int) (a+b);
        save_last_call(a,b,result,"add");
        return result;
    }

    @Override
    public float subtract(float a, float b) {
        int result = (int) (a-b);
        save_last_call(a,b,result,"subtract");
        return result;
    }

    @Override
    public float multiply(float a, float b) {
        int result = (int) (a*b);
        save_last_call(a,b,result,"multiply");
        return result;
    }



    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "DiscreteAgent{" +
                "name='" + name + '\'' +
                ", last_a=" + last_a +
                ", last_b=" + last_b +
                ", last_results=" + last_results +
                ", last_call='" + last_call + '\'' +
                ", counter=" + counter +
                '}';
    }
}
