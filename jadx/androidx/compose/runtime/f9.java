package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ValueHolders.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ#\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00028\u0000HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u0010\u0003\u001a\u00028\u0000HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00028\u00008\u0006¢\u0006\f\n\u0004\b\r\u0010\u001e\u001a\u0004\b\u001f\u0010\u0010¨\u0006 "}, d2 = {"Landroidx/compose/runtime/f9;", "T", "Landroidx/compose/runtime/r9;", "value", "<init>", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/y5;", "map", "b", "(Landroidx/compose/runtime/y5;)Ljava/lang/Object;", "Landroidx/compose/runtime/r0;", "local", "Landroidx/compose/runtime/h6;", "a", "(Landroidx/compose/runtime/r0;)Landroidx/compose/runtime/h6;", "c", "()Ljava/lang/Object;", "d", "(Ljava/lang/Object;)Landroidx/compose/runtime/f9;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "f", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class f9<T> implements r9<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f30426b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f30427a;

    public f9(T t10) {
        this.f30427a = t10;
    }

    public static f9 e(f9 f9Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            obj = f9Var.f30427a;
        }
        f9Var.getClass();
        return new f9(obj);
    }

    @Override // androidx.compose.runtime.r9
    @qd.l
    public h6<T> a(@qd.l r0<T> r0Var) {
        T t10 = this.f30427a;
        return new h6<>(r0Var, t10, t10 == null, null, null, null, false);
    }

    @Override // androidx.compose.runtime.r9
    public T b(@qd.l y5 y5Var) {
        return this.f30427a;
    }

    public final T c() {
        return this.f30427a;
    }

    @qd.l
    public final f9<T> d(T t10) {
        return new f9<>(t10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f9) && Intrinsics.g(this.f30427a, ((f9) obj).f30427a);
    }

    public final T f() {
        return this.f30427a;
    }

    public int hashCode() {
        T t10 = this.f30427a;
        if (t10 == null) {
            return 0;
        }
        return t10.hashCode();
    }

    @qd.l
    public String toString() {
        return androidx.compose.foundation.text.modifiers.g.a(new StringBuilder("StaticValueHolder(value="), this.f30427a, ')');
    }
}