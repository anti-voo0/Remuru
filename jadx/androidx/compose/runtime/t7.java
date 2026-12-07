package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Composer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J/\u0010\f\u001a\u00020\t2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0002\b\nH\u0086\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u0012\u0004\b\u001a\u0010\u001b\u0088\u0001\u0004\u0092\u0001\u00020\u0003¨\u0006\u001c"}, d2 = {"Landroidx/compose/runtime/t7;", "T", "", "Landroidx/compose/runtime/h0;", "composer", "b", "(Landroidx/compose/runtime/h0;)Landroidx/compose/runtime/h0;", "Lkotlin/Function1;", "Landroidx/compose/runtime/q9;", "", "Lkotlin/ExtensionFunctionType;", "block", "i", "(Landroidx/compose/runtime/h0;Lkotlin/jvm/functions/Function1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/runtime/h0;", "e", "()V", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@JvmInline
public final class t7<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final h0 f31366a;

    private /* synthetic */ t7(h0 h0Var) {
        this.f31366a = h0Var;
    }

    public static final /* synthetic */ t7 a(h0 h0Var) {
        return new t7(h0Var);
    }

    @qd.l
    public static <T> h0 b(@qd.l h0 h0Var) {
        return h0Var;
    }

    public static boolean c(h0 h0Var, Object obj) {
        return (obj instanceof t7) && Intrinsics.g(h0Var, ((t7) obj).f31366a);
    }

    public static final boolean d(h0 h0Var, h0 h0Var2) {
        return Intrinsics.g(h0Var, h0Var2);
    }

    @PublishedApi
    public static /* synthetic */ void e() {
    }

    public static int f(h0 h0Var) {
        return h0Var.hashCode();
    }

    public static String g(h0 h0Var) {
        return "SkippableUpdater(composer=" + h0Var + ')';
    }

    public static final void i(h0 h0Var, @qd.l Function1<? super q9<T>, Unit> function1) {
        h0Var.q0(509942095);
        function1.invoke(q9.c(h0Var));
        h0Var.F0();
    }

    public boolean equals(Object obj) {
        return c(this.f31366a, obj);
    }

    public final /* synthetic */ h0 h() {
        return this.f31366a;
    }

    public int hashCode() {
        return this.f31366a.hashCode();
    }

    public String toString() {
        return g(this.f31366a);
    }
}