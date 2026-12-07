package kotlin.ranges;

import kotlin.ExperimentalStdlibApi;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: Ranges.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0010\u001c\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0004\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a2\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0087\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\n*\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\u0087\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\u0006*\u00020\t2\u0006\u0010\u0002\u001a\u00020\tH\u0087\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\n*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\"\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006*\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u000fH\u0087\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001aB\u0010\u0019\u001a\u00020\u0018\"\b\b\u0000\u0010\u0001*\u00020\u0014\"\u0018\b\u0001\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u0003*\b\u0012\u0004\u0012\u00028\u00000\u0015*\u00028\u00012\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0087\n¢\u0006\u0004\b\u0019\u0010\u001a\u001aB\u0010\u001b\u001a\u00020\u0018\"\b\b\u0000\u0010\u0001*\u00020\u0014\"\u0018\b\u0001\u0010\u0016*\b\u0012\u0004\u0012\u00028\u00000\u0006*\b\u0012\u0004\u0012\u00028\u00000\u0015*\u00028\u00012\b\u0010\u0017\u001a\u0004\u0018\u00018\u0000H\u0087\n¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010!\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"", "T", "that", "Lkotlin/ranges/ClosedRange;", "f", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lkotlin/ranges/ClosedRange;", "Lkotlin/ranges/OpenEndRange;", "i", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Lkotlin/ranges/OpenEndRange;", "", "Lkotlin/ranges/ClosedFloatingPointRange;", "d", "(DD)Lkotlin/ranges/ClosedFloatingPointRange;", "g", "(DD)Lkotlin/ranges/OpenEndRange;", "", "e", "(FF)Lkotlin/ranges/ClosedFloatingPointRange;", "h", "(FF)Lkotlin/ranges/OpenEndRange;", "", "", "R", "element", "", "b", "(Lkotlin/ranges/ClosedRange;Ljava/lang/Object;)Z", "c", "(Lkotlin/ranges/OpenEndRange;Ljava/lang/Object;)Z", "isPositive", "", "step", "", "a", "(ZLjava/lang/Number;)V", "kotlin-stdlib"}, k = 5, mv = {2, 2, 0}, xi = 49, xs = "kotlin/ranges/RangesKt")
class g {
    public static final void a(boolean z10, @l Number step) {
        Intrinsics.p(step, "step");
        if (z10) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + org.apache.commons.io.j.f116242a);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Lkotlin/ranges/ClosedRange<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @SinceKotlin(version = "1.3")
    @InlineOnly
    private static final boolean b(ClosedRange closedRange, Object obj) {
        Intrinsics.p(closedRange, "<this>");
        return obj != null && closedRange.b((Comparable) obj);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Ljava/lang/Object;R::Lkotlin/ranges/OpenEndRange<TT;>;:Ljava/lang/Iterable<+TT;>;>(TR;TT;)Z */
    @SinceKotlin(version = "1.9")
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    @InlineOnly
    private static final boolean c(OpenEndRange openEndRange, Object obj) {
        Intrinsics.p(openEndRange, "<this>");
        return obj != null && openEndRange.b((Comparable) obj);
    }

    @SinceKotlin(version = "1.1")
    @l
    public static final ClosedFloatingPointRange<Double> d(double d10, double d11) {
        return new a(d10, d11);
    }

    @SinceKotlin(version = "1.1")
    @l
    public static ClosedFloatingPointRange<Float> e(float f10, float f11) {
        return new b(f10, f11);
    }

    @l
    public static final <T extends Comparable<? super T>> ClosedRange<T> f(@l T t10, @l T that) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(that, "that");
        return new d(t10, that);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static OpenEndRange<Double> g(double d10, double d11) {
        return new e(d10, d11);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final OpenEndRange<Float> h(float f10, float f11) {
        return new f(f10, f11);
    }

    @SinceKotlin(version = "1.9")
    @l
    @WasExperimental(markerClass = {ExperimentalStdlibApi.class})
    public static final <T extends Comparable<? super T>> OpenEndRange<T> i(@l T t10, @l T that) {
        Intrinsics.p(t10, "<this>");
        Intrinsics.p(that, "that");
        return new c(t10, that);
    }
}