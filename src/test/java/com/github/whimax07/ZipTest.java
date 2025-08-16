package com.github.whimax07;

import com.github.whimax07.Zip.Zipped;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ZipTest {

    @Test
    void zip_Api() {
        final List<String> letters = List.of("a", "b", "c");
        final List<Integer> numbers = List.of(1, 2, 3);

        for (var z : Zip.zip(letters, numbers)) {
            final String left = z.left();
            final Integer right = z.right();
        }

    }

}