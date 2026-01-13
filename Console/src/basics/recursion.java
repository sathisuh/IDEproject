package basics;

public class recursion {
    public static boolean check(String s, int i){
        int len=s.length()/2;
        if(i==len) return true;
        if (s.charAt(i)!=s.charAt(s.length()-1-i)) {
            return false;
        }
       if(!check( s, i+1)) return false;
       return true;


    }
    public static void main(String[] args) {
        System.out.println(check("saas",0));
    }
}

