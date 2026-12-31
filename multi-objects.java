class cal{

    int a=10;

}



class Objects {

    
    public static void main(String[] args) {
        cal obj1 = new cal();
        cal obj2 = new cal();
        System.out.println(obj1.a);
        System.out.println(obj2.a);
     

        obj1.a+=40;

        System.out.println(obj1.a);
        System.out.println(obj2.a);
       
    }
    
}
