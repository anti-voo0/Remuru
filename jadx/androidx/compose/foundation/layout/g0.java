package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Box.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÂ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÂ\u0003¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0013\u001a\u00020\u0012*\u00020\f2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J$\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Landroidx/compose/foundation/layout/g0;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/ui/e;", "alignment", "", "propagateMinConstraints", "<init>", "(Landroidx/compose/ui/e;Z)V", "i", "()Landroidx/compose/ui/e;", "j", "()Z", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "k", "(Landroidx/compose/ui/e;Z)Landroidx/compose/foundation/layout/g0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/e;", "b", "Z", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n+ 2 Constraints.kt\nandroidx/compose/ui/unit/Constraints\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,333:1\n202#2:334\n71#3,5:335\n71#3,5:340\n13537#4,3:345\n*S KotlinDebug\n*F\n+ 1 Box.kt\nandroidx/compose/foundation/layout/BoxMeasurePolicy\n*L\n136#1:334\n166#1:335,5\n187#1:340,5\n196#1:345,3\n*E\n"})
final class g0 implements androidx.compose.ui.layout.f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.e f9946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9947b;

    public g0(@qd.l androidx.compose.ui.e eVar, boolean z10) {
        this.f9946a = eVar;
        this.f9947b = z10;
    }

    public static Unit f(t2.a aVar) {
        return Unit.f107790a;
    }

    private final androidx.compose.ui.e i() {
        return this.f9946a;
    }

    private final boolean j() {
        return this.f9947b;
    }

    public static g0 l(g0 g0Var, androidx.compose.ui.e eVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = g0Var.f9946a;
        }
        if ((i10 & 2) != 0) {
            z10 = g0Var.f9947b;
        }
        g0Var.getClass();
        return new g0(eVar, z10);
    }

    private static final Unit n(t2.a aVar) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(androidx.compose.ui.layout.t2 t2Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.layout.h1 h1Var, int i10, int i11, g0 g0Var, t2.a aVar) {
        c0.f(aVar, t2Var, e1Var, h1Var.getLayoutDirection(), i10, i11, g0Var.f9946a);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(androidx.compose.ui.layout.t2[] t2VarArr, List list, androidx.compose.ui.layout.h1 h1Var, Ref.IntRef intRef, Ref.IntRef intRef2, g0 g0Var, t2.a aVar) {
        int length = t2VarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            androidx.compose.ui.layout.t2 t2Var = t2VarArr[i10];
            Intrinsics.n(t2Var, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            c0.f(aVar, t2Var, (androidx.compose.ui.layout.e1) list.get(i11), h1Var.getLayoutDirection(), intRef.f108334a, intRef2.f108334a, g0Var.f9946a);
            i10++;
            i11++;
        }
        return Unit.f107790a;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l final androidx.compose.ui.layout.h1 h1Var, @qd.l final List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        int iR;
        int iQ;
        androidx.compose.ui.layout.t2 t2VarZ0;
        if (list.isEmpty()) {
            return androidx.compose.ui.layout.h1.h8(h1Var, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), null, new d0(), 4, null);
        }
        long j11 = this.f9947b ? j10 : j10 & androidx.compose.ui.unit.d.f37226o;
        if (list.size() == 1) {
            final androidx.compose.ui.layout.e1 e1Var = list.get(0);
            if (c0.e(e1Var)) {
                iR = androidx.compose.ui.unit.c.r(j10);
                iQ = androidx.compose.ui.unit.c.q(j10);
                t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.c(androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10)));
            } else {
                t2VarZ0 = e1Var.Z0(j11);
                iR = Math.max(androidx.compose.ui.unit.c.r(j10), t2VarZ0.w1());
                iQ = Math.max(androidx.compose.ui.unit.c.q(j10), t2VarZ0.t1());
            }
            final int i10 = iR;
            final int i11 = iQ;
            final androidx.compose.ui.layout.t2 t2Var = t2VarZ0;
            return androidx.compose.ui.layout.h1.h8(h1Var, i10, i11, null, new Function1() { // from class: androidx.compose.foundation.layout.e0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return g0.p(t2Var, e1Var, h1Var, i10, i11, this, (t2.a) obj);
                }
            }, 4, null);
        }
        final androidx.compose.ui.layout.t2[] t2VarArr = new androidx.compose.ui.layout.t2[list.size()];
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = androidx.compose.ui.unit.c.r(j10);
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.f108334a = androidx.compose.ui.unit.c.q(j10);
        List<? extends androidx.compose.ui.layout.e1> list2 = list;
        int size = list2.size();
        boolean z10 = false;
        for (int i12 = 0; i12 < size; i12++) {
            androidx.compose.ui.layout.e1 e1Var2 = list.get(i12);
            if (c0.e(e1Var2)) {
                z10 = true;
            } else {
                androidx.compose.ui.layout.t2 t2VarZ02 = e1Var2.Z0(j11);
                t2VarArr[i12] = t2VarZ02;
                intRef.f108334a = Math.max(intRef.f108334a, t2VarZ02.w1());
                intRef2.f108334a = Math.max(intRef2.f108334a, t2VarZ02.t1());
            }
        }
        if (z10) {
            int i13 = intRef.f108334a;
            int i14 = i13 != Integer.MAX_VALUE ? i13 : 0;
            int i15 = intRef2.f108334a;
            long jA = androidx.compose.ui.unit.d.a(i14, i13, i15 != Integer.MAX_VALUE ? i15 : 0, i15);
            int size2 = list2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                androidx.compose.ui.layout.e1 e1Var3 = list.get(i16);
                if (c0.e(e1Var3)) {
                    t2VarArr[i16] = e1Var3.Z0(jA);
                }
            }
        }
        return androidx.compose.ui.layout.h1.h8(h1Var, intRef.f108334a, intRef2.f108334a, null, new Function1() { // from class: androidx.compose.foundation.layout.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g0.q(t2VarArr, list, h1Var, intRef, intRef2, this, (t2.a) obj);
            }
        }, 4, null);
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return Intrinsics.g(this.f9946a, g0Var.f9946a) && this.f9947b == g0Var.f9947b;
    }

    public int hashCode() {
        return Boolean.hashCode(this.f9947b) + (this.f9946a.hashCode() * 31);
    }

    @qd.l
    public final g0 k(@qd.l androidx.compose.ui.e eVar, boolean z10) {
        return new g0(eVar, z10);
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("BoxMeasurePolicy(alignment=");
        sb2.append(this.f9946a);
        sb2.append(", propagateMinConstraints=");
        return androidx.camera.core.impl.r3.a(sb2, this.f9947b, ')');
    }
}