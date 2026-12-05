package com.sana.service.merchant;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomGenerator {
    List<Integer> ints = new ArrayList<>();
    int i = 0;

    public RandomGenerator() {
        for (int i = 0; i < 10000; i++) {
            ints.add(i);
        }
        Collections.shuffle(ints);
    }

    int nextInt() {
        return ints.get(i++);
    }
}
