public class ifdemo {
    public static void main(String[] args) {
        int x = 18;
        int y = 18;

        if (x > y) {
            System.out.println(x + " is greater than " + y);
            System.out.println("Hello World");
        }else if(x < y){
            System.out.println(x + " is less than "+ y);
            System.out.println("Good bye World");
        }else if( x == y){
            System.out.println("OK bye");
        }else{
            System.out.println("Tarantado!");
        }

        // if(x > y){
        // System.out.println(x + " is greater than 20");
        // System.out.println("Goodbye World");
        // }

        boolean matulog = true;

        // if(!(matulog || y > x) || x > (y*=10)){
        // System.out.println("Good night");
        // }

        // System.out.println("Ok Bye");

        // if(!matulog){
        // System.out.println("hello");
        // }
        // System.out.println("Bye");

    }
}