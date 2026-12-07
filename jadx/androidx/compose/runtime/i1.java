package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValueHolders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B \u0012\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00028\u00002\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J!\u0010\u0012\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J1\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0019\b\u0002\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R(\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010!\u001a\u0004\b\"\u0010\u0013¨\u0006#"}, d2 = {"Landroidx/compose/runtime/i1;", "T", "Landroidx/compose/runtime/r9;", "Lkotlin/Function1;", "Landroidx/compose/runtime/s0;", "Lkotlin/ExtensionFunctionType;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/runtime/y5;", "map", "b", "(Landroidx/compose/runtime/y5;)Ljava/lang/Object;", "Landroidx/compose/runtime/r0;", "local", "Landroidx/compose/runtime/h6;", "a", "(Landroidx/compose/runtime/r0;)Landroidx/compose/runtime/h6;", "c", "()Lkotlin/jvm/functions/Function1;", "d", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/i1;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/jvm/functions/Function1;", "f", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 2)
public final class i1<T> implements r9<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30473b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final Function1<s0, T> f30474a;

    /* JADX WARN: Multi-variable type inference failed */
    public i1(@qd.l Function1<? super s0, ? extends T> function1) {
        this.f30474a = function1;
    }

    public static i1 e(i1 i1Var, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = i1Var.f30474a;
        }
        i1Var.getClass();
        return new i1(function1);
    }

    @Override // androidx.compose.runtime.r9
    @qd.l
    public h6<T> a(@qd.l r0<T> r0Var) {
        return new h6<>(r0Var, null, false, null, null, this.f30474a, false);
    }

    @Override // androidx.compose.runtime.r9
    public T b(@qd.l y5 y5Var) {
        return this.f30474a.invoke(y5Var);
    }

    @qd.l
    public final Function1<s0, T> c() {
        return this.f30474a;
    }

    @qd.l
    public final i1<T> d(@qd.l Function1<? super s0, ? extends T> function1) {
        return new i1<>(function1);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i1) && Intrinsics.g(this.f30474a, ((i1) obj).f30474a);
    }

    @qd.l
    public final Function1<s0, T> f() {
        return this.f30474a;
    }

    public int hashCode() {
        return this.f30474a.hashCode();
    }

    @qd.l
    public String toString() {
        return "ComputedValueHolder(compute=" + this.f30474a + ')';
    }
}