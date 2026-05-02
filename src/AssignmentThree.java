import java.util.Scanner;

public class AssignmentThree {

    public static void main(String[] args) {
        doAnagramCheck();
        findKthNumber();
        findMedian();
        findShippingCapacity();
    }

    // 🔹 Task 1
    public static void doAnagramCheck() {
        Scanner scanner = new Scanner(System.in);

        String word1 = scanner.nextLine();
        String word2 = scanner.nextLine();

        char[] arr1 = bubbleSortChars(word1.toCharArray());
        char[] arr2 = bubbleSortChars(word2.toCharArray());

        boolean isSame = true;

        if (arr1.length != arr2.length) {
            isSame = false;
        } else {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] != arr2[i]) {
                    isSame = false;
                }
            }
        }

        if (isSame) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    // 🔹 Task 2
    public static void findKthNumber() {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        int k = scanner.nextInt();

        bubbleSortNumbers(numbers);

        System.out.println(numbers[k - 1]);
    }

    // 🔹 Task 3
    public static void findMedian() {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] numbers = new int[size];

        for (int i = 0; i < size; i++) {
            numbers[i] = scanner.nextInt();
        }

        bubbleSortNumbers(numbers);

        int middle = size / 2;
        System.out.println(numbers[middle]);
    }

    // 🔹 Task 4
    public static void findShippingCapacity() {
        Scanner scanner = new Scanner(System.in);

        int size = scanner.nextInt();
        int[] weights = new int[size];

        for (int i = 0; i < size; i++) {
            weights[i] = scanner.nextInt();
        }

        int days = scanner.nextInt();

        int left = getMax(weights);
        int right = getSum(weights);

        while (left < right) {
            int mid = (left + right) / 2;

            if (canShip(weights, days, mid)) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(left);
    }

    // 🔧 сортировка чисел
    public static void bubbleSortNumbers(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // 🔧 сортировка символов
    public static char[] bubbleSortChars(char[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    // 🔧 максимум
    public static int getMax(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // 🔧 сумма
    public static int getSum(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return sum;
    }

    // 🔧 проверка для binary search
    public static boolean canShip(int[] weights, int days, int capacity) {
        int current = 0;
        int neededDays = 1;

        for (int i = 0; i < weights.length; i++) {
            if (current + weights[i] > capacity) {
                neededDays++;
                current = 0;
            }
            current += weights[i];
        }

        return neededDays <= days;
    }
}