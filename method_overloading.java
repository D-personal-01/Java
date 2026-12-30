class method_overloading {

    public  int add(int a, int b) {
        return a + b;
    }

    public  int add(int a, int b, int c) {
        return a + b + c;
    }
}



class mainfunction {


    public static void main(String[] args) {
        int num1 = 14;
        int num2 = 16;
        int num3 = 18;

        method_overloading mo = new method_overloading();

        int sum2 = mo.add(num1, num2, num3);
        int sum1 = mo.add(num1, num2);

        System.out.println("The sum of " + num1 + " and " + num2 + " is " + sum1);
        System.out.println("The sum of " + num1 + ", " + num2 + ", and " + num3 + " is " + sum2);
    }
}


