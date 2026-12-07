package androidx.compose.ui.layout;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiContentMeasurePolicy.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0081\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0013\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J)\u0010\u0016\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J)\u0010\u0017\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0017\u0010\u0014J)\u0010\u0018\u001a\u00020\u0011*\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00100\u00072\u0006\u0010\u0015\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0018\u0010\u0014J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001e\u001a\u00020\u001dHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010'\u001a\u0004\b(\u0010\u001a¨\u0006)"}, d2 = {"Landroidx/compose/ui/layout/n1;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/layout/m1;", "measurePolicy", "<init>", "(Landroidx/compose/ui/layout/m1;)V", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "f", "()Landroidx/compose/ui/layout/m1;", "g", "(Landroidx/compose/ui/layout/m1;)Landroidx/compose/ui/layout/n1;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/layout/m1;", "i", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nMultiContentMeasurePolicy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiContentMeasurePolicy.kt\nandroidx/compose/ui/layout/MultiContentMeasurePolicyImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,240:1\n1#2:241\n*E\n"})
public final class n1 implements f1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f34245b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m1 f34246a;

    public n1(@qd.l m1 m1Var) {
        this.f34246a = m1Var;
    }

    public static n1 h(n1 n1Var, m1 m1Var, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            m1Var = n1Var.f34246a;
        }
        n1Var.getClass();
        return new n1(m1Var);
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public g1 a(@qd.l h1 h1Var, @qd.l List<? extends e1> list, long j10) {
        return this.f34246a.a(h1Var, androidx.compose.ui.node.d1.a(h1Var), j10);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        return this.f34246a.b(b0Var, androidx.compose.ui.node.d1.a(b0Var), i10);
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        return this.f34246a.c(b0Var, androidx.compose.ui.node.d1.a(b0Var), i10);
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        return this.f34246a.d(b0Var, androidx.compose.ui.node.d1.a(b0Var), i10);
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l b0 b0Var, @qd.l List<? extends a0> list, int i10) {
        return this.f34246a.e(b0Var, androidx.compose.ui.node.d1.a(b0Var), i10);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n1) && Intrinsics.g(this.f34246a, ((n1) obj).f34246a);
    }

    @qd.l
    public final m1 f() {
        return this.f34246a;
    }

    @qd.l
    public final n1 g(@qd.l m1 m1Var) {
        return new n1(m1Var);
    }

    public int hashCode() {
        return this.f34246a.hashCode();
    }

    @qd.l
    public final m1 i() {
        return this.f34246a;
    }

    @qd.l
    public String toString() {
        return "MultiContentMeasurePolicyImpl(measurePolicy=" + this.f34246a + ')';
    }
}