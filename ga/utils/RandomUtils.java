package ga.utils;

import java.util.Random;

public class RandomUtils {
    private static final Random random = new Random();

    public static double nextDouble(double min, double max) {
        return min + (max - min) * random.nextDouble();
    }

    public static int nextInt(int min, int max) {
        return random.nextInt(max - min) + min;
    }

    public static boolean nextBoolean() {
        return random.nextBoolean();
    }
}
