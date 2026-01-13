import java.util.Arrays;

public class SystemUsage {

    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int T = 4;

        System.out.println(maxLen(arr, T));
    }
    public static int maxLen(int[] arr, int T) {
        int n = arr.length;
        int maxLen = 0;

        int[] temp = new int[n];
        for (int i = 0; i < n; i++) {
            temp[i] = arr[i] - T;
//            System.out.println(Arrays.toString(temp));
        }

        for (int i = 0; i < n; i++) {
            int sum = 0;
            for (int j = i; j < n; j++) {
                sum += temp[j];
                System.out.println(sum);
                if (sum > 0) {
                    maxLen = Math.max(maxLen, j - i + 1);
//                    System.out.println(maxLen);
                }
            }
        }
        return maxLen;
    }
}

