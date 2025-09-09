class Calculation2 {
    // Method for adding two integers
    void sum(int a, int b) {
        System.out.println(a + b);
    }

    // Overloaded method for adding two doubles
    void sum(double a, double b) {
        System.out.println(a + b);
    }

    public static void main(String[] args) {
        Calculation2 obj = new Calculation2();
        obj.sum(10.5, 10.5);  // Calls the method for double
        obj.sum(20, 20);  // Calls the method for integers
    }
}
