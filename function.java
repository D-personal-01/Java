class function {

    public static int add(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        int num1 = 14;
        int num2 = 16;

        int sum = add(num1, num2);
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum);
    }
}
