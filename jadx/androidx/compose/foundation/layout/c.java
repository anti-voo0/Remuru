package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.t2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: AlignmentLine.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\bH\u0007¢\u0006\u0004\b\t\u0010\n\u001a'\u0010\r\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a'\u0010\u000f\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0017\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0019*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Landroidx/compose/ui/unit/i;", "before", "after", "f", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/a;FF)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/a0;", "h", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/a;JJ)Landroidx/compose/ui/g0;", "top", "bottom", "j", "(Landroidx/compose/ui/g0;FF)Landroidx/compose/ui/g0;", "l", "(Landroidx/compose/ui/g0;JJ)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/layout/h1;", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "c", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/a;FFLandroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "", "e", "(Landroidx/compose/ui/layout/a;)Z", "horizontal", "foundation-layout"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAlignmentLine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 TextUnit.kt\nandroidx/compose/ui/unit/TextUnitKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,364:1\n110#2:365\n110#2:366\n102#3:367\n102#3:368\n102#3:372\n102#3:373\n252#4:369\n252#4:370\n1#5:371\n*S KotlinDebug\n*F\n+ 1 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n75#1:365\n119#1:366\n146#1:367\n153#1:368\n323#1:372\n328#1:373\n181#1:369\n184#1:370\n*E\n"})
public final class c {

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,156:1\n76#2,5:157\n*E\n"})
    public static final class a extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.a f9796b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f9797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ float f9798d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(androidx.compose.ui.layout.a aVar, float f10, float f11) {
            super(1);
            this.f9796b = aVar;
            this.f9797c = f10;
            this.f9798d = f11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("paddingFrom");
            n2Var.b().c("alignmentLine", this.f9796b);
            androidx.compose.foundation.g4.a(this.f9797c, n2Var.b(), "before", n2Var).c("after", androidx.compose.ui.unit.i.d(this.f9798d));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: InspectableValue.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/platform/n2;", "", "d", "(Landroidx/compose/ui/platform/n2;)V", "androidx/compose/ui/platform/l2$b"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nInspectableValue.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt$debugInspectorInfo$1\n+ 2 AlignmentLine.kt\nandroidx/compose/foundation/layout/AlignmentLineKt\n*L\n1#1,156:1\n120#2,5:157\n*E\n"})
    public static final class b extends Lambda implements Function1<androidx.compose.ui.platform.n2, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.layout.a f9799b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f9800c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ long f9801d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(androidx.compose.ui.layout.a aVar, long j10, long j11) {
            super(1);
            this.f9799b = aVar;
            this.f9800c = j10;
            this.f9801d = j11;
        }

        public final void d(androidx.compose.ui.platform.n2 n2Var) {
            n2Var.d("paddingFrom");
            n2Var.b().c("alignmentLine", this.f9799b);
            n2Var.b().c("before", androidx.compose.ui.unit.a0.c(this.f9800c));
            n2Var.b().c("after", androidx.compose.ui.unit.a0.c(this.f9801d));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.ui.platform.n2 n2Var) {
            d(n2Var);
            return Unit.f107790a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 c(androidx.compose.ui.layout.h1 h1Var, final androidx.compose.ui.layout.a aVar, float f10, float f11, androidx.compose.ui.layout.e1 e1Var, long j10) {
        float f12;
        int iF8;
        boolean z10 = aVar instanceof androidx.compose.ui.layout.u;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(z10 ? androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 11, null) : androidx.compose.ui.unit.c.d(j10, 0, 0, 0, 0, 14, null));
        int iL = t2VarZ0.L(aVar);
        if (iL == Integer.MIN_VALUE) {
            iL = 0;
        }
        int iT1 = z10 ? t2VarZ0.t1() : t2VarZ0.w1();
        int iO = z10 ? androidx.compose.ui.unit.c.o(j10) : androidx.compose.ui.unit.c.p(j10);
        if (Float.isNaN(f10)) {
            f12 = f10;
            iF8 = 0;
        } else {
            f12 = f10;
            iF8 = h1Var.f8(f12);
        }
        int i10 = iO - iT1;
        final int I = RangesKt.I(iF8 - iL, 0, i10);
        final int I2 = RangesKt.I(((!Float.isNaN(f11) ? h1Var.f8(f11) : 0) - iT1) + iL, 0, i10 - I);
        final int iW1 = z10 ? t2VarZ0.w1() : Math.max(t2VarZ0.w1() + I + I2, androidx.compose.ui.unit.c.r(j10));
        final float f13 = f12;
        final int iMax = z10 ? Math.max(t2VarZ0.t1() + I + I2, androidx.compose.ui.unit.c.q(j10)) : t2VarZ0.t1();
        return androidx.compose.ui.layout.h1.h8(h1Var, iW1, iMax, null, new Function1() { // from class: androidx.compose.foundation.layout.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return c.d(aVar, f13, I, iW1, I2, t2VarZ0, iMax, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(androidx.compose.ui.layout.a aVar, float f10, int i10, int i11, int i12, androidx.compose.ui.layout.t2 t2Var, int i13, t2.a aVar2) {
        int iW1;
        int i14;
        boolean z10 = aVar instanceof androidx.compose.ui.layout.u;
        if (z10) {
            iW1 = 0;
        } else {
            androidx.compose.ui.unit.i.f37235b.getClass();
            iW1 = !androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e) ? i10 : (i11 - i12) - t2Var.w1();
        }
        if (z10) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            if (androidx.compose.ui.unit.i.l(f10, androidx.compose.ui.unit.i.f37238e)) {
                i10 = (i13 - i12) - t2Var.t1();
            }
            i14 = i10;
        } else {
            i14 = 0;
        }
        t2.a.e0(aVar2, t2Var, iW1, i14, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private static final boolean e(androidx.compose.ui.layout.a aVar) {
        return aVar instanceof androidx.compose.ui.layout.u;
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 f(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.a aVar, float f10, float f11) {
        return g0Var.w3(new d(aVar, f10, f11, androidx.compose.ui.platform.l2.e() ? new a(aVar, f10, f11) : androidx.compose.ui.platform.l2.b(), null));
    }

    public static androidx.compose.ui.g0 g(androidx.compose.ui.g0 g0Var, androidx.compose.ui.layout.a aVar, float f10, float f11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return f(g0Var, aVar, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 h(@qd.l androidx.compose.ui.g0 g0Var, @qd.l androidx.compose.ui.layout.a aVar, long j10, long j11) {
        androidx.compose.ui.layout.a aVar2;
        long j12;
        long j13;
        Function1 function1B;
        if (androidx.compose.ui.platform.l2.e()) {
            j12 = j10;
            j13 = j11;
            function1B = new b(aVar, j12, j13);
            aVar2 = aVar;
        } else {
            aVar2 = aVar;
            j12 = j10;
            j13 = j11;
            function1B = androidx.compose.ui.platform.l2.b();
        }
        return g0Var.w3(new f(aVar2, j12, j13, function1B, null));
    }

    public static androidx.compose.ui.g0 i(androidx.compose.ui.g0 g0Var, androidx.compose.ui.layout.a aVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        long j12 = j10;
        if ((i10 & 4) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j11 = androidx.compose.ui.unit.a0.f37196d;
        }
        return h(g0Var, aVar, j12, j11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 j(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11) {
        return g0Var.w3(!Float.isNaN(f10) ? g(androidx.compose.ui.g0.O, androidx.compose.ui.layout.b.a(), f10, 0.0f, 4, null) : androidx.compose.ui.g0.O).w3(!Float.isNaN(f11) ? g(androidx.compose.ui.g0.O, androidx.compose.ui.layout.b.b(), 0.0f, f11, 2, null) : androidx.compose.ui.g0.O);
    }

    public static androidx.compose.ui.g0 k(androidx.compose.ui.g0 g0Var, float f10, float f11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f10 = androidx.compose.ui.unit.i.f37238e;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.i.f37235b.getClass();
            f11 = androidx.compose.ui.unit.i.f37238e;
        }
        return j(g0Var, f10, f11);
    }

    @androidx.compose.runtime.a9
    @qd.l
    public static final androidx.compose.ui.g0 l(@qd.l androidx.compose.ui.g0 g0Var, long j10, long j11) {
        return g0Var.w3(androidx.compose.ui.unit.a0.l(j10) == 0 ? androidx.compose.ui.g0.O : i(androidx.compose.ui.g0.O, androidx.compose.ui.layout.b.a(), j10, 0L, 4, null)).w3((1095216660480L & j11) == 0 ? androidx.compose.ui.g0.O : i(androidx.compose.ui.g0.O, androidx.compose.ui.layout.b.b(), 0L, j11, 2, null));
    }

    public static androidx.compose.ui.g0 m(androidx.compose.ui.g0 g0Var, long j10, long j11, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j10 = androidx.compose.ui.unit.a0.f37196d;
        }
        if ((i10 & 2) != 0) {
            androidx.compose.ui.unit.a0.f37194b.getClass();
            j11 = androidx.compose.ui.unit.a0.f37196d;
        }
        return l(g0Var, j10, j11);
    }
}