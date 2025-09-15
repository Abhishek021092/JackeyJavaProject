import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Integer> input  = Arrays.asList(1, 2, 3, 4, 6, 7, 10, 14);
        int startRange = 1;
        int endRange = 15;
        System.out.println(getMissingNumbers(input, startRange, endRange));
    }

    private static List<Integer> getMissingNumbers(List<Integer> input, int startRange, int endRange) {
        Set<Integer> integerSet =  new HashSet<>(input);
        List<Integer> missingNumbers = new ArrayList<>();
        for(int i = startRange; i <= endRange; i++){
            if(integerSet.add(i)) {
               missingNumbers.add(i);
            }
        }
        return missingNumbers;
    }
}