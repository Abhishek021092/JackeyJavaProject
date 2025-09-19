import java.util.stream.Collectors;

public class CharacterCount {

    public static void main(String[] args) {
        String charstring = "letsseehowmanycharactersarethere";
        String mixedString = "letsseeh2846anycharacter2746ethere";
        System.out.println(charstring.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(word -> word, Collectors.counting())));
        var partition = mixedString.chars().mapToObj(c-> (char) c)
                .collect(Collectors.partitioningBy(Character::isLetter,
                        Collectors.toList()));
        System.out.println(partition.get(true));
        System.out.println(partition.get(false));
    }
}
