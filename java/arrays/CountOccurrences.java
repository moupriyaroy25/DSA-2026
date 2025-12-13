package arrays;

import java.util.Scanner;

public class CountOccurrences {
    //add in github
//    You are given a sorted array containing N integers and a number k, you have to find the occurrences of k in the given array.
    public static int countOccurrences(int[] arr, int k) {
        int left = findLeft(arr, k);
        int right = findRight(arr,k);

        if(left==-1){
            return -1;
        }else{
            return right-left+1;
        }

    }

    public static int findLeft(int[] arr, int k){
        int low=0,high=arr.length-1;
        int first =-1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == k) {
                first = mid;
                high = mid - 1;
            } else if (arr[mid] < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    public static int findRight(int[] arr, int k){
        int low=0,high=arr.length-1;
        int first =-1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arr[mid] == k) {
                first = mid;
                low = mid + 1;
            } else if (arr[mid] < k) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    public static void main(String[] args) {
        int[] arr = {2,4,8,9,10,11};
        int target = 7;
        System.out.println(countOccurrences(arr,target));
    }
}
