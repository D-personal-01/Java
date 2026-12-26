class logical {
    public static void main(String args[]){
        
        int a=15;
        int b=20;
        int c=25;
        int d=30;
        System.out.println(a>=b || c<=d);
        System.out.println(a>b || !(c<d));
        System.out.println(a<b && c>d);
        System.out.println(a<b && !(c>d));

    }
}
