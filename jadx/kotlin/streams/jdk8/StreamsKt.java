package kotlin.streams.jdk8;

import java.util.Iterator;
import java.util.List;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import qd.l;

/* JADX INFO: compiled from: Streams.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\t\u001a%\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002*\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0002*\u00020\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0019\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0002*\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a%\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013*\u00020\u0005H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0019\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0013*\u00020\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0013*\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"T", "Ljava/util/stream/Stream;", "Lkotlin/sequences/Sequence;", "e", "(Ljava/util/stream/Stream;)Lkotlin/sequences/Sequence;", "Ljava/util/stream/IntStream;", "", "c", "(Ljava/util/stream/IntStream;)Lkotlin/sequences/Sequence;", "Ljava/util/stream/LongStream;", "", "d", "(Ljava/util/stream/LongStream;)Lkotlin/sequences/Sequence;", "Ljava/util/stream/DoubleStream;", "", "b", "(Ljava/util/stream/DoubleStream;)Lkotlin/sequences/Sequence;", "f", "(Lkotlin/sequences/Sequence;)Ljava/util/stream/Stream;", "", "k", "(Ljava/util/stream/Stream;)Ljava/util/List;", "i", "(Ljava/util/stream/IntStream;)Ljava/util/List;", "j", "(Ljava/util/stream/LongStream;)Ljava/util/List;", "h", "(Ljava/util/stream/DoubleStream;)Ljava/util/List;", "kotlin-stdlib-jdk8"}, k = 2, mv = {2, 2, 0}, xi = 48)
@JvmName(name = "StreamsKt")
public final class StreamsKt {
    @SinceKotlin(version = "1.2")
    @l
    public static final Sequence<Double> b(@l final DoubleStream doubleStream) {
        Intrinsics.p(doubleStream, "<this>");
        return new Sequence<Double>() { // from class: kotlin.streams.jdk8.StreamsKt$asSequence$$inlined$Sequence$4
            @Override // kotlin.sequences.Sequence
            public Iterator<Double> iterator() {
                Iterator<Double> it = doubleStream.iterator();
                Intrinsics.o(it, "iterator(...)");
                return it;
            }
        };
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final Sequence<Integer> c(@l final IntStream intStream) {
        Intrinsics.p(intStream, "<this>");
        return new Sequence<Integer>() { // from class: kotlin.streams.jdk8.StreamsKt$asSequence$$inlined$Sequence$2
            @Override // kotlin.sequences.Sequence
            public Iterator<Integer> iterator() {
                Iterator<Integer> it = intStream.iterator();
                Intrinsics.o(it, "iterator(...)");
                return it;
            }
        };
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final Sequence<Long> d(@l final LongStream longStream) {
        Intrinsics.p(longStream, "<this>");
        return new Sequence<Long>() { // from class: kotlin.streams.jdk8.StreamsKt$asSequence$$inlined$Sequence$3
            @Override // kotlin.sequences.Sequence
            public Iterator<Long> iterator() {
                Iterator<Long> it = longStream.iterator();
                Intrinsics.o(it, "iterator(...)");
                return it;
            }
        };
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final <T> Sequence<T> e(@l final Stream<T> stream) {
        Intrinsics.p(stream, "<this>");
        return new Sequence<T>() { // from class: kotlin.streams.jdk8.StreamsKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            public Iterator<T> iterator() {
                Iterator<T> it = stream.iterator();
                Intrinsics.o(it, "iterator(...)");
                return it;
            }
        };
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final <T> Stream<T> f(@l final Sequence<? extends T> sequence) {
        Intrinsics.p(sequence, "<this>");
        Stream<T> stream = StreamSupport.stream(new Supplier() { // from class: kotlin.streams.jdk8.a
            @Override // java.util.function.Supplier
            public final Object get() {
                return StreamsKt.g(sequence);
            }
        }, 16, false);
        Intrinsics.o(stream, "stream(...)");
        return stream;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Spliterator g(Sequence sequence) {
        return Spliterators.spliteratorUnknownSize(sequence.iterator(), 16);
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final List<Double> h(@l DoubleStream doubleStream) {
        Intrinsics.p(doubleStream, "<this>");
        double[] array = doubleStream.toArray();
        Intrinsics.o(array, "toArray(...)");
        return ArraysKt.p(array);
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final List<Integer> i(@l IntStream intStream) {
        Intrinsics.p(intStream, "<this>");
        int[] array = intStream.toArray();
        Intrinsics.o(array, "toArray(...)");
        return ArraysKt.r(array);
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final List<Long> j(@l LongStream longStream) {
        Intrinsics.p(longStream, "<this>");
        long[] array = longStream.toArray();
        Intrinsics.o(array, "toArray(...)");
        return ArraysKt.s(array);
    }

    @SinceKotlin(version = "1.2")
    @l
    public static final <T> List<T> k(@l Stream<T> stream) {
        Intrinsics.p(stream, "<this>");
        Object objCollect = stream.collect(Collectors.toList());
        Intrinsics.o(objCollect, "collect(...)");
        return (List) objCollect;
    }
}