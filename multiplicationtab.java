public class multiplicationtab {
    public static void main(String[] args) {
        int row = 1;
        int column = 1;
        int total = 0;
        while (row <= 4) {
            while (column <= 4) {
                System.out.print(column * row + "\t");
                total += column * row;
                column++;
            }
            column = 1;
            System.out.println();
            row++;
        }

        System.out.println("The total is: " + total);
    }
}
