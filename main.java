import java.util.Scanner;
import java.util.Random;

public class Main {

    private final Scanner scanner = new Scanner(System.in);
    private final Random random = new Random();

    public static void main(String[] args) {
        Main program = new Main();
        program.run();
    }

    //ЗАДАНИЕ 1. МЕТОДЫ

    // 1. Дробная часть
    public double fraction(double x) {
        return x - (long) x;
    }

    private void runFraction() {
        System.out.print("Введите вещественное число x: ");
        double x = readDouble();
        System.out.println("Дробная часть числа " + x + " равна " + fraction(x));
    }

    // 2. Сумма знаков (двух последних цифр числа)
    public int sumLastNums(int x) {
        int last = x % 10;
        int prev = (x / 10) % 10;
        return last + prev;
    }

    private void runSumLastNums() {
        System.out.print("Введите целое число x (не менее двух знаков): ");
        int x = readInt();
        System.out.println("Сумма двух последних знаков числа " + x + " равна " + sumLastNums(x));
    }

    // 6. Большая буква
    public boolean isUpperCase(char x) {
        return x >= 'A' && x <= 'Z';
    }

    private void runIsUpperCase() {
        System.out.print("Введите один символ: ");
        char x = readChar();
        System.out.println("Символ '" + x + "' является заглавной латинской буквой: " + isUpperCase(x));
    }

    // 7. Диапазон
    public boolean isInRange(int a, int b, int num) {
        int min = Math.min(a, b);
        int max = Math.max(a, b);
        return num >= min && num <= max;
    }

    private void runIsInRange() {
        System.out.print("Введите левую границу a: ");
        int a = readInt();
        System.out.print("Введите правую границу b: ");
        int b = readInt();
        System.out.print("Введите проверяемое число num: ");
        int num = readInt();
        System.out.println("Число " + num + " входит в диапазон: " + isInRange(a, b, num));
    }

    // 10. Многократный вызов
    public int lastNumSum(int a, int b) {
        return a % 10 + b % 10;
    }

    private void runLastNumSumDemo() {
        System.out.println("Демонстрация на примере из методички: 5, 11, 123, 14, 1");
        int result = lastNumSum(5, 11);
        System.out.println("5 + 11 это " + result);
        result = lastNumSum(result, 123);
        System.out.println("предыдущий результат + 123 это " + result);
        result = lastNumSum(result, 14);
        System.out.println("предыдущий результат + 14 это " + result);
        result = lastNumSum(result, 1);
        System.out.println("предыдущий результат + 1 это " + result);
        System.out.println("Итого " + result);

        System.out.println();
        System.out.println("Теперь введите 5 своих чисел:");
        System.out.print("Введите первое число: ");
        result = readInt();
        for (int i = 2; i <= 5; i++) {
            System.out.print("Введите число " + i + ": ");
            int next = readInt();
            result = lastNumSum(result, next);
        }
        System.out.println("Итого " + result);
    }

    //  ЗАДАНИЕ 2. УСЛОВИЯ

    // 1. Модуль числа
    public int abs(int x) {
        if (x < 0) {
            return -x;
        }
        return x;
    }

    private void runAbs() {
        System.out.print("Введите целое число x: ");
        int x = readInt();
        System.out.println("Модуль числа " + x + " равен " + abs(x));
    }

    // 4. Строка сравнения
    public String makeDecision(int x, int y) {
        if (x < y) {
            return x + " < " + y;
        } else if (x > y) {
            return x + " > " + y;
        } else {
            return x + " == " + y;
        }
    }

    private void runMakeDecision() {
        System.out.print("Введите первое число x: ");
        int x = readInt();
        System.out.print("Введите второе число y: ");
        int y = readInt();
        System.out.println("Результат сравнения: " + makeDecision(x, y));
    }

    // 5. Тройной максимум
    public int max3(int x, int y, int z) {
        int max = x;
        if (y > max) {
            max = y;
        }
        if (z > max) {
            max = z;
        }
        return max;
    }

    private void runMax3() {
        System.out.print("Введите x: ");
        int x = readInt();
        System.out.print("Введите y: ");
        int y = readInt();
        System.out.print("Введите z: ");
        int z = readInt();
        System.out.println("Максимальное из трех чисел: " + max3(x, y, z));
    }

    // 8. Возраст
    public String age(int x) {
        int lastTwoDigits = x % 100;
        int lastDigit = x % 10;
        String word;

        if (lastDigit == 1 && lastTwoDigits != 11) {
            word = "год";
        } else if (lastDigit >= 2 && lastDigit <= 4 && (lastTwoDigits < 12 || lastTwoDigits > 14)) {
            word = "года";
        } else {
            word = "лет";
        }

        return x + " " + word;
    }

    private void runAge() {
        System.out.print("Введите возраст (целое число): ");
        int x = readInt();
        System.out.println(age(x));
    }

    // 9. День недели
    public String day(int x) {
        String result;
        switch (x) {
            case 1:
                result = "понедельник";
                break;
            case 2:
                result = "вторник";
                break;
            case 3:
                result = "среда";
                break;
            case 4:
                result = "четверг";
                break;
            case 5:
                result = "пятница";
                break;
            case 6:
                result = "суббота";
                break;
            case 7:
                result = "воскресенье";
                break;
            default:
                result = "это не день недели";
        }
        return result;
    }

