

class stationary{
    public String pen(int in){
        if (in < 5){
            return "No pen given";
        }
        else if (in < 10){
            return "You have non grip pen";
        }
        else {
            return "You have grip pen";
        }
    }
    public String pencil(int in){
        if (in < 5){
            return "No pencil given";
        }
        else {
            return "You have pencil";
        }
    }
    public String eraser(int in){
        if (in < 5){
            return "No eraser given";
        }
        else {
            return "You have eraser";
        }
    }
}


class Multi_method{
    public static void main(String[] args){
        stationary s = new stationary();
        System.out.println(s.pen(6));
        System.out.println(s.pencil(7));
        System.out.println(s.eraser(12));
    }
}