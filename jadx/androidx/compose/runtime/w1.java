package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValueHolders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J&\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001f\u001a\u0004\b \u0010\u0011¨\u0006!"}, d2 = {"Landroidx/compose/runtime/w1;", "T", "Landroidx/compose/runtime/r9;", "Landroidx/compose/runtime/e5;", "state", "<init>", "(Landroidx/compose/runtime/e5;)V", "Landroidx/compose/runtime/y5;", "map", "b", "(Landroidx/compose/runtime/y5;)Ljava/lang/Object;", "Landroidx/compose/runtime/r0;", "local", "Landroidx/compose/runtime/h6;", "a", "(Landroidx/compose/runtime/r0;)Landroidx/compose/runtime/h6;", "c", "()Landroidx/compose/runtime/e5;", "d", "(Landroidx/compose/runtime/e5;)Landroidx/compose/runtime/w1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/runtime/e5;", "f", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
public final class w1<T> implements r9<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31518b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5<T> f31519a;

    public w1(@qd.l e5<T> e5Var) {
        this.f31519a = e5Var;
    }

    public static w1 e(w1 w1Var, e5 e5Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            e5Var = w1Var.f31519a;
        }
        w1Var.getClass();
        return new w1(e5Var);
    }

    @Override // androidx.compose.runtime.r9
    @qd.l
    public h6<T> a(@qd.l r0<T> r0Var) {
        return new h6<>(r0Var, null, false, null, this.f31519a, null, true);
    }

    @Override // androidx.compose.runtime.r9
    public T b(@qd.l y5 y5Var) {
        return (T) this.f31519a.getValue();
    }

    @qd.l
    public final e5<T> c() {
        return this.f31519a;
    }

    @qd.l
    public final w1<T> d(@qd.l e5<T> e5Var) {
        return new w1<>(e5Var);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w1) && Intrinsics.g(this.f31519a, ((w1) obj).f31519a);
    }

    @qd.l
    public final e5<T> f() {
        return this.f31519a;
    }

    public int hashCode() {
        return this.f31519a.hashCode();
    }

    @qd.l
    public String toString() {
        return "DynamicValueHolder(state=" + this.f31519a + ')';
    }
}