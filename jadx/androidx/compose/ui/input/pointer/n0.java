package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.a9;
import androidx.compose.ui.platform.l5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\bf\u0018\u00002\u00020\u0001J?\u0010\t\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00022'\u0010\b\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0003¢\u0006\u0002\b\u0007H¦@¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R*\u0010\u001e\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00168V@VX\u0097\u000e¢\u0006\u0012\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/n0;", "Landroidx/compose/ui/unit/e;", "R", "Lkotlin/Function2;", "Landroidx/compose/ui/input/pointer/c;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "T6", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "Lo0/n;", "n0", "extendedTouchPadding", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "", "_", "xa", "()Z", "D8", "(Z)V", "getInterceptOutOfBoundsChildEvents$annotations", "()V", "interceptOutOfBoundsChildEvents", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface n0 extends androidx.compose.ui.unit.e {

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static long a(@qd.l n0 n0Var) {
            return n0.super.n0();
        }

        @Deprecated
        public static boolean b(@qd.l n0 n0Var) {
            n0Var.getClass();
            return false;
        }

        public static /* synthetic */ void c() {
        }

        @a9
        @Deprecated
        public static int d(@qd.l n0 n0Var, long j10) {
            return n0.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int e(@qd.l n0 n0Var, float f10) {
            return n0.super.f8(f10);
        }

        @Deprecated
        public static void f(@qd.l n0 n0Var, boolean z10) {
            n0Var.getClass();
        }

        @a9
        @Deprecated
        public static float g(@qd.l n0 n0Var, long j10) {
            return n0.super.H(j10);
        }

        @a9
        @Deprecated
        public static float h(@qd.l n0 n0Var, float f10) {
            return f10 / n0Var.a();
        }

        @a9
        @Deprecated
        public static float i(@qd.l n0 n0Var, int i10) {
            return n0.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long j(@qd.l n0 n0Var, long j10) {
            return n0.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float k(@qd.l n0 n0Var, long j10) {
            return n0.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float l(@qd.l n0 n0Var, float f10) {
            return n0Var.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j m(@qd.l n0 n0Var, @qd.l androidx.compose.ui.unit.l lVar) {
            return n0.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long n(@qd.l n0 n0Var, long j10) {
            return n0.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long o(@qd.l n0 n0Var, float f10) {
            return n0.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long p(@qd.l n0 n0Var, float f10) {
            return n0.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long q(@qd.l n0 n0Var, int i10) {
            return n0.super.F1(i10);
        }
    }

    static /* synthetic */ boolean d1(n0 n0Var) {
        n0Var.getClass();
        return false;
    }

    static float e3(n0 n0Var, float f10) {
        return n0Var.a() * f10;
    }

    static float u2(n0 n0Var, float f10) {
        return f10 / n0Var.a();
    }

    default void D8(boolean z10) {
    }

    @qd.m
    <R> Object T6(@qd.l Function2<? super c, ? super Continuation<? super R>, ? extends Object> function2, @qd.l Continuation<? super R> continuation);

    long b();

    @qd.l
    l5 c();

    default long n0() {
        o0.n.f114514b.getClass();
        return o0.n.f114515c;
    }

    default boolean xa() {
        return false;
    }
}