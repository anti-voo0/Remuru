package androidx.core.util;

import android.util.Range;
import androidx.annotation.x0;
import kotlin.Metadata;
import kotlin.ranges.ClosedRange;

/* JADX INFO: compiled from: Range.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\u00028\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u0087\f¢\u0006\u0004\b\u0004\u0010\u0005\u001a8\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010\u0006\u001a\u00028\u0000H\u0087\n¢\u0006\u0004\b\u0007\u0010\b\u001a>\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\n¢\u0006\u0004\b\n\u0010\u000b\u001a>\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\f¢\u0006\u0004\b\f\u0010\u000b\u001a/\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a/\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "T", "that", "Landroid/util/Range;", "d", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)Landroid/util/Range;", "value", "c", "(Landroid/util/Range;Ljava/lang/Comparable;)Landroid/util/Range;", "other", "b", "(Landroid/util/Range;Landroid/util/Range;)Landroid/util/Range;", "a", "Lkotlin/ranges/ClosedRange;", "e", "(Landroid/util/Range;)Lkotlin/ranges/ClosedRange;", "f", "(Lkotlin/ranges/ClosedRange;)Landroid/util/Range;", "core-ktx_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class a0 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: Range.kt */
    @Metadata(d1 = {"\u0000\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001R\u001c\u0010\u0005\u001a\n \u0002*\u0004\u0018\u00018\u00008\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u001c\u0010\u0007\u001a\n \u0002*\u0004\u0018\u00018\u00008\u00008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004¨\u0006\b"}, d2 = {"androidx/core/util/a0$a", "Lkotlin/ranges/ClosedRange;", "kotlin.jvm.PlatformType", "e", "()Ljava/lang/Comparable;", "endInclusive", "B", "start", "core-ktx_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class a<T> implements ClosedRange<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Range<T> f43615a;

        a(Range<T> range) {
            this.f43615a = range;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // kotlin.ranges.ClosedRange
        public Comparable B() {
            return this.f43615a.getLower();
        }

        /* JADX WARN: Incorrect types in method signature: (TT;)Z */
        @Override // kotlin.ranges.ClosedRange
        public boolean b(Comparable comparable) {
            return ClosedRange.DefaultImpls.a(this, comparable);
        }

        /* JADX WARN: Incorrect return type in method signature: ()TT; */
        @Override // kotlin.ranges.ClosedRange
        public Comparable e() {
            return this.f43615a.getUpper();
        }

        @Override // kotlin.ranges.ClosedRange
        public boolean isEmpty() {
            return ClosedRange.DefaultImpls.b(this);
        }
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> Range<T> a(@qd.l Range<T> range, @qd.l Range<T> range2) {
        return range.intersect(range2);
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> Range<T> b(@qd.l Range<T> range, @qd.l Range<T> range2) {
        return range.extend(range2);
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> Range<T> c(@qd.l Range<T> range, @qd.l T t10) {
        return range.extend(t10);
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> Range<T> d(@qd.l T t10, @qd.l T t11) {
        return new Range<>(t10, t11);
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> ClosedRange<T> e(@qd.l Range<T> range) {
        return new a(range);
    }

    @qd.l
    @x0(21)
    public static final <T extends Comparable<? super T>> Range<T> f(@qd.l ClosedRange<T> closedRange) {
        return new Range<>(closedRange.B(), closedRange.e());
    }
}