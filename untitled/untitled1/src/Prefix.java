public class Prefix {
    public static void main(String[] args) {
        int[] arr={2,5,8,10,20};
        int[]Psum=new int[arr.length];
        Psum[0]=arr[0];
        for (int i = 1; i <arr.length ; i++){
            Psum[i]=Psum[i-1]+arr[i];
        }
        for (int i = 0; i <Psum.length ; i++) {
            System.out.print(Psum[i]+" ");
        }
//        System.out.print(Psum[i]+" ");
    }
}