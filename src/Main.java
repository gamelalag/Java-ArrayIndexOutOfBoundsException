import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        ArrayExample arrayExample = new ArrayExample();
        Integer[] arr = arrayExample.createRandom();
        Scanner scanner = new Scanner(System.in);

        int x = scanner.nextInt();
        try {
            System.out.println("gia tri cua phan tu co index 5:" + x + "la" +arr[x]);
        }catch (IndexOutOfBoundsException e){
            System.err.println("Chi so vuot qua gioi han cua mang");
        }
    }
}
