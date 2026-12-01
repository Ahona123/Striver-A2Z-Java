 import java.util.HashMap;
import java.util.Scanner;
public class LargestSubarray{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n=sc.nextInt();
        int[]nums=new int[n];
        System.out.println("Enter the elements of the array");
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        int result=LargestSubarray(nums);
        System.out.println("longest consecutive sequence is:" + result);
    }
    public static int LargestSubarray(int[] arr) {

        // Your code goes here
        HashMap<Integer,Integer>map=new HashMap<>();
        int sum=0;
        int maxi=0;
        int n=arr.length;
        for(int i=0;i<n;i++){
            sum+=arr[i];
            if(sum==0){
                maxi=i+1;
            }
            if(map.containsKey(sum)){
            maxi=Math.max(maxi,i-map.get(sum));

        }
        else{
            map.put(sum,i);
        }
        }
        return maxi;
    }
}
