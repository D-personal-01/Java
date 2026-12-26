class relational {
    public static void main(String args[]){
        int a=105;
        int b=10;

        boolean result=a==b;
        System.out.println("Result:A==B: " + result);

        result= a>b;
        System.out.println("Result:A>B: " + result);

        a=b;
        result= b>=a &&a<=b;

        System.out.println("Result:B>=A && A<=B: " + result);
    }
}
