public class forloop {

    public static void main(String[] args) {
        int total = 0;
        for(int x=1; x<=10; x++){
            System.out.println(x);
            total+=x;
        }

        System.out.println("The total value is: " + total);
    }
}