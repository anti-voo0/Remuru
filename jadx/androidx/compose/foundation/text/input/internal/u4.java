package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;

/* JADX INFO: compiled from: TransformedTextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0018\u001a\u0004\b\u0019\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u001a\u0010\n¨\u0006\u001b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/u4;", "", "Landroidx/compose/foundation/text/input/internal/p7;", "startAffinity", "endAffinity", "<init>", "(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)V", "affinity", "(Landroidx/compose/foundation/text/input/internal/p7;)V", "a", "()Landroidx/compose/foundation/text/input/internal/p7;", "b", "c", "(Landroidx/compose/foundation/text/input/internal/p7;Landroidx/compose/foundation/text/input/internal/p7;)Landroidx/compose/foundation/text/input/internal/u4;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/text/input/internal/p7;", "f", "e", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class u4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f14463c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p7 f14464a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final p7 f14465b;

    public u4(@qd.l p7 p7Var, @qd.l p7 p7Var2) {
        this.f14464a = p7Var;
        this.f14465b = p7Var2;
    }

    public static u4 d(u4 u4Var, p7 p7Var, p7 p7Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            p7Var = u4Var.f14464a;
        }
        if ((i10 & 2) != 0) {
            p7Var2 = u4Var.f14465b;
        }
        u4Var.getClass();
        return new u4(p7Var, p7Var2);
    }

    @qd.l
    public final p7 a() {
        return this.f14464a;
    }

    @qd.l
    public final p7 b() {
        return this.f14465b;
    }

    @qd.l
    public final u4 c(@qd.l p7 p7Var, @qd.l p7 p7Var2) {
        return new u4(p7Var, p7Var2);
    }

    @qd.l
    public final p7 e() {
        return this.f14465b;
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u4)) {
            return false;
        }
        u4 u4Var = (u4) obj;
        return this.f14464a == u4Var.f14464a && this.f14465b == u4Var.f14465b;
    }

    @qd.l
    public final p7 f() {
        return this.f14464a;
    }

    public int hashCode() {
        return this.f14465b.hashCode() + (this.f14464a.hashCode() * 31);
    }

    @qd.l
    public String toString() {
        return "SelectionWedgeAffinity(startAffinity=" + this.f14464a + ", endAffinity=" + this.f14465b + ')';
    }

    public u4(@qd.l p7 p7Var) {
        this(p7Var, p7Var);
    }
}