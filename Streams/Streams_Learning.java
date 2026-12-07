package Streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/*
 * JAVA STREAMS - BEGINNER NOTES
 *
 * 1. A Stream processes a sequence of data (List, array, Set, etc.).
 * 2. A stream is not a data structure and it does not modify the source.
 * 3. Operations are divided into:
 *      - Intermediate operations: return a new stream (lazy).
 *      - Terminal operations: produce a result and finish the stream.
 * 4. A stream can be used only once. Create a new stream after a terminal operation.
 * 5. Parallel streams can improve large independent tasks, but are not always faster.
 * 6. Prefer ordinary loops when the work is small or when iteration order matters.
 */
public class Streams_Learning {

    static class Student {
        private final String name;
        private final int age;
        private final String course;

        Student(String name, int age, String course) {
            this.name = name;
            this.age = age;
            this.course = course;
        }

        public String getName() {
            return name;
        }

        public int getAge() {
            return age;
        }

        public String getCourse() {
            return course;
        }

        @Override
        public String toString() {
            return name + "(" + age + ", " + course + ")";
        }
    }

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 4, 5, 6, 7, 8);

        List<Student> students = Arrays.asList(
                new Student("Om", 21, "Java"),
                new Student("Asha", 19, "Java"),
                new Student("Rahul", 22, "Python"),
                new Student("Zoya", 20, "Java"),
                new Student("Isha", 18, "Python")
        );

        // Creating streams
        Stream<Integer> fromCollection = numbers.stream();
        Stream<String> fromValues = Stream.of("A", "B", "C");
        Stream<Integer> fromArray = Arrays.stream(new Integer[]{10, 20, 30});
        IntStream range = IntStream.range(1, 5); // 1, 2, 3, 4

        print("Collection stream", fromCollection.collect(Collectors.toList()));
        print("Stream.of()", fromValues.collect(Collectors.toList()));
        print("Array stream", fromArray.collect(Collectors.toList()));
        print("IntStream range", range.boxed().collect(Collectors.toList()));

        // filter(predicate): keep values that satisfy a condition
        // map(function): transform each value
        // sorted(): sort values; sorted(comparator): custom sort
        // distinct(): remove duplicate values
        // limit(n): keep only the first n values
        // skip(n): ignore the first n values
        // peek(consumer): observe values (usually for debugging)
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .map(n -> n * n)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
        print("filter + map + distinct + sorted", evenNumbers);

        List<Integer> limited = numbers.stream()
                .limit(4)
                .collect(Collectors.toList());
        print("limit(4)", limited);

        List<Integer> skipped = numbers.stream()
                .skip(4)
                .collect(Collectors.toList());
        print("skip(4)", skipped);

        // forEach is a terminal operation
        System.out.print("forEach: ");
        numbers.stream()
                .filter(n -> n > 5)
                .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // count(): number of stream elements
        long count = numbers.stream()
                .filter(n -> n > 5)
                .count();
        print("count()", count);

        // collect(): convert a stream into a collection or grouped result
        Set<Integer> numberSet = numbers.stream()
                .collect(Collectors.toSet());
        print("toSet()", numberSet);

        List<Student> javaStudents = students.stream()
                .filter(student -> "Java".equals(student.getCourse()))
                .collect(Collectors.toList());
        print("Java students", javaStudents);

        // mapToInt, sum, average, and summary statistics
        int totalAge = students.stream()
                .mapToInt(Student::getAge)
                .sum();
        double averageAge = students.stream()
                .mapToInt(Student::getAge)
                .average()
                .orElse(0.0);
        IntSummaryStatistics ageStatistics = students.stream()
                .mapToInt(Student::getAge)
                .summaryStatistics();

        print("total age", totalAge);
        print("average age", averageAge);
        print("age statistics", ageStatistics);

        // min/max need a Comparator
        Optional<Student> youngest = students.stream()
                .min(Comparator.comparingInt(Student::getAge));
        Optional<Student> oldest = students.stream()
                .max(Comparator.comparingInt(Student::getAge));
        print("youngest", youngest.orElse(null));
        print("oldest", oldest.orElse(null));

        // findFirst/findAny: useful with Optional
        Optional<Integer> firstEven = numbers.stream()
                .filter(n -> n % 2 == 0)
                .findFirst();
        print("findFirst()", firstEven.orElse(null));

        // anyMatch/allMatch/noneMatch: test stream elements
        boolean hasNegative = numbers.stream().anyMatch(n -> n < 0);
        boolean allPositive = numbers.stream().allMatch(n -> n > 0);
        boolean noZero = numbers.stream().noneMatch(n -> n == 0);
        print("anyMatch(< 0)", hasNegative);
        print("allMatch(> 0)", allPositive);
        print("noneMatch(== 0)", noZero);

        // reduce(identity, accumulator): combine values into one result
        int sum = numbers.stream()
                .reduce(0, Integer::sum);
        print("reduce sum", sum);

        // flatMap: flatten nested streams
        List<List<String>> teams = Arrays.asList(
                Arrays.asList("Om", "Asha"),
                Arrays.asList("Rahul", "Zoya")
        );
        List<String> allMembers = teams.stream()
                .flatMap(List::stream)
                .collect(Collectors.toList());
        print("flatMap", allMembers);

        // Sorting objects
        List<Student> sortedByAge = students.stream()
                .sorted(Comparator.comparingInt(Student::getAge))
                .collect(Collectors.toList());
        print("sorted by age", sortedByAge);

        // joining: join String values
        String names = students.stream()
                .map(Student::getName)
                .collect(Collectors.joining(", ", "[", "]"));
        print("joining", names);

        // groupingBy: create a Map by a key
        Map<String, List<Student>> studentsByCourse = students.stream()
                .collect(Collectors.groupingBy(Student::getCourse));
        print("groupingBy course", studentsByCourse);

        // partitioningBy: split elements into true and false groups
        Map<Boolean, List<Student>> adultPartition = students.stream()
                .collect(Collectors.partitioningBy(student -> student.getAge() >= 20));
        print("partitioningBy age >= 20", adultPartition);

        // Parallel stream
        int parallelSum = numbers.parallelStream()
                .map(n -> n * n)
                .reduce(0, Integer::sum);
        print("parallel sum of squares", parallelSum);

        // Common mistake: a stream cannot be reused after this terminal operation
        // Stream<Integer> reused = numbers.stream();
        // reused.count();
        // reused.forEach(System.out::println); // IllegalStateException
    }

    private static void print(String label, Object value) {
        System.out.println(label + ": " + value);
    }
}
