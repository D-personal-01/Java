class Nested {
    public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {

            System.out.println();
            System.out.println("Outer Loop Iteration: " + i);

            for (int j = 1; j <= 3; j++) {
                System.out.println("    Inner Loop Iteration: " + j);
            }
            System.out.println();
        }
        System.out.println("End of nested loops");
    }
}
