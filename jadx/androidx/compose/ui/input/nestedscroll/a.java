package androidx.compose.ui.input.nestedscroll;

import androidx.compose.ui.unit.d0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: NestedScrollModifier.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\f\u0010\rJ \u0010\u000e\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u000bH\u0096@¢\u0006\u0004\b\u000e\u0010\u000fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0010À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/nestedscroll/a;", "", "Lo0/g;", "available", "Landroidx/compose/ui/input/nestedscroll/g;", "source", "ja", "(JI)J", "consumed", "L2", "(JJI)J", "Landroidx/compose/ui/unit/d0;", "k5", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "M0", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: androidx.compose.ui.input.nestedscroll.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NestedScrollModifier.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0242a {
        @m
        @Deprecated
        public static Object a(@l a aVar, long j10, long j11, @l Continuation<? super d0> continuation) {
            return a.b4(aVar, j10, j11, continuation);
        }

        @Deprecated
        public static long b(@l a aVar, long j10, long j11, int i10) {
            return a.super.L2(j10, j11, i10);
        }

        @m
        @Deprecated
        public static Object c(@l a aVar, long j10, @l Continuation<? super d0> continuation) {
            return a.ob(aVar, j10, continuation);
        }

        @Deprecated
        public static long d(@l a aVar, long j10, int i10) {
            return a.super.ja(j10, i10);
        }
    }

    static Object A6(a aVar, long j10, long j11, Continuation<? super d0> continuation) {
        d0.f37227b.getClass();
        return d0.b(d0.f37228c);
    }

    static Object Aa(a aVar, long j10, Continuation<? super d0> continuation) {
        d0.f37227b.getClass();
        return d0.b(d0.f37228c);
    }

    static Object b4(a aVar, long j10, long j11, Continuation continuation) {
        aVar.getClass();
        return A6(aVar, j10, j11, continuation);
    }

    static Object ob(a aVar, long j10, Continuation continuation) {
        aVar.getClass();
        return Aa(aVar, j10, continuation);
    }

    default long L2(long j10, long j11, int i10) {
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @m
    default Object M0(long j10, long j11, @l Continuation<? super d0> continuation) {
        return A6(this, j10, j11, continuation);
    }

    default long ja(long j10, int i10) {
        o0.g.f114490b.getClass();
        return o0.g.f114491c;
    }

    @m
    default Object k5(long j10, @l Continuation<? super d0> continuation) {
        return Aa(this, j10, continuation);
    }
}