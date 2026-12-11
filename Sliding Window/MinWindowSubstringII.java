import java.util.Scanner;
public class MinWindowSubstringII {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string s: ");
        String s =sc.nextLine();
        System.out.println("enter the string t:");
        String t=sc.nextLine();
        String result=MinWindowSubstringII(s,t);
        System.out.println("minimum window substring:"+result);
        sc.close();
    }
    public static String MinWindowSubstringII(String s, String t) {
        //your code goes here
        //optimal/sliding minWindow
        int n=s.length();
        int m=t.length();
        int[]hash=new int[256];
        int sIndex=-1;
        int minlen=Integer.MAX_VALUE;
        int left=0;
        int right=0;
        int cnt=0;
        for(int i=0;i<m;i++){
            hash[t.charAt(i)]++;
        }
        while(right<n){
            if(hash[s.charAt(right)]>0){
                cnt++;
            }
            hash[s.charAt(right)]--;
            while(cnt==m){
                if(right-left+1<minlen){
                    minlen=right-left+1;
                    sIndex=left;
                }
                hash[s.charAt(left)]++;
                if(hash[s.charAt(left)]>0){
                    cnt--;
                }
                left++;
            }
            right++;
        }
        if(sIndex==-1){
            return "";
        }
        return s.substring(sIndex,sIndex+minlen);

    }
}