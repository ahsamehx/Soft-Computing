package ga.utils;

import java.util.Random;

public class RandomUtils {
    private static final Random RANDOM = new Random();
    public static Random getInstance() {
        return RANDOM;
    }
}