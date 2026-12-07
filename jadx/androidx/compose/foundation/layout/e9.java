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

/* JADX INFO: compiled from: Row.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÂ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0005HÂ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\r*\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0017J)\u0010 \u001a\u00020\u001f*\u00020\u00192\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b \u0010!J/\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020#2\u0006\u0010&\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010)Ji\u00100\u001a\u00020\u001f2\u000e\u0010+\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0*2\u0006\u0010&\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010%\u001a\u00020#2\u0006\u0010\"\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010,\u001a\u0004\u0018\u00010#2\u0006\u0010-\u001a\u00020\r2\u0006\u0010.\u001a\u00020\r2\u0006\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u00101J7\u00108\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\r2\u0006\u00103\u001a\u00020\r2\u0006\u00104\u001a\u00020\r2\u0006\u00105\u001a\u00020\r2\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109J)\u0010=\u001a\u00020\r*\u00020:2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\b=\u0010>J)\u0010@\u001a\u00020\r*\u00020:2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\b@\u0010>J)\u0010A\u001a\u00020\r*\u00020:2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010<\u001a\u00020\rH\u0016¢\u0006\u0004\bA\u0010>J)\u0010B\u001a\u00020\r*\u00020:2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020;0\u001a2\u0006\u0010?\u001a\u00020\rH\u0016¢\u0006\u0004\bB\u0010>J$\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\bC\u0010DJ\u0010\u0010F\u001a\u00020EHÖ\u0001¢\u0006\u0004\bF\u0010GJ\u0010\u0010H\u001a\u00020\rHÖ\u0001¢\u0006\u0004\bH\u0010IJ\u001a\u0010L\u001a\u0002062\b\u0010K\u001a\u0004\u0018\u00010JHÖ\u0003¢\u0006\u0004\bL\u0010MR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010NR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010O¨\u0006P"}, d2 = {"Landroidx/compose/foundation/layout/e9;", "Landroidx/compose/ui/layout/f1;", "Landroidx/compose/foundation/layout/z8;", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "Landroidx/compose/ui/e$c;", "verticalAlignment", "<init>", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)V", "Landroidx/compose/ui/layout/t2;", "placeable", "Landroidx/compose/foundation/layout/b9;", "parentData", "", "crossAxisLayoutSize", "beforeCrossAxisAlignmentLine", "B", "(Landroidx/compose/ui/layout/t2;Landroidx/compose/foundation/layout/b9;II)I", "x", "()Landroidx/compose/foundation/layout/t$e;", "y", "()Landroidx/compose/ui/e$c;", "k", "(Landroidx/compose/ui/layout/t2;)I", "h", "Landroidx/compose/ui/layout/h1;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "a", "(Landroidx/compose/ui/layout/h1;Ljava/util/List;J)Landroidx/compose/ui/layout/g1;", "mainAxisLayoutSize", "", "childrenMainAxisSize", "mainAxisPositions", "measureScope", "", "g", "(I[I[ILandroidx/compose/ui/layout/h1;)V", "", "placeables", "crossAxisOffset", "currentLineIndex", "startIndex", "endIndex", "j", "([Landroidx/compose/ui/layout/t2;Landroidx/compose/ui/layout/h1;I[III[IIII)Landroidx/compose/ui/layout/g1;", "mainAxisMin", "crossAxisMin", "mainAxisMax", "crossAxisMax", "", "isPrioritizing", "f", "(IIIIZ)J", "Landroidx/compose/ui/layout/b0;", "Landroidx/compose/ui/layout/a0;", "height", "c", "(Landroidx/compose/ui/layout/b0;Ljava/util/List;I)I", "width", "b", "e", "d", "z", "(Landroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/e$c;)Landroidx/compose/foundation/layout/e9;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/foundation/layout/t$e;", "Landroidx/compose/ui/e$c;", "foundation-layout"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,411:1\n13537#2,3:412\n*S KotlinDebug\n*F\n+ 1 Row.kt\nandroidx/compose/foundation/layout/RowMeasurePolicy\n*L\n186#1:412,3\n*E\n"})
public final class e9 implements androidx.compose.ui.layout.f1, z8 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f9916c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final t.e f9917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e.c f9918b;

    public e9(@qd.l t.e eVar, @qd.l e.c cVar) {
        this.f9917a = eVar;
        this.f9918b = cVar;
    }

    public static e9 A(e9 e9Var, t.e eVar, e.c cVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            eVar = e9Var.f9917a;
        }
        if ((i10 & 2) != 0) {
            cVar = e9Var.f9918b;
        }
        e9Var.getClass();
        return new e9(eVar, cVar);
    }

    private final int B(androidx.compose.ui.layout.t2 t2Var, b9 b9Var, int i10, int i11) {
        a2 a2VarG = b9Var != null ? b9Var.g() : null;
        return a2VarG != null ? a2VarG.a(i10, t2Var.t1(), androidx.compose.ui.unit.x.Ltr, t2Var, i11) : this.f9918b.a(t2Var.t1(), i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(androidx.compose.ui.layout.t2[] t2VarArr, e9 e9Var, int i10, int i11, int[] iArr, t2.a aVar) {
        int length = t2VarArr.length;
        int i12 = 0;
        int i13 = 0;
        while (i12 < length) {
            androidx.compose.ui.layout.t2 t2Var = t2VarArr[i12];
            Intrinsics.m(t2Var);
            t2.a.P(aVar, t2Var, iArr[i13], e9Var.B(t2Var, y8.d(t2Var), i10, i11), 0.0f, 4, null);
            i12++;
            i13++;
        }
        return Unit.f107790a;
    }

    private final t.e x() {
        return this.f9917a;
    }

    private final e.c y() {
        return this.f9918b;
    }

    @Override // androidx.compose.ui.layout.f1
    @qd.l
    public androidx.compose.ui.layout.g1 a(@qd.l androidx.compose.ui.layout.h1 h1Var, @qd.l List<? extends androidx.compose.ui.layout.e1> list, long j10) {
        return a9.b(this, androidx.compose.ui.unit.c.r(j10), androidx.compose.ui.unit.c.q(j10), androidx.compose.ui.unit.c.p(j10), androidx.compose.ui.unit.c.o(j10), h1Var.f8(this.f9917a.a()), h1Var, list, new androidx.compose.ui.layout.t2[list.size()], 0, list.size(), null, 0, 3072, null);
    }

    @Override // androidx.compose.ui.layout.f1
    public int b(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.c(list, i10, b0Var.f8(this.f9917a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int c(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.d(list, i10, b0Var.f8(this.f9917a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int d(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.a(list, i10, b0Var.f8(this.f9917a.a()));
    }

    @Override // androidx.compose.ui.layout.f1
    public int e(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l List<? extends androidx.compose.ui.layout.a0> list, int i10) {
        return y6.f10717a.b(list, i10, b0Var.f8(this.f9917a.a()));
    }

    public boolean equals(@qd.m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e9)) {
            return false;
        }
        e9 e9Var = (e9) obj;
        return Intrinsics.g(this.f9917a, e9Var.f9917a) && Intrinsics.g(this.f9918b, e9Var.f9918b);
    }

    @Override // androidx.compose.foundation.layout.z8
    public long f(int i10, int i11, int i12, int i13, boolean z10) {
        return c9.b(z10, i10, i11, i12, i13);
    }

    @Override // androidx.compose.foundation.layout.z8
    public void g(int i10, @qd.l int[] iArr, @qd.l int[] iArr2, @qd.l androidx.compose.ui.layout.h1 h1Var) {
        this.f9917a.c(h1Var, i10, iArr, h1Var.getLayoutDirection(), iArr2);
    }

    @Override // androidx.compose.foundation.layout.z8
    public int h(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return t2Var.t1();
    }

    public int hashCode() {
        return this.f9918b.hashCode() + (this.f9917a.hashCode() * 31);
    }

    @Override // androidx.compose.foundation.layout.z8
    @qd.l
    public androidx.compose.ui.layout.g1 j(@qd.l final androidx.compose.ui.layout.t2[] t2VarArr, @qd.l androidx.compose.ui.layout.h1 h1Var, final int i10, @qd.l final int[] iArr, int i11, final int i12, @qd.m int[] iArr2, int i13, int i14, int i15) {
        return androidx.compose.ui.layout.h1.h8(h1Var, i11, i12, null, new Function1() { // from class: androidx.compose.foundation.layout.d9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return e9.C(t2VarArr, this, i12, i10, iArr, (t2.a) obj);
            }
        }, 4, null);
    }

    @Override // androidx.compose.foundation.layout.z8
    public int k(@qd.l androidx.compose.ui.layout.t2 t2Var) {
        return t2Var.w1();
    }

    @qd.l
    public String toString() {
        return "RowMeasurePolicy(horizontalArrangement=" + this.f9917a + ", verticalAlignment=" + this.f9918b + ')';
    }

    @qd.l
    public final e9 z(@qd.l t.e eVar, @qd.l e.c cVar) {
        return new e9(eVar, cVar);
    }
}