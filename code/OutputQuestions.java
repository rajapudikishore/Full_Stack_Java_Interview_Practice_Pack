import java.util.*;
import java.util.stream.Collectors;
public class OutputQuestions {
    // K25_BEGIN
    public static void main(String[] args) {
        String a = "java";
        String b = new String("java");
        System.out.println(a == b);
        System.out.println(a.equals(b));
        System.out.println(a == b.intern());

        List<String> mutable = new ArrayList<>(Arrays.asList("A"));
        List<String> view = Collections.unmodifiableList(mutable);
        mutable.add("B");
        System.out.println(view.size());

        try {
            Arrays.asList("A", "A").stream().collect(
                Collectors.toMap(x -> x, x -> 1));
        } catch (IllegalStateException expected) {
            System.out.println("duplicate key");
        }
    }
    // K25_END
}
