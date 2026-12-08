import java.util.Scanner;
public class MaxConsOnes {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.print("enter the size of the array");
        int n=sc.nextInt();
        int[]nums=new int[n];
        System.out.println("enter the elements");
        for(int i=0;i<n;i++){
            nums[i]=sc.nextInt();
        }
        System.out.println("enter the value of k");
        int k=sc.nextInt();
        int result=MaxConsOnes(nums, k);
        System.out.println("length of longest substring w atmost k zeroes:"+result);
        sc.close();
    }

    public static int MaxConsOnes(int[] nums, int k) {
        int l=0;
        int r=0;
        int maxlen=0;
        int zeroes=0;
        int n=nums.length;
        while(r<n){
            if(nums[r]==0){
                zeroes++;
            }
            if(zeroes>k){
                if(nums[l]==0){
                    zeroes--;
                }
                    l++;
                }
                if(zeroes<=k){
                    int len=r-l+1;
                    maxlen=Math.max(len,maxlen);
                }
                r++;
            }
            return maxlen;
    }
}
