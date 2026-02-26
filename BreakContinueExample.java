public class BreakContinueExample {
    public static void main(String[] args) {

        for (int i = 1; i <= 50; i++) {

            if (i == 40) {
                break; 
            }

            if (i % 5 == 0) {
                continue; 
            }

            System.out.print(i + " ");
        }
    }
}