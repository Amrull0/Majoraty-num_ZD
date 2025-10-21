import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int[] nums = new int[7];
        Random rand = new Random();
        // Заполнение массива случайными числами
        for (int i = 0; i < nums.length; i++) {
            nums[i] = rand.nextInt(7);
        }
        // Выводим массив
        System.out.print("Массив: ");
        for (int num : nums) {
            System.out.print(num + " ");
        }
        System.out.println();
        // Поиска мажоритарных чисел
        int majority = findCandidate(nums);
        if (majority != -1) {
            System.out.println("Мажоритарное число: " + majority);
        } else {
            System.out.println("Мажоритарного числа нет.");
        }
    }
    // Алгоритм для поиска мажоритарных чисел
    public static int findCandidate(int[] nums) {
        int candidate = -1;
        int count = 0;
        // Поиск кандидата
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
                count = 1;
            } else if (num == candidate) {
                count++;
            } else {
                count--;
            }
        }
        //Проверка мажоритарного числа
        count = 0;
        for (int num : nums) {
            if (num == candidate) count++;
        }
        if (count > nums.length / 2) {
            return candidate;
        } else {
            return -1; // мажоритарного числа нет
        }
    }
}