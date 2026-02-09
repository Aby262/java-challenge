import java.util.HashSet;
import java.util.Set;

public class UniqueNum {
    public static Integer findingUnique(int[] numbers) {
        Set<Integer> set = new HashSet<>();
        for (int num : numbers) {
            if (!set.add(num)) {
                set.remove(num);
            }
        }
        return set.iterator().next();

    }
    public static void main(String[] args) {
        int[] nums = {4, 2, 3, 3, 2, 4, 5};
        System.out.println(findingUnique(nums));


    }
}



