import java.util.Scanner;
import java.util.Arrays;
public class LongestNonRepeatingSubstring {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string");
        String s=sc.nextLine();
        int result=LongestNonRepeatingSubstring(s);
        System.out.println("length of longest non repeating substring;"+result);
        sc.close();
    }
    public static int LongestNonRepeatingSubstring(String s) {
        int n=s.length();
        int l=0;
         int r=0;
       int maxlen=0;
       int[]hash=new int[256];
       Arrays.fill(hash,-1);
       while(r<n){
        if(hash[s.charAt(r)]!=-1){
            if(hash[s.charAt(r)]>=l){
                l=hash[s.charAt(r)]+1;
            }
        }
        int len=r-l+1;
        maxlen=Math.max(len,maxlen);
        hash[s.charAt(r)]=r;
        r++;
       }
       return maxlen;
    }
}

