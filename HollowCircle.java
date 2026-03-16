public class HollowCircle {
    public static void main(String[] args) {

        int r = 5;

        for (int i = -r; i <= r; i++) {
            for (int j = -r; j <= r; j++) {

                int dist = i*i + j*j;

                if (dist >= r*r - r && dist <= r*r + r) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }

            }
            System.out.println();
        }
    }
}