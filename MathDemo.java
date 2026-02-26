public class MathDemo {

    public int min(int a, int b) {
        return (a < b) ? a : b;
    }

    public int max(int a, int b) {
        return (a > b) ? a : b;
    }

    public int sum(int[] args) {
        int total = 0;
        for (int num : args) {
            total += num;
        }
        return total;
    }

    public static void main(String[] args) {
        MathDemo demo = new MathDemo();

        //7b
        System.out.println("min(10, 20)  = " + demo.min(10, 20));

        //7a
        System.out.println("max(10, 20)  = " + demo.max(10, 20));

        //7c
        int[] numbers = {1, 2, 3, 4, 5};
        System.out.println("sum({1,2,3,4,5}) = " + demo.sum(numbers));

    }
}
