package arrays;

import java.util.Scanner;

public class SearchInsertIndex{
    public static int returnInsertIndex(int[] arr){

        return 0;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter size of the array");
        int size = scanner.nextInt();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
        }

    }
}
