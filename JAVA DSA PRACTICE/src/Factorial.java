public class Factorial {
    public static void main(String[] args) {
        int a = 48;
        int reverseNumber = reverseNumberOf(a);
        int countZeroes = countZeroesIn(a, 0);
        System.out.println(countZeroes);
    }

    public static int countZeroesIn(int a, int count) {
        if (a / 10 == 0) {
            return count;
        } else {
            return countZeroesIn(a/10, a%10 == 0 ? ++count : count);
        }
//        return 0;
    }
    public static int reverseNumberOf(int a) {
        if (a / 10 == 0) {
            return a;
        } else {
            return (a%10 * 10) + reverseNumberOf(a/10);
        }
//        return 0;
    }

    public static int sumOfDigitsOf(int a) {
        if (a / 10 == 0) {
            return a;
        } else {
            return (a % 10) * sumOfDigitsOf(a/10);
        }
//        return 0;
    }
    public static int fatorialOf(int a) {
        if (a == 1) {
            return 1;
        } else {
            return a * fatorialOf(a - 1);
        }
//        return 0;
    }
}
