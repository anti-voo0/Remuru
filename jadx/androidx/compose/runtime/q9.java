package androidx.compose.runtime;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JH\u0010\u000f\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072.\b\b\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\rH\u0087\b¢\u0006\u0004\b\u000f\u0010\u0010JI\u0010\u0012\u001a\u00020\f\"\u0004\b\u0001\u0010\u00112\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u0012\u0010\u0013JH\u0010\u0014\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072.\b\b\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\rH\u0087\b¢\u0006\u0004\b\u0014\u0010\u0010JI\u0010\u0015\u001a\u00020\f\"\u0004\b\u0001\u0010\u00112\u0006\u0010\b\u001a\u00028\u00012,\u0010\u000e\u001a(\u0012\u0004\u0012\u00028\u0000\u0012\u0013\u0012\u00118\u0001¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u0015\u0010\u0013J&\u0010\u0017\u001a\u00020\f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\r¢\u0006\u0004\b\u0017\u0010\u0018J:\u0010\u0019\u001a\u00020\f\"\u0004\b\u0001\u0010\u00112\u0006\u0010\b\u001a\u00028\u00012\u001d\u0010\u000e\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0002\b\r¢\u0006\u0004\b\u0019\u0010\u0013J&\u0010\u001a\u001a\u00020\f2\u0017\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0\u0016¢\u0006\u0002\b\r¢\u0006\u0004\b\u001a\u0010\u0018J\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b$\u0010%\u0012\u0004\b&\u0010'\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006("}, d2 = {"Landroidx/compose/runtime/q9;", "T", "", "Landroidx/compose/runtime/h0;", "composer", "d", "(Landroidx/compose/runtime/h0;)Landroidx/compose/runtime/h0;", "", "value", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", "Lkotlin/ExtensionFunctionType;", "block", "n", "(Landroidx/compose/runtime/h0;ILkotlin/jvm/functions/Function2;)V", "V", "o", "(Landroidx/compose/runtime/h0;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "r", "s", "Lkotlin/Function1;", "j", "(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V", "i", "l", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/h0;", "g", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class q9<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h0 f31029a;

    private /* synthetic */ q9(h0 h0Var) {
        this.f31029a = h0Var;
    }

    public static Unit a(Function1 function1, Object obj, Unit unit) {
        function1.invoke(obj);
        return Unit.f107790a;
    }

    public static Unit b(Function1 function1, Object obj, Unit unit) {
        function1.invoke(obj);
        return Unit.f107790a;
    }

    public static final /* synthetic */ q9 c(h0 h0Var) {
        return new q9(h0Var);
    }

    @qd.l
    public static <T> h0 d(@qd.l h0 h0Var) {
        return h0Var;
    }

    public static boolean e(h0 h0Var, Object obj) {
        return (obj instanceof q9) && Intrinsics.g(h0Var, ((q9) obj).f31029a);
    }

    public static final boolean f(h0 h0Var, h0 h0Var2) {
        return Intrinsics.g(h0Var, h0Var2);
    }

    @PublishedApi
    public static /* synthetic */ void g() {
    }

    public static int h(h0 h0Var) {
        return h0Var.hashCode();
    }

    public static final <V> void i(h0 h0Var, V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        if (h0Var.Y()) {
            h0Var.p(v10, function2);
        }
    }

    public static final void j(h0 h0Var, @qd.l final Function1<? super T, Unit> function1) {
        if (h0Var.Y()) {
            h0Var.p(Unit.f107790a, new Function2() { // from class: androidx.compose.runtime.o9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    function1.invoke(obj);
                    return Unit.f107790a;
                }
            });
        }
    }

    private static final Unit k(Function1 function1, Object obj, Unit unit) {
        function1.invoke(obj);
        return Unit.f107790a;
    }

    public static final void l(h0 h0Var, @qd.l final Function1<? super T, Unit> function1) {
        h0Var.p(Unit.f107790a, new Function2() { // from class: androidx.compose.runtime.p9
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                function1.invoke(obj);
                return Unit.f107790a;
            }
        });
    }

    private static final Unit m(Function1 function1, Object obj, Unit unit) {
        function1.invoke(obj);
        return Unit.f107790a;
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Boxes more than than the generic overload")
    public static final /* synthetic */ void n(h0 h0Var, int i10, Function2<? super T, ? super Integer, Unit> function2) {
        if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(i10))) {
            androidx.compose.material.o.a(i10, h0Var, i10, function2);
        }
    }

    public static final <V> void o(h0 h0Var, V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), v10)) {
            h0Var.h0(v10);
            h0Var.p(v10, function2);
        }
    }

    public static String p(h0 h0Var) {
        return "Updater(composer=" + h0Var + ')';
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Boxes more than the generic overload")
    public static final /* synthetic */ void r(h0 h0Var, int i10, Function2<? super T, ? super Integer, Unit> function2) {
        boolean zY = h0Var.Y();
        if (zY || !Intrinsics.g(h0Var.r0(), Integer.valueOf(i10))) {
            h0Var.h0(Integer.valueOf(i10));
            if (zY) {
                return;
            }
            h0Var.p(Integer.valueOf(i10), function2);
        }
    }

    public static final <V> void s(h0 h0Var, V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        boolean zY = h0Var.Y();
        if (zY || !Intrinsics.g(h0Var.r0(), v10)) {
            h0Var.h0(v10);
            if (zY) {
                return;
            }
            h0Var.p(v10, function2);
        }
    }

    public boolean equals(Object obj) {
        return e(this.f31029a, obj);
    }

    public int hashCode() {
        return this.f31029a.hashCode();
    }

    public final /* synthetic */ h0 q() {
        return this.f31029a;
    }

    public String toString() {
        return p(this.f31029a);
    }
}