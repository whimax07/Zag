package com.github.whimax07;

import java.util.Iterator;
import java.util.Spliterator;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class Zip {

    public static <T, U> Iterable<Zipped<T, U>> zip(Iterable<T> iterableT, Iterable<U> iterableU) {
        return new Zag<>(iterableT, iterableU);
    }

    public static <T, U> Stream<Zipped<T, U>> stream(Iterable<T> iterableT, Iterable<U> iterableU) {
        final Spliterator<Zipped<T, U>> spliterator = new Zag<>(iterableT, iterableU).spliterator();
        return StreamSupport.stream(spliterator, false);
    }

    public static <T, U> Stream<Zipped<T, U>> parallelStream(Iterable<T> iterableT, Iterable<U> iterableU) {
        final Spliterator<Zipped<T, U>> spliterator = new Zag<>(iterableT, iterableU).spliterator();
        return StreamSupport.stream(spliterator, true);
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
