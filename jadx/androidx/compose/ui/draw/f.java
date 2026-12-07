package androidx.compose.ui.draw;

import androidx.compose.runtime.a9;
import androidx.compose.ui.graphics.i3;
import androidx.compose.ui.graphics.j3;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.graphics.q5;
import androidx.compose.ui.graphics.w4;
import androidx.compose.ui.graphics.y4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Blur.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a-\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "radiusX", "radiusY", "Landroidx/compose/ui/draw/g;", "edgeTreatment", "a", "(Landroidx/compose/ui/g0;FFLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "radius", "c", "(Landroidx/compose/ui/g0;FLandroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBlur.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,148:1\n118#2:149\n*S KotlinDebug\n*F\n+ 1 Blur.kt\nandroidx/compose/ui/draw/BlurKt\n*L\n107#1:149\n*E\n"})
public final class f {

    /* JADX INFO: compiled from: Blur.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/graphics/j3;", "", "d", "(Landroidx/compose/ui/graphics/j3;)V"}, k = 3, mv = {2, 1, 0})
    static final class a extends Lambda implements Function1<j3, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f31930b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ float f31931c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f31932d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ j5 f31933e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ boolean f31934f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(float f10, float f11, int i10, j5 j5Var, boolean z10) {
            super(1);
            this.f31930b = f10;
            this.f31931c = f11;
            this.f31932d = i10;
            this.f31933e = j5Var;
            this.f31934f = z10;
        }

        public final void d(j3 j3Var) {
            float fVa = j3Var.va(this.f31930b);
            float fVa2 = j3Var.va(this.f31931c);
            j3Var.B((fVa <= 0.0f || fVa2 <= 0.0f) ? null : y4.a(fVa, fVa2, this.f31932d));
            j5 j5VarA = this.f31933e;
            if (j5VarA == null) {
                j5VarA = w4.a();
            }
            j3Var.Y4(j5VarA);
            j3Var.Q(this.f31934f);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(j3 j3Var) {
            d(j3Var);
            return Unit.f107790a;
        }
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 a(@qd.l androidx.compose.ui.g0 g0Var, float f10, float f11, @qd.l j5 j5Var) {
        int i10;
        boolean z10;
        if (j5Var != null) {
            q5.f32866b.getClass();
            i10 = q5.f32867c;
            z10 = true;
        } else {
            q5.f32866b.getClass();
            i10 = q5.f32870f;
            z10 = false;
        }
        float f12 = 0;
        return ((androidx.compose.ui.unit.i.f(f10, f12) <= 0 || androidx.compose.ui.unit.i.f(f11, f12) <= 0) && !z10) ? g0Var : i3.c(g0Var, new a(f10, f11, i10, j5Var, z10));
    }

    public static androidx.compose.ui.g0 b(androidx.compose.ui.g0 g0Var, float f10, float f11, g gVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            g.f31935b.getClass();
            gVar = g.c(g.f31936c);
        }
        return a(g0Var, f10, f11, gVar.j());
    }

    @a9
    @qd.l
    public static final androidx.compose.ui.g0 c(@qd.l androidx.compose.ui.g0 g0Var, float f10, @qd.l j5 j5Var) {
        return a(g0Var, f10, f10, j5Var);
    }

    public static androidx.compose.ui.g0 d(androidx.compose.ui.g0 g0Var, float f10, g gVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            g.f31935b.getClass();
            gVar = g.c(g.f31936c);
        }
        return a(g0Var, f10, f10, gVar.j());
    }
}