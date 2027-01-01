import java.util.Scanner;

class student {
    String name;
    int age;
    student(String name, int age) {
        this.name = name;
        this.age = age;
    }
}

class Object_arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        student arr[] = new student[2];

    for(int i=0;i<arr.length;i++){
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter age: ");
        int age = sc.nextInt();
        sc.nextLine(); 
        arr[i]=new student(name, age);
    }

    System.out.print("Array Elements are: [");
    for(int i=0;i<arr.length;i++){  
        
        System.out.println("Name: " + arr[i].name + ", Age: " + arr[i].age + "; ");
    }
    System.out.println("]");
    sc.close();
}
}