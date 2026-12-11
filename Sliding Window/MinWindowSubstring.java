import java.util.Scanner;
public class MinWindowSubstring {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the string s ");
        String s =sc.nextLine();
        System.out.println("enter the string t");
        String t=sc.nextLine();
        String result=MinWindowSubstring(s,t);
        System.out.println("minimum window substring:"+result);
        sc.close();
    }
    public static String MinWindowSubstring(String s,String t){
            int n=s.length();
            int m=t.length();
            int startingIndex=-1;
            int minlen=Integer.MAX_VALUE;
            for(int i=0;i<n;i++){
            int[]hash=new int[256];
             int cnt=0;
             for(int k=0;k<m;k++){
                hash[t.charAt(k)]++;
            }
            for(int j=i;j<n;j++){
            if(hash[s.charAt(j)]>0){
                cnt=cnt+1;
            }
                hash[s.charAt(j)]--;
            if(cnt==m){
                if(j-i+1<minlen){
                    minlen=j-i+1;
                    startingIndex=i;
                }
                    break;
                }
            }
        }
         if (startingIndex == -1) {
            System.out.println("no valid window found");
            return "";
         }
         else{
           return s.substring(startingIndex, startingIndex + minlen);
         }
    }
}
