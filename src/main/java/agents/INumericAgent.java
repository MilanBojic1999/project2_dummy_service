package agents;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public abstract class INumericAgent implements IAgent{

    private transient Random random;
    private transient List<Long> filler;

    abstract public float add(float a, float b);
    abstract public float subtract(float a, float b);
    abstract public float multiply(float a, float b);

    protected INumericAgent() {
        this.random = new Random();
        this.filler = new ArrayList<>();
        int toFill = random.nextInt(1000)+250;
        for(int i=0; i < toFill; ++i) {
            filler.add(random.nextLong(1000));
        }
    }

    @Override
    public String action(int number) {
        float a = random.nextFloat((float)100.0) - (float) 50.0;
        StringBuilder output = new StringBuilder();
        output.append(a);

        for (int i = 0; i < number; ++i) {
            float b = random.nextFloat((float)100.0) - (float) 50.0;
            int action_ind = random.nextInt(3);
            switch (action_ind) {
                case 0:
                    a = add(a,b);
                    output.append(" + ");
                    output.append(b);
                    output.append(" = ");
                    output.append(a);
                    break;
                case 1:
                    a = subtract(a,b);
                    output.append(" - ");
                    output.append(b);
                    output.append(" = ");
                    output.append(a);
                    break;
                case 2:
                    a = multiply(a,b);
                    output.append(" * ");
                    output.append(b);
                    output.append(" = ");
                    output.append(a);
                    break;
                default:
                    throw new RuntimeException("Number out of bound");

            }

        }
        int randomFiller = random.nextInt(10)+10;
        for(int i=0; i< randomFiller; i++)
            filler.add(random.nextLong());

        return output.toString();
    }
}
