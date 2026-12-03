package com.devdyna.cakesticklib.api.primitive;

import java.util.Objects;
import java.util.function.Function;

//based on org.apache.commons.lang3.function
public class MultiFunction {

    @FunctionalInterface
    public interface TriConsumer<T, U, V> {

        void accept(T t, U u, V v);

        default TriConsumer<T, U, V> andThen(
                TriConsumer<? super T, ? super U, ? super V> after) {
            Objects.requireNonNull(after);
            return (t, u, v) -> {
                accept(t, u, v);
                after.accept(t, u, v);
            };
        }
    }

    @FunctionalInterface
    public interface QuadConsumer<T, U, V, W> {

        void accept(T t, U u, V v, W w);

        default QuadConsumer<T, U, V, W> andThen(
                QuadConsumer<? super T, ? super U, ? super V, ? super W> after) {
            Objects.requireNonNull(after);
            return (t, u, v, w) -> {
                accept(t, u, v, w);
                after.accept(t, u, v, w);
            };
        }
    }

    @FunctionalInterface
    public interface PentaConsumer<T, U, V, W, X> {

        void accept(T t, U u, V v, W w, X x);

        default PentaConsumer<T, U, V, W, X> andThen(
                PentaConsumer<? super T, ? super U, ? super V, ? super W, ? super X> after) {
            Objects.requireNonNull(after);
            return (t, u, v, w, x) -> {
                accept(t, u, v, w, x);
                after.accept(t, u, v, w, x);
            };
        }
    }

    @FunctionalInterface
    public interface TriFunction<T, U, V, R> {

        R apply(T t, U u, V v);

        static <T, U, V, R> TriFunction<T, U, V, R> resolve(R result) {
            return (t, u, v) -> result;
        }

        default <W> TriFunction<T, U, V, W> andThen(
                Function<? super R, ? extends W> after) {
            Objects.requireNonNull(after);
            return (t, u, v) -> after.apply(apply(t, u, v));
        }
    }

    @FunctionalInterface
    public interface QuadFunction<T, U, V, W, R> {

        R apply(T t, U u, V v, W w);

        static <T, U, V, W, R> QuadFunction<T, U, V, W, R> resolve(R result) {
            return (t, u, v, w) -> result;
        }

        default <X> QuadFunction<T, U, V, W, X> andThen(
                Function<? super R, ? extends X> after) {
            Objects.requireNonNull(after);
            return (t, u, v, w) -> after.apply(apply(t, u, v, w));
        }
    }

    @FunctionalInterface
    public interface PentaFunction<T, U, V, W, X, R> {

        R apply(T t, U u, V v, W w, X x);

        static <T, U, V, W, X, R> PentaFunction<T, U, V, W, X, R> resolve(R result) {
            return (t, u, v, w, x) -> result;
        }

        default <Y> PentaFunction<T, U, V, W, X, Y> andThen(
                Function<? super R, ? extends Y> after) {
            Objects.requireNonNull(after);
            return (t, u, v, w, x) -> after.apply(apply(t, u, v, w, x));
        }

    }

}
