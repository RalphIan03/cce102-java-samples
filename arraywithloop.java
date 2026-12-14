public class arraywithloop {
    public static void main(String[] args) {
        String[] cars = {"BMW", "Volvo", "Toyota", "Honda","Toyota", "Honda","Toyota", "Honda","Toyota", "Honda","Toyota", "Honda", };
 
        for(int i = 0; i<cars.length; i++ ){
            System.out.println(cars[i]);
        }

        // for (String car : cars) {
        //     System.out.println(car);    
        // }
    }
}
