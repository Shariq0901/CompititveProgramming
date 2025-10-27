import java.util.*;
public class IsDuplicate{
    public static boolean duplicate(int arr[]){
        HashSet<Integer> seen=new HashSet<>();
        for(int i=0;i<arr.length;i++){
            if(seen.contains(arr[i])) return true;
            seen.add(arr[i]);
        }
        return false;
    }
    public static void main(String[] args){
        int size;
        Scanner sc=new Scanner(System.in);
        size=sc.nextInt();
        int arr[]=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(IsDuplicate.duplicate(arr));
    }
}