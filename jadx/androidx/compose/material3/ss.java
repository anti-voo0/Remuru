package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: RadioButton.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J7\u0010\f\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0011\u001a\u00020\u0004*\u00020\u000e8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"Landroidx/compose/material3/ss;", "", "<init>", "()V", "Landroidx/compose/material3/rs;", "a", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/rs;", "Landroidx/compose/ui/graphics/h2;", "selectedColor", "unselectedColor", "disabledSelectedColor", "disabledUnselectedColor", "b", "(JJJJLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/rs;", "Landroidx/compose/material3/o6;", "c", "(Landroidx/compose/material3/o6;)Landroidx/compose/material3/rs;", "defaultRadioButtonColors", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@SourceDebugExtension({"SMAP\nRadioButton.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RadioButton.kt\nandroidx/compose/material3/RadioButtonDefaults\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,267:1\n1#2:268\n*E\n"})
public final class ss {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final ss f27235a = new ss();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f27236b = 0;

    private ss() {
    }

    @qd.l
    @androidx.compose.runtime.q
    public final rs a(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1191566130, i10, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:135)");
        }
        rs rsVarC = c(qj.f26453a.a(h0Var, 6));
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return rsVarC;
    }

    @qd.l
    @androidx.compose.runtime.q
    public final rs b(long j10, long j11, long j12, long j13, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 4) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j12 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if ((i11 & 8) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j13 = androidx.compose.ui.graphics.h2.f32507o;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-351083046, i10, -1, "androidx.compose.material3.RadioButtonDefaults.colors (RadioButton.kt:155)");
        }
        long j14 = j10;
        rs rsVarA = c(qj.f26453a.a(h0Var, 6)).a(j14, j11, j12, j13);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return rsVarA;
    }

    @qd.l
    public final rs c(@qd.l o6 o6Var) {
        rs rsVarO = o6Var.O();
        if (rsVarO != null) {
            return rsVarO;
        }
        c0.d2 d2Var = c0.d2.f66918a;
        rs rsVar = new rs(r6.o(o6Var, d2Var.f()), r6.o(o6Var, d2Var.k()), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d2Var.a()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), androidx.compose.ui.graphics.h2.w(r6.o(o6Var, d2Var.b()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), null);
        o6Var.G1(rsVar);
        return rsVar;
    }
}