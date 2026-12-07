package androidx.compose.ui.input.pointer;

import androidx.compose.runtime.a9;
import androidx.compose.ui.platform.l5;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.RestrictsSuspension;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
/* JADX INFO: loaded from: classes2.dex */
@RestrictsSuspension
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0003\u001a\u00020\u0002H¦@¢\u0006\u0004\b\u0005\u0010\u0006JI\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010JG\u0010\u0011\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00072\u0006\u0010\t\u001a\u00020\b2'\u0010\u000e\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\n¢\u0006\u0002\b\rH\u0096@¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00168VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u0014\u0010\u001b\u001a\u00020\u00048&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001f\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006 À\u0006\u0003"}, d2 = {"Landroidx/compose/ui/input/pointer/c;", "Landroidx/compose/ui/unit/e;", "Landroidx/compose/ui/input/pointer/u;", "pass", "Landroidx/compose/ui/input/pointer/s;", "W8", "(Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "T", "", "timeMillis", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "g7", "(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "G2", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "Lo0/n;", "n0", "extendedTouchPadding", "Z8", "()Landroidx/compose/ui/input/pointer/s;", "currentEvent", "Landroidx/compose/ui/platform/l5;", "c", "()Landroidx/compose/ui/platform/l5;", "viewConfiguration", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface c extends androidx.compose.ui.unit.e {

    /* JADX INFO: compiled from: SuspendingPointerInputFilter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @Deprecated
        public static long b(@qd.l c cVar) {
            return c.super.n0();
        }

        @a9
        @Deprecated
        public static int c(@qd.l c cVar, long j10) {
            return c.super.Ha(j10);
        }

        @a9
        @Deprecated
        public static int d(@qd.l c cVar, float f10) {
            return c.super.f8(f10);
        }

        @a9
        @Deprecated
        public static float e(@qd.l c cVar, long j10) {
            return c.super.H(j10);
        }

        @a9
        @Deprecated
        public static float f(@qd.l c cVar, float f10) {
            return f10 / cVar.a();
        }

        @a9
        @Deprecated
        public static float g(@qd.l c cVar, int i10) {
            return c.super.I4(i10);
        }

        @a9
        @Deprecated
        public static long h(@qd.l c cVar, long j10) {
            return c.super.O0(j10);
        }

        @a9
        @Deprecated
        public static float i(@qd.l c cVar, long j10) {
            return c.super.s8(j10);
        }

        @a9
        @Deprecated
        public static float j(@qd.l c cVar, float f10) {
            return cVar.a() * f10;
        }

        @a9
        @qd.l
        @Deprecated
        public static o0.j k(@qd.l c cVar, @qd.l androidx.compose.ui.unit.l lVar) {
            return c.super.U4(lVar);
        }

        @a9
        @Deprecated
        public static long l(@qd.l c cVar, long j10) {
            return c.super.E5(j10);
        }

        @a9
        @Deprecated
        public static long m(@qd.l c cVar, float f10) {
            return c.super.i0(f10);
        }

        @a9
        @Deprecated
        public static long n(@qd.l c cVar, float f10) {
            return c.super.I1(f10);
        }

        @a9
        @Deprecated
        public static long o(@qd.l c cVar, int i10) {
            return c.super.F1(i10);
        }

        @qd.m
        @Deprecated
        public static <T> Object p(@qd.l c cVar, long j10, @qd.l Function2<? super c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
            return c.q3(cVar, j10, function2, continuation);
        }

        @qd.m
        @Deprecated
        public static <T> Object q(@qd.l c cVar, long j10, @qd.l Function2<? super c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
            return c.o6(cVar, j10, function2, continuation);
        }
    }

    static float L5(c cVar, float f10) {
        return cVar.a() * f10;
    }

    static float R5(c cVar, float f10) {
        return f10 / cVar.a();
    }

    static Object o6(c cVar, long j10, Function2 function2, Continuation continuation) {
        cVar.getClass();
        return function2.invoke(cVar, continuation);
    }

    static Object q3(c cVar, long j10, Function2 function2, Continuation continuation) {
        cVar.getClass();
        return function2.invoke(cVar, continuation);
    }

    static /* synthetic */ Object x1(c cVar, u uVar, Continuation continuation, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: awaitPointerEvent");
        }
        if ((i10 & 1) != 0) {
            uVar = u.Main;
        }
        return cVar.W8(uVar, continuation);
    }

    @qd.m
    default <T> Object G2(long j10, @qd.l Function2<? super c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return function2.invoke(this, continuation);
    }

    @qd.m
    Object W8(@qd.l u uVar, @qd.l Continuation<? super s> continuation);

    @qd.l
    s Z8();

    long b();

    @qd.l
    l5 c();

    @qd.m
    default <T> Object g7(long j10, @qd.l Function2<? super c, ? super Continuation<? super T>, ? extends Object> function2, @qd.l Continuation<? super T> continuation) {
        return function2.invoke(this, continuation);
    }

    default long n0() {
        o0.n.f114514b.getClass();
        return o0.n.f114515c;
    }
}