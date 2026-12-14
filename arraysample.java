public class arraysample {
    public static void main(String[] args) {
        String[] cars = new String[4];

        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);

        cars[0] = "BMW";
        cars[1] = "Volvo";
        cars[2] = "Toyota";
        cars[3] = "Honda";

        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);

        cars[2] = "Ferrari";

        System.out.println(cars[0]);
        System.out.println(cars[1]);
        System.out.println(cars[2]);
        System.out.println(cars[3]);


    }
}