    private void runDay() {
        System.out.print("Введите номер дня недели (1-7): ");
        int x = readInt();
        System.out.println(day(x));
    }

    // ЗАДАНИЕ 3. ЦИКЛЫ

    // 2. Числа наоборот
    public String reverseListNums(int x) {
        StringBuilder sb = new StringBuilder();
        for (int i = x; i >= 0; i--) {
            sb.append(i);
            if (i > 0) {
                sb.append(" ");
            }
        }
        return sb.toString();
    }

    private void runReverseListNums() {
        System.out.print("Введите число x (>= 0): ");
        int x = readInt();
        System.out.println(reverseListNums(x));
    }

    // 3. Четные числа (без if)
    public String chet(int x) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i <= x; i += 2) {
            sb.append(i);
            sb.append(" ");
        }
        return sb.toString().trim();
    }

    private void runChet() {
        System.out.print("Введите число x (>= 0): ");
        int x = readInt();
        System.out.println(chet(x));
    }

    // 7. Квадрат
    public void square(int x) {
        for (int i = 0; i < x; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < x; j++) {
                row.append("*");
            }
            System.out.println(row);
        }
    }

    private void runSquare() {
        System.out.print("Введите размер квадрата x: ");
        int x = readInt();
        square(x);
    }

    // 8. Левый треугольник
    public void leftTriangle(int x) {
        for (int i = 1; i <= x; i++) {
            StringBuilder row = new StringBuilder();
            for (int j = 0; j < i; j++) {
                row.append("*");
            }
            System.out.println(row);
        }
    }

    private void runLeftTriangle() {
        System.out.print("Введите высоту треугольника x: ");
        int x = readInt();
        leftTriangle(x);
    }

    // 10. Угадайка
    public void guessGame() {
        int target = random.nextInt(10); // число от 0 до 9
        int attempts = 0;
        int guess;

        System.out.println("Загадано число от 0 до 9.");

        while (true) {
            System.out.print("Введите число от 0 до 9: ");
            guess = readInt();
            attempts++;

            if (guess == target) {
                System.out.println("Вы угадали!");
                break;
            } else {
                System.out.println("Вы не угадали.");
            }
        }

        System.out.println("Вы отгадали число за " + attempts + " попытки");
    }

    //ЗАДАНИЕ 4. МАССИВЫ 

    // 3. Поиск максимального по модулю
    public int maxAbs(int[] arr) {
        int result = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (Math.abs(arr[i]) > Math.abs(result)) {
                result = arr[i];
            }
        }
        return result;
    }

    private void runMaxAbs() {
        int[] arr = readIntArray();
        System.out.println("Элемент с наибольшим модулем: " + maxAbs(arr));
    }

    // 4. Добавление числа в массив
    public int[] add(int[] arr, int x, int pos) {
        int[] result = new int[arr.length + 1];

        for (int i = 0; i < pos; i++) {
            result[i] = arr[i];
        }

        result[pos] = x;

        for (int i = pos; i < arr.length; i++) {
            result[i + 1] = arr[i];
        }

        return result;
    }

    private void runAddValue() {
        int[] arr = readIntArray();
        System.out.print("Введите вставляемое число x: ");
        int x = readInt();
        System.out.print("Введите позицию pos (0.." + arr.length + "): ");
        int pos = readInt();
        int[] result = add(arr, x, pos);
        System.out.println("Результат: " + arrayToString(result));
    }

    // 5. Добавление массива в массив
    public int[] add(int[] arr, int[] ins, int pos) {
        int[] result = new int[arr.length + ins.length];

        for (int i = 0; i < pos; i++) {
            result[i] = arr[i];
        }

        for (int i = 0; i < ins.length; i++) {
            result[pos + i] = ins[i];
        }

        for (int i = pos; i < arr.length; i++) {
            result[i + ins.length] = arr[i];
        }

        return result;
    }

    private void runAddArray() {
        System.out.println("Основной массив:");
        int[] arr = readIntArray();
        System.out.println("Вставляемый массив:");
        int[] ins = readIntArray();
        System.out.print("Введите позицию pos (0.." + arr.length + "): ");
        int pos = readInt();
        int[] result = add(arr, ins, pos);
        System.out.println("Результат: " + arrayToString(result));
    }

    // 6. Реверс
    public void reverse(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    private void runReverse() {
        int[] arr = readIntArray();
        reverse(arr);
        System.out.println("Массив после реверса: " + arrayToString(arr));
    }

    // 9. Все вхождения
    public int[] findAll(int[] arr, int x) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                count++;
            }
        }

        int[] result = new int[count];
        int idx = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == x) {
                result[idx] = i;
                idx++;
            }
        }

        return result;
    }

    private void runFindAll() {
        int[] arr = readIntArray();
        System.out.print("Введите искомое число x: ");
        int x = readInt();
        int[] result = findAll(arr, x);
        System.out.println("Индексы вхождений: " + arrayToString(result));
    }