public class MyArray {

    public static void main(String[] args) {
        String[] students = {"Roshan", "Sudip", "Manish"};
        int[] numbers = {1, 5, 10, 100};

        System.out.println(students[0]);

        students[0] = "Shuvam";
        System.out.println(students[0]);

        System.out.println("There are " + students.length + " students in the class");

        for (int i = 0; i < students.length; i++) {
            System.out.println(students[i]);
        }

        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }
    }
}
