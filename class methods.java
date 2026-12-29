class cal {
    public int add(int a, int b) {
        return a + b;
    }
}
class method {
    public static void main(String[] args) {
        int num1 = 10;
        int num2 = 85;

        cal cl=new cal();
        int result = cl.add(num1, num2);

        System.out.println("The sum of " + num1 + " and " + num2 + " is " + result);

    }
}    