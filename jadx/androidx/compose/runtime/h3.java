package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: JoinedKey.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u000e\u0010\rJ(\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0018\u001a\u0004\b\u001a\u0010\r¨\u0006\u001b"}, d2 = {"Landroidx/compose/runtime/h3;", "", "left", "right", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", "value", "", "g", "(Ljava/lang/Object;)I", "hashCode", "()I", "a", "()Ljava/lang/Object;", "b", "c", "(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/runtime/h3;", "", "toString", "()Ljava/lang/String;", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Object;", "e", "f", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class h3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f30447c = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final Object f30448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final Object f30449b;

    public h3(@qd.m Object obj, @qd.m Object obj2) {
        this.f30448a = obj;
        this.f30449b = obj2;
    }

    public static h3 d(h3 h3Var, Object obj, Object obj2, int i10, Object obj3) {
        if ((i10 & 1) != 0) {
            obj = h3Var.f30448a;
        }
        if ((i10 & 2) != 0) {
            obj2 = h3Var.f30449b;
        }
        h3Var.getClass();
        return new h3(obj, obj2);
    }

    private final int g(Object obj) {
        if (obj instanceof Enum) {
            return ((Enum) obj).ordinal();
        }
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    @qd.m
    public final Object a() {
        return this.f30448a;
    }

    @qd.m
    public final Object b() {
        return this.f30449b;
    }

    @qd.l
    public final h3 c(@qd.m Object obj, @qd.m Object obj2) {
        return new h3(obj, obj2);
    }

    @qd.m
    public final Object e() {
        return this.f30448a;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h3)) {
            return false;
        }
        h3 h3Var = (h3) obj;
        return Intrinsics.g(this.f30448a, h3Var.f30448a) && Intrinsics.g(this.f30449b, h3Var.f30449b);
    }

    @qd.m
    public final Object f() {
        return this.f30449b;
    }

    public int hashCode() {
        return (g(this.f30448a) * 31) + g(this.f30449b);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("JoinedKey(left=");
        sb2.append(this.f30448a);
        sb2.append(", right=");
        return androidx.compose.foundation.text.modifiers.g.a(sb2, this.f30449b, ')');
    }
}