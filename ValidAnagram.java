import java.util.*;
public class ValidAnagram{
    static boolean isValidAnagram(String s,String t){
        if(s.length()!=t.length()) return false;
        // Method 1
        // char[] c1=s.toCharArray();
        // char[] c2=t.toCharArray();
        // Arrays.sort(c1);
        // Arrays.sort(c2);
        // return Arrays.equals(c1,c2);
        HashMap <Character,Integer> map1=new HashMap<>();
        HashMap <Character,Integer> map2=new HashMap<>();
        for(int i=0;i<s.length();i++){
            map1.put(s.charAt(i),map1.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<t.length();i++){
            map2.put(t.charAt(i),map2.getOrDefault(t.charAt(i),0)+1);
        }
        for(Character c:map1.keySet()){
            if( !(map2.containsKey(c)) || !(map1.get(c).equals(map2.get(c)))) return false;
        }
        return true;
    }
    public static void main(String[] args){
        String str1,str2;
        Scanner sc=new Scanner(System.in);
        str1=sc.nextLine();
        str2=sc.nextLine();
        System.out.println(ValidAnagram.isValidAnagram(str1,str2));

    }
}