package agents;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomSentenceGenerator implements IAgent{

    private String name;
    private transient Random random;
    private transient List<Long> filler;

    private transient String[] subject = new String[]{"Student", "Policajac", "Orao", "Pisac", "Borac", "Slikar"};
    private transient String[] actions = new String[]{"uci", "radi", "let", "razmoslja", "bije", "stoji", "razmislja"};
    private transient String[] objects = new String[]{"Gradivo", "Borca", "svoj Posao", "Prolaznika", "Sliku"};

    public RandomSentenceGenerator(String name) {
        this.name = name;
        this.random = new Random();
        this.filler = new ArrayList<>();
        int toFill = random.nextInt(250)+1000;
        for(int i=0; i < toFill; ++i) {
            filler.add(random.nextLong(1000));
        }
    }

    public String action(int number) {
        StringBuilder output_string = new StringBuilder();
        for(int i=0; i<number-1; ++i) {
            int num1 = this.random.nextInt(subject.length);
            int num2 = this.random.nextInt(actions.length);
            int num3 = this.random.nextInt(objects.length);
            String tmp = subject[num1] + " " + actions[num2] + " " + objects[num3] + " and ";
            output_string.append(tmp);
        }

        int num1 = this.random.nextInt(subject.length);
        int num2 = this.random.nextInt(actions.length);
        int num3 = this.random.nextInt(objects.length);
        String tmp = subject[num1] + " " + actions[num2] + " " + objects[num3];
        output_string.append(tmp);

        filler.add(random.nextLong());

        return output_string.toString();
    }
}
