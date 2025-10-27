import java.util.*;

public class TwoSum{
    public static int[] getTwoSum(int arr[],int target){
        HashMap<Integer,Integer> freq=new HashMap<>();
        for(int i=0;i<arr.length;i++){
            int diff=target-arr[i];
            if(freq.containsKey(diff)){
                return new int[]{freq.get(diff),i};
            }
            freq.put(arr[i],i);
        }
        return new int[]{};
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int num,target;
        num=sc.nextInt();
        int arr[]=new int[num];
        for(int i=0;i<num;i++){
            arr[i]=sc.nextInt();
        }
        target=sc.nextInt();
        int res[]=TwoSum.getTwoSum(arr,target);
        System.out.println(res[0]+" "+res[1]);
    }
}
