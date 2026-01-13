public class Average {
    public static void main(String[] args) {
        int[]arr={4,5,6,6,7,7,7};
        int avg=0;
        int sum=0;
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
            avg=sum/arr.length;
        }
        System.out.println(avg);
    }
}
