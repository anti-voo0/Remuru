package androidx.compose.runtime;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: GapComposer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u001c\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0007H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u001c*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010\"\u001a\u0004\u0018\u00010\u001f*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010%\u001a\u0004\u0018\u00010\u0003*\u00020\u00038BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\t0&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010*\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0016\u0010%\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-R\u0014\u00100\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Landroidx/compose/runtime/q2;", "Landroidx/compose/runtime/tooling/j;", "Landroidx/compose/runtime/tooling/r;", "Landroidx/compose/runtime/l0;", "composition", "<init>", "(Landroidx/compose/runtime/l0;)V", "", "identityToFind", "Landroidx/compose/runtime/tooling/q;", "l", "(Ljava/lang/Object;)Landroidx/compose/runtime/tooling/q;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "()Landroidx/compose/runtime/tooling/q;", "Landroidx/compose/runtime/l0;", "d", "()Landroidx/compose/runtime/l0;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "k", "()Landroidx/compose/runtime/composer/gapbuffer/n;", "slotTable", "Landroidx/compose/runtime/u7;", "h", "(Landroidx/compose/runtime/l0;)Landroidx/compose/runtime/u7;", "Landroidx/compose/runtime/m0;", "f", "(Landroidx/compose/runtime/l0;)Landroidx/compose/runtime/m0;", "context", "g", "(Landroidx/compose/runtime/l0;)Landroidx/compose/runtime/l0;", "parent", "", "n", "()Ljava/lang/Iterable;", "compositionGroups", "isEmpty", "()Z", "getParent", "()Landroidx/compose/runtime/tooling/r;", "getData", "()Landroidx/compose/runtime/tooling/j;", "data", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nGapComposer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GapComposer.kt\nandroidx/compose/runtime/GapCompositionDataImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,3423:1\n1#2:3424\n*E\n"})
public final class q2 implements androidx.compose.runtime.tooling.j, androidx.compose.runtime.tooling.r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f31016b = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f31017a;

    public q2(@qd.l l0 l0Var) {
        this.f31017a = l0Var;
    }

    private final m0 f(l0 l0Var) {
        p0 p0Var = l0Var instanceof p0 ? (p0) l0Var : null;
        if (p0Var != null) {
            return p0Var.N();
        }
        return null;
    }

    private final l0 g(l0 l0Var) {
        m0 m0VarF = f(l0Var);
        if (m0VarF != null) {
            return m0VarF.i();
        }
        return null;
    }

    private final u7 h(l0 l0Var) {
        p0 p0Var = l0Var instanceof p0 ? (p0) l0Var : null;
        if (p0Var != null) {
            return p0Var.Q();
        }
        return null;
    }

    private final androidx.compose.runtime.composer.gapbuffer.n k() {
        l0 l0Var = this.f31017a;
        Intrinsics.n(l0Var, "null cannot be cast to non-null type androidx.compose.runtime.CompositionImpl");
        return androidx.compose.runtime.composer.gapbuffer.p.z(((p0) l0Var).Q());
    }

    @Override // androidx.compose.runtime.tooling.r
    @qd.m
    public androidx.compose.runtime.tooling.q a() {
        u7 u7VarH;
        Integer numE;
        l0 l0VarG = g(this.f31017a);
        if (l0VarG == null || (u7VarH = h(l0VarG)) == null) {
            return null;
        }
        androidx.compose.runtime.composer.gapbuffer.n nVarZ = androidx.compose.runtime.composer.gapbuffer.p.z(u7VarH);
        m0 m0VarF = f(this.f31017a);
        if (m0VarF == null || (numE = androidx.compose.runtime.tooling.c.e(nVarZ, m0VarF)) == null) {
            return null;
        }
        return androidx.compose.runtime.composer.gapbuffer.p.B(nVarZ, numE.intValue());
    }

    @qd.l
    public final l0 d() {
        return this.f31017a;
    }

    public boolean equals(@qd.m Object obj) {
        return (obj instanceof q2) && Intrinsics.g(this.f31017a, ((q2) obj).f31017a);
    }

    @Override // androidx.compose.runtime.tooling.r
    @qd.l
    public androidx.compose.runtime.tooling.j getData() {
        return this;
    }

    @Override // androidx.compose.runtime.tooling.r
    @qd.m
    public androidx.compose.runtime.tooling.r getParent() {
        l0 l0VarG = g(this.f31017a);
        if (l0VarG != null) {
            return new q2(l0VarG);
        }
        return null;
    }

    public int hashCode() {
        return this.f31017a.hashCode() * 31;
    }

    @Override // androidx.compose.runtime.tooling.j
    public boolean isEmpty() {
        return k().isEmpty();
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.m
    public androidx.compose.runtime.tooling.q l(@qd.l Object obj) {
        return k().l(obj);
    }

    @Override // androidx.compose.runtime.tooling.j
    @qd.l
    public Iterable<androidx.compose.runtime.tooling.q> n() {
        return k();
    }
}