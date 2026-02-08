public class Lab1Q5 {

    public int add(int a, int b) {
        return a + b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int square(int a) {
        return multiply(a, a);
    }

    public int equation1(int a, int b, int c, int d) {
        int firstProduct = multiply(a, b);
        int secondProduct = multiply(c, d);
        int sum = add(firstProduct, secondProduct);
        return square(sum);
    }

    public int equation2(int a, int b, int c, int d) {
        int firstSum = add(a, b);
        int secondSum = add(c, d);

        int firstSquare = square(firstSum);
        int secondSquare = square(secondSum);

        return add(firstSquare, secondSquare);
    }
}
