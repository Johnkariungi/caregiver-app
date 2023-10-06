class FizBuzz {
    public static void printFizzBuzz(int num) {
        if (num % 3 == 0) {
            System.out.println("Fizz");
        } else if (num % 5 == 0) {
            System.out.println("Buzz");
        } else {
            System.out.println(num);
        }
    }

    public static void main(String[] args) {
        for (int i = 1; i <= 100; i++) {
            printFizzBuzz(i);
        }
    }
}