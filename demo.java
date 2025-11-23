import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Comparator;

public class demo {
    public static void main(String[] args){   
        Comparator<Integer> com = new Comparator<Integer>() {
            public int compare(Integer i, Integer j) {
                int li = i % 10;
                int lj = j % 10;
                if (li < lj) return -1;
                if (li > lj) return 1;
                return 0;
            }
        };

        List<Integer> nums = new ArrayList<>();
        nums.add(43);
        nums.add(31);
        nums.add(72);
        nums.add(29);

        // sort using comparator
        Collections.sort(nums, com); // or nums.sort(com);

        for (Integer n : nums) {
            System.out.println(n);
        }
    }
}
