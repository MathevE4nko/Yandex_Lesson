import java.io.*;
import java.util.Scanner;
import java.util.*;
import java.util.stream.*;

class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] input = sc.nextLine().split(" ");
        int[] numbers = Arrays.stream(input).mapToInt(Integer::parseInt).toArray();


        int cunt = 0;
        for (int i = 1; i < numbers.length - 1; i++) {

            if (numbers[i] > numbers[i-1] && numbers[i] > numbers[i+1]) {
                cunt++;
            }
        }
        System.out.println(cunt);
    }
}