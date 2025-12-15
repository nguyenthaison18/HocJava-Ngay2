public class HienThi20SoNguyenTo {
    public static void main(String[] args) {

        int numbers = 20;
        int count = 0;
        int N = 2;

        while (count < numbers) {

            boolean isPrime = true;

            for (int i = 2; i <= Math.sqrt(N); i++) {
                if (N % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(N + " ");
                count++;
            }

            N++;
        }
    }
}