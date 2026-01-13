public class largest {
    public static void main(String[] args) {
        int[]arr={5,23,46,66,74};
        int largest =arr[0];
       int small=arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]>largest){
                largest=arr[i];
            }
            if(arr[i]<small){
                small=arr[i];
            }

        }
        System.out.println("large:"+ largest);
        System.out.println("small:"+ small);


    }
}
