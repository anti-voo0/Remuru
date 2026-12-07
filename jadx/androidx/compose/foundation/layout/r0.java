package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.layout.t2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Column.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\u0012\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u0019J/\u0010\"\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#Ji\u0010+\u001a\u00020*2\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0$2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\r2\u0006\u0010)\u001a\u00020\rH\u0016¢\u0006\u0004\b+\u0010,J7\u00104\u001a\u0002032\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u00102\u001a\u000201H\u0016¢\u0006\u0004\b4\u00105J)\u0010:\u001a\u00020**\u00020\u001f2\f\u00108\u001a\b\u0012\u0004\u0012\u000207062\u0006\u00109\u001a\u000203H\u0016¢\u0006\u0004\b:\u0010;J)\u0010?\u001a\u00020\r*\u00020<2\f\u00108\u001a\b\u0012\u0004\u0012\u00020=062\u0006\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010@J)\u0010B\u001a\u00020\r*\u00020<2\f\u00108\u001a\b\u0012\u0004\u0012\u00020=062\u0006\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010@J)\u0010C\u001a\u00020\r*\u00020<2\f\u00108\u001a\b\u0012\u0004\u0012\u00020=062\u0006\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\bC\u0010@J)\u0010D\u001a\u00020\r*\u00020<2\f\u00108\u001a\b\u0012\u0004\u0012\u00020=062\u0006\u0010A\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010@J$\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\bE\u0010FJ\u0010\u0010H\u001a\u00020GHÖ\u0001¢\u0006\u0004\bH\u0010IJ\u0010\u0010J\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bJ\u0010KJ\u001a\u0010N\u001a\u0002012\b\u0010M\u001a\u0004\u0018\u00010LHÖ\u0003¢\u0006\u0004\bN\u0010OR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010PR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010Q¨\u0006R"}, d2 = {"Landroidx/compose/foundation/layout/r0;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/foundation/layout/z8;", "Landroidx/compose/foundation/layout/t$n;", "verticalArrangement", "Landroidx/compose/ui/e$b;", "horizontalAlignment", "<init>", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;)V", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/compose/foundation/layout/b9;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "Landroidx/compose/ui/unit/x;", "layoutDirection", "B", "(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/b9;IILandroidx/compose/ui/unit/x;)I", "x", "()Landroidx/compose/foundation/layout/t$n;", "y", "()Landroidx/compose/ui/e$b;", "k", "(Landroidx/compose/ui/layout/t2;)I", "h", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "Landroidx/compose/ui/layout/h1;", "measureScope", "", "g", "(I[I[ILandroidx/compose/ui/layout/h1;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "Landroidx/compose/ui/layout/g1;", "j", "([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "Landroidx/compose/ui/unit/c;", "f", "(IIIIZ)J", "", "Landroidx/compose/ui/layout/e1;", "measurables", "constraints", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "z", "(Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;)Landroidx/compose/foundation/layout/r0;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/t$n;", "Landroidx/compose/ui/e$b;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nColumn.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,393:1\n13537#2,3:394\n*S KotlinDebug\n*F\n+ 1 Column.kt\nandroidx/compose/foundation/layout/ColumnMeasurePolicy\n*L\n154#1:394,3\n*E\n"})
public final class r0 implements androidx.compose.ui.layout.f1, z8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f10366c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t.n f10367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e.b f10368b;

    public r0(@qd.l t.n nVar, @qd.l e.b bVar) {
        this.f10367a = nVar;
        this.f10368b = bVar;
    }

    public static r0 A(r0 r0Var, t.n nVar, e.b bVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            nVar = r0Var.f10367a;
        }
        if ((i10 & 2) != 0) {
            bVar = r0Var.f10368b;
        }
        r0Var.getClass();
        return new r0(nVar, bVar);
    }

    private final int B(androidx.compose.ui.layout.t2 t2Var, b9 b9Var, int i10, int i11, androidx.compose.ui.unit.x xVar) {
        a2 a2VarG = b9Var != null ? b9Var.g() : null;
        return a2VarG != null ? a2VarG.a(i10, t2Var.w1(), xVar, t2Var, i11) : this.f10368b.a(t2Var.w1(), i10, xVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.layout.t2[] t2VarArr, r0 r0Var, int i10, int i11, androidx.compose.ui.layout.h1 h1Var, int[] iArr, t2.a aVar) {
        int length = t2VarArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            androidx.compose.ui.layout.t2 t2Var = t2VarArr[i12];
            Intrinsics.m(t2Var);
            t2.a.P(aVar, t2Var, r0Var.B(t2Var, y8.d(t2Var), i10, i11, h1Var.getLayoutDirection()), iArr[i13], 0.0f, 4, null);
            i12++;
            i13++;
        }
        return Unit.f107790a;
    }

    private final t.n x() {
        return this.f10367a;
    }

    private final e.b y() {
        return this.f10368b;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        return a9.b(this, androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.o(j10), androidx.compose.ui.unit.c.p(j10), h1Var.f8(this.f10367a.a()), h1Var, list, new androidx.compose.ui.layout.t2[list.size()], 0, list.size(), null, 0, 3072, null);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.g(list, i10, b0Var.f8(this.f10367a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.h(list, i10, b0Var.f8(this.f10367a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.e(list, i10, b0Var.f8(this.f10367a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.f(list, i10, b0Var.f8(this.f10367a.a()));
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        return Intrinsics.g(this.f10367a, r0Var.f10367a) && Intrinsics.g(this.f10368b, r0Var.f10368b);
    }

    @Override // androidx.compose.foundation.layout.z8
    public long f(int i10, int i11, int i12, int i13, boolean z10) {
        return p0.c(z10, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.layout.z8
    public void g(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, @qd.l androidx.compose.ui.layout.h1 h1Var) {
        this.f10367a.f(h1Var, i10, iArr, iArr2);
    }

    @Override // androidx.compose.foundation.layout.z8
    public int h(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return t2Var.w1();
    }

    public int hashCode() {
        return this.f10368b.hashCode() + (this.f10367a.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.z8
    @qd.l
    public androidx.compose.ui.layout.g1 j(@qd.l final androidx.compose.ui.layout.t2[] t2VarArr, @qd.l final androidx.compose.ui.layout.h1 h1Var, final int i10, @qd.l final int[] iArr, int i11, final int i12, @qd.m int[] iArr2, int i13, int i14, int i15) {
        return androidx.compose.ui.layout.h1.h8(h1Var, i12, i11, null, new Function1() { // from class: androidx.compose.foundation.layout.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return r0.C(t2VarArr, this, i12, i10, h1Var, iArr, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.z8
    public int k(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return t2Var.t1();
    }

    @qd.l
    public String toString() {
        return "ColumnMeasurePolicy(verticalArrangement=" + this.f10367a + ", horizontalAlignment=" + this.f10368b + ')';
    }

    @qd.l
    public final r0 z(@qd.l t.n nVar, @qd.l e.b bVar) {
        return new r0(nVar, bVar);
    }
}