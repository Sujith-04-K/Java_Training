public class JudgeCircleInRoom {
    public static void main(String[] args) {
        String moves = "UUUUDD"; 
        int x = 0, y = 0;
        int limit = 2; 
        for (char move : moves.toCharArray()) {
            switch (move) {
                case 'U':
                    if (y < limit) y++; 
                    break;
                case 'D':
                    if (y > -limit) y--; 
                    break;
                case 'L':
                    if (x > -limit) x--; 
                    break;
                case 'R':
                    if (x < limit) x++;
                    break;
            }
        }
        boolean isBackAtStart = (x == 0 && y == 0);
        System.out.println("Returned to origin? " + isBackAtStart);
        System.out.println("Final Position: (" + x + ", " + y + ")");
    }
}