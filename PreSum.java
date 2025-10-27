
import java.util.*;
class PreSum{
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        int len=sc.nextInt();
        int arr[]=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }
        int preSum[]=new int[len];
        preSum[0]=arr[0];
        for(int i=1;i<len;i++){
            preSum[i]=arr[i]+preSum[i-1];
        }
        for (int i = 0; i < preSum.length; i++) {
            System.out.println(preSum[i]);
        }
    }
}