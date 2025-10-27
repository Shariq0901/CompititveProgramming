import java.util.Scanner;

public class PivotPoint {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int len=sc.nextInt();
        int arr[]=new int[len];
        for(int i=0;i<len;i++){
            arr[i]=sc.nextInt();
        }
        int preSum[]=new int[len+1];
        preSum[0]=0;
        for(int i=1;i<preSum.length;i++){
            preSum[i]=arr[i-1]+preSum[i-1];
        }
        int pivotPoint=-1;
        int totalSum=preSum[preSum.length-1];

        for(int i=1;i<preSum.length-1;i++){
            if(preSum[i-1]==Math.abs(totalSum-preSum[i])) System.out.println(i-1);
        }
        // System.out.println(pivotPoint);
    }
}
