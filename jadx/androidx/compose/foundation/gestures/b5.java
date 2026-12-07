package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: ScrollableState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JC\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022'\u0010\t\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0002\b\bH¦@¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0013\u001a\u00020\u00108&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0015\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0017\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0014\u0010\u0019\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0012R\u0014\u0010\u001b\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0012R\u0016\u0010\u001f\u001a\u0004\u0018\u00010\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/b5;", "", "Landroidx/compose/foundation/z4;", "scrollPriority", "Lkotlin/Function2;", "Landroidx/compose/foundation/gestures/d4;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "c", "(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "delta", "b", "(F)F", "", "a", "()Z", "isScrollInProgress", "g", "canScrollForward", "l", "canScrollBackward", "k", "lastScrolledForward", "h", "lastScrolledBackward", "Landroidx/compose/foundation/z5;", "n", "()Landroidx/compose/foundation/z5;", "scrollIndicatorState", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface b5 {

    /* JADX INFO: compiled from: ScrollableState.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static boolean a(@qd.l b5 b5Var) {
            b5Var.getClass();
            return true;
        }

        @Deprecated
        public static boolean b(@qd.l b5 b5Var) {
            b5Var.getClass();
            return true;
        }

        @Deprecated
        public static boolean c(@qd.l b5 b5Var) {
            b5Var.getClass();
            return false;
        }

        @Deprecated
        public static boolean d(@qd.l b5 b5Var) {
            b5Var.getClass();
            return false;
        }

        @qd.m
        @Deprecated
        public static androidx.compose.foundation.z5 e(@qd.l b5 b5Var) {
            b5Var.getClass();
            return null;
        }
    }

    static /* synthetic */ boolean d(b5 b5Var) {
        b5Var.getClass();
        return false;
    }

    static /* synthetic */ androidx.compose.foundation.z5 e(b5 b5Var) {
        b5Var.getClass();
        return null;
    }

    static /* synthetic */ boolean f(b5 b5Var) {
        b5Var.getClass();
        return false;
    }

    static /* synthetic */ Object i(b5 b5Var, androidx.compose.foundation.z4 z4Var, Function2 function2, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scroll");
        }
        if ((i10 & 1) != 0) {
            z4Var = androidx.compose.foundation.z4.Default;
        }
        return b5Var.c(z4Var, function2, continuation);
    }

    static /* synthetic */ boolean j(b5 b5Var) {
        b5Var.getClass();
        return true;
    }

    static /* synthetic */ boolean m(b5 b5Var) {
        b5Var.getClass();
        return true;
    }

    boolean a();

    float b(float f10);

    @qd.m
    Object c(@qd.l androidx.compose.foundation.z4 z4Var, @qd.l Function2<? super d4, ? super Continuation<? super Unit>, ? extends Object> function2, @qd.l Continuation<? super Unit> continuation);

    default boolean g() {
        return true;
    }

    default boolean h() {
        return false;
    }

    default boolean k() {
        return false;
    }

    default boolean l() {
        return true;
    }

    @qd.m
    default androidx.compose.foundation.z5 n() {
        return null;
    }
}