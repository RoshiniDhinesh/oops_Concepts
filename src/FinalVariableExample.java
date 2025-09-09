public class FinalVariableExample {
     final int speedLimit = 60;  // Final variable

    public static void main(String[] args) {
        FinalVariableExample obj = new FinalVariableExample();
//         Uncommenting the next line will cause an error:
//         obj.speedLimit = 70;  // This will throw an error as speedLimit is final
        System.out.println("Speed limit is: " + obj.speedLimit);
    }
}
