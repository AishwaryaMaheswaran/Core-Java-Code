package COREJAVA;
import java.util.ArrayList;
import java.util.List;
interface Transformer<T, R> {
    R transform(T input);
}
class Pipeline<T> {
    private List<Transformer<T, T>> steps = new ArrayList<>();
    public Pipeline<T> addStep(Transformer<T, T> step) {
        steps.add(step);
        return this; 
    }
    public T execute(T input) {
        T result = input;
        for (Transformer<T, T> step : steps) {
            result = step.transform(result);
        }
        return result;
    }
}
public class PipelineDemo 
{
    public static void main(String[] args) 
    {        
        Pipeline<String> pipeline = new Pipeline<String>()
                .addStep(String::trim)              
                .addStep(String::toUpperCase)      
                .addStep(s -> s.replace(" ", "_")); 
        String input = "   hello world java   ";
        String output = pipeline.execute(input);

        System.out.println("Original: [" + input + "]");
        System.out.println("Processed: [" + output + "]");
    }
}

