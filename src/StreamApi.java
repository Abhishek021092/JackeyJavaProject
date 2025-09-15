
import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.Comparator;

public class StreamApi {
    public static void main(String[] args) {
        // Reverse each string in a list
        List<String> words2 = Arrays.asList("hello", "world", "java");
        System.out.println(words2.stream()
                .map(word -> new StringBuilder(word).reverse().toString())
                .collect(Collectors.toList()));

        // Filter a map to get keys with values > 10
        Map<String, Integer> map = Map.of("A", 5, "B", 15, "C", 25);
        System.out.println(map.entrySet().stream()
                .filter(entry -> entry.getValue() > 10)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()));

        // Find common elements between two lists
        List<String> list1 = Arrays.asList("apple", "banana", "cherry");
        List<String> list2 = Arrays.asList("banana", "cherry", "date");
        System.out.println(list1.stream()
                .filter(list2::contains)
                .collect(Collectors.toList()));

        // Sum of squares of even numbers
        int[] numbers = {1, 2, 3, 4, 5, 6};
        System.out.println(Arrays.stream(numbers)
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .sum());

        // Partition strings into palindromes and non-palindromes
        System.out.println(words2.stream()
                .collect(Collectors.partitioningBy(
                        word -> word.equals(new StringBuilder(word).reverse().toString())
                )));

        // Find the longest word in a sentence
        String sentence = "Java Stream API is powerful";
        System.out.println(Arrays.stream(sentence.split(" "))
                .max(Comparator.comparingInt(String::length))
                .orElse(""));

        // Group strings by their first character
        System.out.println(words2.stream()
                .collect(Collectors.groupingBy(word -> word.charAt(0))));

        // Product of all numbers in a list using reduce
        List<Integer> nums = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(nums.stream().reduce(1, (a, b) -> a * b));

        // Character frequency count in a string
        String input2 = "success";
        System.out.println(input2.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(c -> c, Collectors.counting())));

        // Flatten a list of lists
        List<List<Integer>> nestedList = Arrays.asList(
                Arrays.asList(1, 2),
                Arrays.asList(3, 4),
                Arrays.asList(5),
                Arrays.asList(6, 7)
        );
        System.out.println(nestedList.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList()));

        // Find duplicate elements in a list
        List<Integer> dupList = Arrays.asList(1, 2, 3, 4, 4, 5, 6);
        System.out.println(dupList.stream()
                .filter(n -> Collections.frequency(dupList, n) > 1)
                .collect(Collectors.toSet()));

        // Convert a map to a list of "key=value" strings
        System.out.println(map.entrySet().stream()
                .map(entry -> entry.getKey() + "=" + entry.getValue())
                .collect(Collectors.toList()));

        // Combine two lists into a map
        List<String> keys2 = Arrays.asList("A", "B", "C");
        List<Integer> values22 = Arrays.asList(11, 22, 33);
        System.out.println(IntStream.range(0, keys2.size())
                .boxed()
                .collect(Collectors.toMap(keys2::get, values22::get)));

        // Filter even numbers from a list
        List<Integer> numbersList = Arrays.asList(1, 2, 3, 4, 5, 6);
        System.out.println(numbersList.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList()));

        // Find the maximum number
        System.out.println(numbersList.stream().max(Integer::compare).orElse(null));

        // Sort a list in reverse order
        List<Integer> sortNum = Arrays.asList(3, 1, 4, 2);
        System.out.println(sortNum.stream()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList()));

        // Count strings with a specific prefix ("A")
        List<String> countString = Arrays.asList("Apple", "Banana", "Avocado");
        System.out.println(countString.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toList()));

        // Find the first non-repeated character in a string
        String input = "success";
        System.out.println(input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> input.indexOf(c) == input.lastIndexOf(c))
                .findFirst()
                .orElse(null));

        // Convert all strings to uppercase
        System.out.println(countString.stream()
                .map(String::toUpperCase)
                .collect(Collectors.toList()));

        // Sum of numbers in a list
        List<Integer> numbersA = Arrays.asList(1, 2, 3, 4, 5);
        System.out.println(numbersA.stream()
                .mapToInt(Integer::intValue)
                .sum());

        // Check if any string matches a condition
        System.out.println(countString.stream()
                .anyMatch(s -> s.contains("Lakhan")));

        // Find the Duplicates elements in the list
        List<Integer> numbersDup = Arrays.asList(1, 2, 3, 4, 2, 5, 3);
        Set<Integer> unique = new HashSet<>();
        System.out.println("Duplicate number from the list : " + numbersDup.stream()
                .filter(n -> !unique.add(n))
                .collect(Collectors.toList()));

        // Group String by Length
        System.out.println("String by Length: " + countString.stream()
                .collect(Collectors.groupingBy(String::length)));

        // Flatten a list of lists
        List<List<Integer>> lists = Arrays.asList(
                Arrays.asList(1),
                Arrays.asList(2),
                Arrays.asList(3)
        );
        System.out.println(lists.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList()));

        // Concatenate all strings in a list into a single string
        List<String> words = Arrays.asList("Stream", "API", "is", "powerful");
        System.out.println(words.stream()
                .reduce("", (s1,s2) -> s1 + "*" + s2).trim());
        System.out.println(words.stream()
                .collect(Collectors.joining("*")));

        // Find the longest string in a list
        System.out.println(words.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse(null));

        // Remove null values from a list
        List<String> words1 = Arrays.asList("Java", null,"Stream",null,"API");
        System.out.println(words1.stream()
                .filter(Objects::nonNull)
                .collect(Collectors.toList()));

        // Calculate the average of a list of integers
        List<Integer> avgList = Arrays.asList(10, 20, 30, 40);
        System.out.println(avgList.stream()
                .mapToInt(Integer::intValue)
                .average()
                .orElse(0.0));
    }
}