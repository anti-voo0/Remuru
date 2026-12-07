package androidx.compose.material3;

import androidx.compose.ui.graphics.h2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Checkbox.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006JK\u0010\u000e\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0018\u001a\u00020\u0004*\u00020\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/material3/t4;", "", "<init>", "()V", "Landroidx/compose/material3/s4;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/s4;", "Landroidx/compose/ui/graphics/h2;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledCheckedColor", "disabledUncheckedColor", "disabledIndeterminateColor", "b", "(JJJJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/s4;", "Landroidx/compose/ui/unit/i;", "F", "d", "()F", "StrokeWidth", "Landroidx/compose/material3/o6;", "c", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/s4;", "defaultCheckboxColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nCheckbox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,739:1\n1#2:740\n113#3:741\n*S KotlinDebug\n*F\n+ 1 Checkbox.kt\nandroidx/compose/material3/CheckboxDefaults\n*L\n391#1:741\n*E\n"})
public final class t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final t4 f27398a = new t4();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f27399b = 2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f27400c = 0;

    private t4() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s4 a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-9530498, i10, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:315)");
        }
        s4 s4VarC = c(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s4VarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final s4 b(long j10, long j11, long j12, long j13, long j14, long j15, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        long j16;
        long j17;
        long j18;
        long j19;
        long j20;
        long j21;
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j16 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j16 = j10;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j17 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j17 = j11;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j18 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j18 = j12;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j19 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j19 = j13;
        }
        if ((i11 & 16) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j20 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j20 = j14;
        }
        if ((i11 & 32) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j21 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j21 = j15;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-89536160, i10, -1, "androidx.compose.material3.CheckboxDefaults.colors (Checkbox.kt:341)");
        }
        s4 s4VarC = c(qj.f26453a.a(h0Var, 6));
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j22 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        long j23 = androidx.compose.ui.graphics.h2.f32506n;
        aVar.getClass();
        s4 s4VarE = s4VarC.e(j18, j22, j16, j23, j19, androidx.compose.ui.graphics.h2.f32506n, j21, j16, j17, j19, j20, j21);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return s4VarE;
    }

    @qd.l
    public final s4 c(@qd.l o6 o6Var) {
        s4 s4VarK = o6Var.k();
        if (s4VarK != null) {
            return s4VarK;
        }
        c0.q qVar = c0.q.f67691a;
        long jO = r6.o(o6Var, qVar.z());
        h2.a aVar = androidx.compose.ui.graphics.h2.f32494b;
        aVar.getClass();
        long j10 = androidx.compose.ui.graphics.h2.f32506n;
        long jO2 = r6.o(o6Var, qVar.e());
        aVar.getClass();
        long j11 = androidx.compose.ui.graphics.h2.f32506n;
        long jW = androidx.compose.ui.graphics.h2.w(r6.o(o6Var, qVar.f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
        aVar.getClass();
        s4 s4Var = new s4(jO, j10, jO2, j11, jW, androidx.compose.ui.graphics.h2.f32506n, androidx.compose.ui.graphics.h2.w(r6.o(o6Var, qVar.f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), r6.o(o6Var, qVar.e()), r6.o(o6Var, qVar.T()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, qVar.f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, qVar.G()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, qVar.f()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.d1(s4Var);
        return s4Var;
    }

    public final float d() {
        return f27399b;
    }
}