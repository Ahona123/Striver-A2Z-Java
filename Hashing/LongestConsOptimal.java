import java.util.*;

public class LongestConsOptimal {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=sc.nextInt();
        int[]nums=new int[n];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int result=LongestConsOptimal(nums);
        System.out.println("longest consecutive sequence is:" + result);
    }

    public static int LongestConsOptimal(int[] nums) {
        int n = nums.length;

        HashSet<Integer> set = new HashSet<>();

        // Step 1: Add all elements into HashSet
        for (int i = 0; i < n; i++) {
            set.add(nums[i]);
        }

        int longest = 0;

        // Step 2: Traverse the HashSet
        for (int num : set) {

            // Step 3: Check if it is the starting element
            if (!set.contains(num - 1)) {

                int count = 1;
                int x = num;

                // Step 4: Find consecutive elements
                while (set.contains(x + 1)) {
                    count++;
                    x++;
                }

                longest = Math.max(longest, count);
            }
        }

        return longest;
    }
}
