class Calculation {
    // Method for adding two numbers
    void sum(int a, int b) {
        System.out.println(a + b);
    }

    // Overloaded method for adding three numbers
    void sum(int a, int b, int c) {
        System.out.println(a + b + c);
    }

    public static void main(String[] args) {
        Calculation obj = new Calculation();
        obj.sum(10, 10, 10);  // Calls the method with three arguments
        obj.sum(20, 20);  // Calls the method with two arguments
    }
}
