
public class Main {
    public static void main(String[] args) {
        int i = 0;
        while (i <= 10) {
            i++;
            switch (i) {
                case 1 -> {
                    continue;
                }
                case 2 -> {
                    System.out.println(i);
                }
            }
            System.out.println(i);
        }
    }
}