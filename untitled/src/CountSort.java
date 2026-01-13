import java.util.Arrays;

public class CountSort {
    public static void main(String[] args) {
        int[] arr = {4, 2, 2, 8, 3, 3, 1};
        int n = arr.length;
        int max = arr[0];
        for (int i = 1; i < n; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
            int[] count = new int[max + 1];
            for (int a : arr) {
                count[a]++;
            }
            int index = 0;
            for (int i = 0; i < count.length; i++) {
                while (count[i] > 0) {
                    arr[index++] = i;
                    count[i]--;

                }
            }
        System.out.println(Arrays.toString(arr));
        }
    }



//   public static void main(String[] args) {
//        int[] arr = {4, 2, 2, 8, 3, 3, 1};
//        countingSort(arr);
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }
//    }
//}
