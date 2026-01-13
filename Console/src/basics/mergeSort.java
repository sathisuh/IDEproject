package basics;
import java.util.Scanner;
public class mergeSort {
    static int[] arr = new int[10];

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elemnts");
        int n = sc.nextInt();
        System.out.println("Enter the elemnts");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("sorted Array:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
        sort(0, n - 1);
        System.out.println("sorted Array:");
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }
    }
    public static void sort(int low, int high){
        if(low<high){
            int mid=(low+high)/2;
            sort(low,mid);
            sort(mid+1,high);
            merge(low,mid,high);
        }
    }
    public static void merge(int low,int mid,int high){
        int[]temp=new int[10];
        int i=low,j=mid+1,k=low;
        while(i<=mid && j<=high){
            if (arr[i]<arr[j]){
                temp[k++]=arr[i++];
            }
            else {
                temp[k++]=arr[j++];
            }
        }
        while(i<=mid){
            temp[k++]=arr[i++];
        }
        while (j<=high) {
            temp[k++] = arr[j++];
        }
        k=0;
        for (int s = low; s<=high ; s++) {
            arr[s]=temp[s];
        }


    }
}

