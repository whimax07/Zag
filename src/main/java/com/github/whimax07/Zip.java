package com.github.whimax07;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;

public class Zip {

    public static <T, U> Iterable<Zipped<T, U>> zip(Iterable<T> iterableT, Iterable<U> iterableU) {
        return new Zag<>(iterableT, iterableU);
    }



    public record Zipped<T, U>(T left, U right) {  }

    private record Zag<T, U>(Iterable<T> iterableT, Iterable<U> iterableU) implements Iterable<Zipped<T, U>> {

        @Override
        public Iterator<Zipped<T, U>> iterator() {
            final Iterator<T> iteratorT = iterableT.iterator();
            final Iterator<U> iteratorU = iterableU.iterator();

            return new Iterator<>() {
                @Override
                public boolean hasNext() {
                    return iteratorT.hasNext() && iteratorU.hasNext();
                }

                @Override
                public Zipped<T, U> next() {
                    return new Zipped<>(iteratorT.next(), iteratorU.next());
                }
            };
        }

        @Override
        public void forEach(Consumer<? super Zipped<T, U>> action) {
            Iterable.super.forEach(action);
        }

        @Override
        public Spliterator<Zipped<T, U>> spliterator() {
            return Iterable.super.spliterator();
        }

    }

}
